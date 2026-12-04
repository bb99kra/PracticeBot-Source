package com.sheldera.nexusnpc.api.hpastar;

import com.google.common.collect.ImmutableList;
import com.sheldera.nexusnpc.api.astar.Agent;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.npc.NPC;
import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Collectors;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

class HPAGraph$LazyHPAPath extends Path {
   private int aDR = 1;
   private final List<HPAGraphAStarNode> aDS;
   private final List<Vector> aDT = new ArrayList<>();
   private final HPAGraph aDU;
   private int index = 0;

   HPAGraph$LazyHPAPath(AStarSolution var1, HPAGraph var2) {
      super(Collections.emptyList());
      this.aDU = var2;
      this.aDS = var1.aCQ == null ? Collections.emptyList() : var1.aCQ;
      if (!this.aDS.isEmpty()) {
         this.aDT.add(this.aDS.get(0).aEc.mR());
      }
   }

   private void i(Vector var1) {
      Vector var2 = this.aDT.get(this.aDT.size() - 1);
      if (!var2.equals(var1)) {
         this.aDT.add(var1);
      }
   }

   private void mN() {
      while (this.aDR < this.aDS.size()) {
         this.mO();
      }
   }

   private void mO() {
      HPAGraphAStarNode var1 = this.aDS.get(this.aDR++);
      HPAGraphEdge var2 = var1.mP();
      if (var2 != null && var2.aEh == HPAGraphEdge$EdgeType.INTRA) {
         for (Vector var4 : this.a(var2.aEf, var2.aEg)) {
            this.i(var4);
         }
      } else {
         this.i(var1.aEc.mR());
      }
   }

   private void L(int var1) {
      while (this.aDT.size() <= var1 && this.aDR < this.aDS.size()) {
         this.mO();
      }
   }

   @Override
   public List<Block> b(World var1) {
      this.mN();
      return this.aDT.stream().map(var1x -> var1.getBlockAt(var1x.getBlockX(), var1x.getBlockY(), var1x.getBlockZ())).collect(Collectors.toList());
   }

   @Override
   public Vector ka() {
      this.L(this.index);
      return this.aDT.get(this.index);
   }

   @Override
   public Iterable<Vector> getPath() {
      this.mN();
      return new ArrayList<>(this.aDT);
   }

   private List<Vector> a(HPAGraphNode var1, HPAGraphNode var2) {
      if (var1.equals(var2)) {
         return ImmutableList.of(var1.mR());
      } else {
         HPACluster var3 = this.aDU.a(0, var1.aEk, var1.aEl, var1.aEm);
         if (var3 == null || !var3.t(var2.aEk, var2.aEl, var2.aEm)) {
            var3 = this.aDU.a(0, var2.aEk, var2.aEl, var2.aEm);
         }

         if (var3 != null && var3.t(var1.aEk, var1.aEl, var1.aEm) && var3.t(var2.aEk, var2.aEl, var2.aEm)) {
            Long2FloatOpenHashMap var4 = new Long2FloatOpenHashMap();
            Long2FloatOpenHashMap var5 = new Long2FloatOpenHashMap();
            var4.defaultReturnValue(Float.POSITIVE_INFINITY);
            var5.defaultReturnValue(Float.POSITIVE_INFINITY);
            PriorityQueue var6 = new PriorityQueue();
            HPAGraph$LocalPathNode var7 = new HPAGraph$LocalPathNode(
               var1.aEk, var1.aEl, var1.aEm, 0.0F, HPAGraph.a(var1.aEk, var1.aEl, var1.aEm, var2.aEk, var2.aEl, var2.aEm), null
            );
            var6.add(var7);
            var4.put(HPAGraph.w(var1.aEk, var1.aEl, var1.aEm), 0.0F);

            while (!var6.isEmpty()) {
               HPAGraph$LocalPathNode var8 = (HPAGraph$LocalPathNode)var6.poll();
               long var9 = HPAGraph.w(var8.aDY, var8.aDZ, var8.aEa);
               float var11 = var4.get(var9);
               if (Float.isFinite(var11) && !(var8.aDV > var11)) {
                  if (var8.aDY == var2.aEk && var8.aDZ == var2.aEl && var8.aEa == var2.aEm) {
                     ArrayList var22;
                     for (var22 = new ArrayList(); var8 != null; var8 = var8.aDX) {
                        var22.add(new Vector(var8.aDY, var8.aDZ, var8.aEa));
                     }

                     Collections.reverse(var22);
                     return var22;
                  }

                  if (var8.aDY != var1.aEk || var8.aDZ != var1.aEl || var8.aEa != var1.aEm) {
                     var5.put(var9, var8.aDV);
                  }

                  var4.remove(var9);

                  for (int var12 = 0; var12 < HPAGraph.aDD.length; var12++) {
                     int var13 = var8.aDY + HPAGraph.aDD[var12][0];
                     int var14 = var8.aDZ + HPAGraph.aDD[var12][1];
                     int var15 = var8.aEa + HPAGraph.aDD[var12][2];
                     if (var3.t(var13, var14, var15)) {
                        boolean var16 = var13 == var2.aEk && var14 == var2.aEl && var15 == var2.aEm;
                        if (var16 || this.aDU.x(var13, var14, var15)) {
                           long var17 = HPAGraph.w(var13, var14, var15);
                           float var19 = var8.aDV + HPAGraph.aDC[var12];
                           float var20 = var5.get(var17);
                           if (!(var19 >= var20)) {
                              if (Float.isFinite(var20)) {
                                 var5.remove(var17);
                              }

                              if (!(var19 >= var4.get(var17))) {
                                 HPAGraph$LocalPathNode var21 = new HPAGraph$LocalPathNode(
                                    var13, var14, var15, var19, HPAGraph.a(var13, var14, var15, var2.aEk, var2.aEl, var2.aEm), var8
                                 );
                                 var4.put(var17, var21.aDV);
                                 var6.add(var21);
                              }
                           }
                        }
                     }
                  }
               }
            }

            return ImmutableList.of(var1.mR(), var2.mR());
         } else {
            return ImmutableList.of(var1.mR(), var2.mR());
         }
      }
   }

   @Override
   public boolean jY() {
      this.L(this.index);
      return this.aDR >= this.aDS.size() && this.index >= this.aDT.size();
   }

   @Override
   public void run(NPC var1) {
   }

   @Override
   public String toString() {
      this.mN();
      return this.aDT.toString();
   }

   @Override
   public void a(Agent var1) {
      if (!this.jY()) {
         this.index++;
      }
   }
}
