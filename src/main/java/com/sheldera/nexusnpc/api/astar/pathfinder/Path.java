package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.astar.Agent;
import com.sheldera.nexusnpc.api.astar.Plan;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

public class Path implements Plan {
   List<Block> avM;
   int index = 0;
   final Path$PathEntry[] avN;

   public Path(Collection<Vector> var1) {
      this.avN = var1.stream().map(var1x -> new Path$PathEntry(this, var1x, Collections.emptyList())).toArray(Path$PathEntry[]::new);
   }

   Path(Iterable<VectorNode> var1, Vector var2) {
      ArrayList var3 = new ArrayList();

      for (VectorNode var5 : var1) {
         if (var5.kd() != null) {
            for (Vector var7 : var5.kd()) {
               var3.add(new Path$PathEntry(this, var7, var5.aoP));
            }
         } else {
            var3.add(new Path$PathEntry(this, var5.ke().clone().add(new Vector(0.5, 0.0, 0.5)), var5.aoP));
         }
      }

      Path$PathEntry var9 = new Path$PathEntry(this, var2, ((Path$PathEntry)var3.get(var3.size() - 1)).avP);
      Vector var10 = ((Path$PathEntry)var3.get(var3.size() - 1)).avQ;
      if (var10.getBlockX() == var2.getBlockX() && var10.getBlockY() == var2.getBlockY() && var10.getBlockZ() == var2.getBlockZ()) {
         var3.set(var3.size() - 1, var9);
      } else {
         var3.add(var9);
      }

      List var8 = a(var3, 0.75);
      this.avN = var8.toArray(new Path$PathEntry[0]);
   }

   public List<Block> b(World var1) {
      return Arrays.stream(this.avN)
         .map(var1x -> var1.getBlockAt(var1x.avQ.getBlockX(), var1x.avQ.getBlockY(), var1x.avQ.getBlockZ()))
         .collect(Collectors.toList());
   }

   public Vector ka() {
      return this.avN[this.index].avQ;
   }

   public Iterable<Vector> getPath() {
      return Iterables.transform(Arrays.asList(this.avN), var0 -> var0.avQ);
   }

   @Override
   public boolean jY() {
      return this.index >= this.avN.length;
   }

   public void run(NPC var1) {
      this.avN[this.index].run(var1);
   }

   @Override
   public String toString() {
      return Arrays.toString((Object[])this.avN);
   }

   @Override
   public void a(Agent var1) {
      if (!this.jY()) {
         this.avN[this.index++].ae((NPC)var1);
      }
   }

   private static List<Path$PathEntry> a(List<Path$PathEntry> var0, double var1) {
      if (var0.size() < 3) {
         return var0;
      } else {
         ArrayList var3 = new ArrayList();
         var3.add(0);

         for (int var4 = 1; var4 < var0.size() - 1; var4++) {
            if (((Path$PathEntry)var0.get(var4)).avP != null && !((Path$PathEntry)var0.get(var4)).avP.isEmpty()) {
               var3.add(var4);
            }
         }

         var3.add(var0.size() - 1);
         ArrayList var10 = new ArrayList();

         for (int var5 = 0; var5 < var3.size() - 1; var5++) {
            int var6 = (Integer)var3.get(var5);
            int var7 = (Integer)var3.get(var5 + 1);
            List var8 = var0.subList(var6, var7 + 1);
            List var9 = b(var8, var1);
            if (var5 == var3.size() - 2) {
               var10.addAll(var9);
            } else {
               var10.addAll(var9.subList(0, var9.size() - 1));
            }
         }

         return var10;
      }
   }

   private static List<Path$PathEntry> b(List<Path$PathEntry> var0, double var1) {
      if (var0.size() < 3) {
         return new ArrayList<>(var0);
      } else {
         int var3 = var0.size();
         boolean[] var4 = new boolean[var3];
         var4[0] = true;
         var4[var3 - 1] = true;
         ArrayDeque var5 = new ArrayDeque();
         var5.push(new int[]{0, var3 - 1});

         while (!var5.isEmpty()) {
            int[] var6 = (int[])var5.pop();
            int var7 = var6[0];
            int var8 = var6[1];
            double var9 = 0.0;
            int var11 = -1;
            Vector var12 = ((Path$PathEntry)var0.get(var7)).avQ;
            Vector var13 = ((Path$PathEntry)var0.get(var8)).avQ;
            double var14 = var13.getX() - var12.getX();
            double var16 = var13.getY() - var12.getY();
            double var18 = var13.getZ() - var12.getZ();
            double var20 = var14 * var14 + var16 * var16 + var18 * var18;

            for (int var22 = var7 + 1; var22 < var8; var22++) {
               Vector var23 = ((Path$PathEntry)var0.get(var22)).avQ;
               double var24;
               if (var20 < 1.0E-9) {
                  double var26 = var23.getX() - var12.getX();
                  double var28 = var23.getY() - var12.getY();
                  double var30 = var23.getZ() - var12.getZ();
                  var24 = Math.sqrt(var26 * var26 + var28 * var28 + var30 * var30);
               } else {
                  double var42 = var23.getX() - var12.getX();
                  double var43 = var23.getY() - var12.getY();
                  double var44 = var23.getZ() - var12.getZ();
                  double var32 = var43 * var18 - var44 * var16;
                  double var34 = var44 * var14 - var42 * var18;
                  double var36 = var42 * var16 - var43 * var14;
                  double var38 = var32 * var32 + var34 * var34 + var36 * var36;
                  if (var38 <= var1 * var1 * var20) {
                     continue;
                  }

                  var24 = Math.sqrt(var38 / var20);
               }

               if (var24 > var9) {
                  var9 = var24;
                  var11 = var22;
               }
            }

            if (var9 > var1 && var11 != -1) {
               var4[var11] = true;
               var5.push(new int[]{var7, var11});
               var5.push(new int[]{var11, var8});
            }
         }

         ArrayList var40 = new ArrayList();

         for (int var41 = 0; var41 < var3; var41++) {
            if (var4[var41]) {
               var40.add((Path$PathEntry)var0.get(var41));
            }
         }

         return var40;
      }
   }
}
