package com.sheldera.nexusnpc.api.hpastar;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.astar.Plan;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.bg;
import com.sheldera.practicebot.x.bk;
import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import org.bukkit.Location;

public class HPAGraph {
   private final BlockSource aDr;
   public List<List<HPACluster>> aDs = new ArrayList<>();
   private final int aDt;
   private final int aDu;
   private final int aDv;
   private final LongOpenHashSet aDw = new LongOpenHashSet();
   private final LongOpenHashSet aDx = new LongOpenHashSet();
   private final List<bg<HPACluster>> aDy = new ArrayList<>();
   private static final int aDz = 8;
   private static final int aDA = 16;
   private static final float aDB = (float)Math.sqrt(2.0);
   static final float[] aDC;
   static final int[][] aDD;
   private static final int aDE = 64;
   private static final int aDF = 3;
   private static final int aDG = 255;

   public HPAGraph(BlockSource var1, int var2, int var3, int var4) {
      this.aDr = var1;
      this.aDt = var2;
      this.aDu = var3;
      this.aDv = var4;

      while (this.aDs.size() <= 3) {
         this.aDs.add(new ArrayList<>());
         if (this.aDs.size() != this.aDy.size()) {
            this.aDy.add(bg.n(3));
         }
      }
   }

   public void ab(int var1, int var2) {
      int var3 = Math.floorDiv(var1 - this.aDt, 64);
      int var4 = Math.floorDiv(var2 - this.aDv, 64);
      long var5 = ag(var3, var4);
      if (this.aDx.contains(var5)) {
         Messaging.d(aDH, var3, var4);
      } else {
         int var7 = var3 * 64 + this.aDt;
         int var8 = var4 * 64 + this.aDv;
         bg var9 = this.aDy.get(0);
         Messaging.d(aDI, var7, var8);
         ArrayList var10 = new ArrayList();
         int var11 = 16;
         int var12 = 8;

         for (byte var13 = 0; var13 <= 255; var13 += var12) {
            for (byte var14 = 0; var14 < 64; var14 += var11) {
               for (byte var15 = 0; var15 < 64; var15 += var11) {
                  HPACluster var16 = new HPACluster(this, 0, var11, var12, var7 + var14, var13, var8 + var15);
                  if (var16.mK()) {
                     var10.add(var16);
                     var9.b(new long[]{var16.aCT, var16.aCU, var16.aCV}, new long[]{var16.aCT + var11, var16.aCU + var12, var16.aCV + var11}, var16);
                     Messaging.d(var16);
                  }
               }
            }
         }

         HashSet var24 = new HashSet(var10);

         for (HPACluster var28 : var10) {
            bk var31 = var9.k(
               new long[]{var28.aCT - var11, var28.aCU - var12, var28.aCV - var11}, new long[]{var28.aCT + var11, var28.aCU + var12, var28.aCV + var11}
            );

            while (var31.hasNext()) {
               HPACluster var17 = (HPACluster)var31.ak();
               if (var17 != var28
                  && (
                     !var24.contains(var17)
                        || var28.aCT <= var17.aCT && (var28.aCT != var17.aCT || var28.aCU <= var17.aCU && (var28.aCU != var17.aCU || var28.aCV <= var17.aCV))
                  )) {
                  int var18 = var17.aCT - var28.aCT;
                  int var19 = var17.aCU - var28.aCU;
                  int var20 = var17.aCV - var28.aCV;
                  if (var18 == var11 && var19 == 0 && var20 == 0) {
                     var28.a(var17, HPACluster$Direction.EAST);
                     Messaging.d(aDJ, var28, var17);
                  } else if (var18 == -var11 && var19 == 0 && var20 == 0) {
                     var28.a(var17, HPACluster$Direction.WEST);
                     Messaging.d(aDJ, var28, var17);
                  } else if (var20 == var11 && var18 == 0 && var19 == 0) {
                     var28.a(var17, HPACluster$Direction.NORTH);
                     Messaging.d(aDJ, var28, var17);
                  } else if (var20 == -var11 && var18 == 0 && var19 == 0) {
                     var28.a(var17, HPACluster$Direction.SOUTH);
                     Messaging.d(aDJ, var28, var17);
                  } else if (var19 == var12 && var18 == 0 && var20 == 0) {
                     var28.a(var17, HPACluster$Direction.UP);
                     Messaging.d(aDJ, var28, var17);
                  } else if (var19 == -var12 && var18 == 0 && var20 == 0) {
                     var28.a(var17, HPACluster$Direction.DOWN);
                     Messaging.d(aDJ, var28, var17);
                  } else if (Math.abs(var18) == var11 && Math.abs(var20) == var11 && var19 == 0) {
                     var28.a(var17, Integer.signum(var18), Integer.signum(var20), aDB);
                     Messaging.d(aDK, var28, var17);
                  }
               }
            }
         }

         for (HPACluster var29 : var10) {
            var29.mJ();
         }

         this.aDs.get(0).addAll(var10);

         for (int var27 = 1; var27 <= 3; var27++) {
            var10 = new ArrayList();
            var11 = 16 << var27;
            var12 = 8 << var27;

            for (int var30 = 0; var30 <= 255; var30 += var12) {
               for (int var32 = 0; var32 < 64; var32 += var11) {
                  for (int var33 = 0; var33 < 64; var33 += var11) {
                     HPACluster var34 = new HPACluster(this, var27, var11, var12, var7 + var32, var30, var8 + var33);
                     ArrayList var35 = Lists.newArrayList(
                        this.aDy
                           .get(var27 - 1)
                           .j(new long[]{var34.aCT, var34.aCU, var34.aCV}, new long[]{var34.aCT + var11, var34.aCU + var12, var34.aCV + var11})
                     );
                     if (var35.size() != 0) {
                        var34.h(var35);
                        this.aDy
                           .get(var27)
                           .b(new long[]{var34.aCT, var34.aCU, var34.aCV}, new long[]{var34.aCT + var11, var34.aCU + var12, var34.aCV + var11}, var34);
                        Messaging.d(var34);
                        var10.add(var34);
                     }
                  }
               }
            }

            this.aDs.get(var27).addAll(var10);
         }

         this.aDx.add(var5);
      }
   }

   public synchronized void mL() {
      if (!this.aDw.isEmpty()) {
         LongOpenHashSet var1 = new LongOpenHashSet(this.aDx);
         var1.addAll(this.aDw);
         this.aDw.clear();
         this.a(var1);
      }
   }

   private void mM() {
      for (int var1 = 0; var1 <= 3; var1++) {
         this.aDs.set(var1, new ArrayList<>());
         this.aDy.set(var1, bg.n(3));
      }

      this.aDx.clear();
   }

   public Plan b(Location var1, Location var2) {
      ArrayList var3 = new ArrayList();
      HPAGraphNode var4 = new HPAGraphNode(var1.getBlockX(), var1.getBlockY(), var1.getBlockZ());
      HPAGraphNode var5 = new HPAGraphNode(var2.getBlockX(), var2.getBlockY(), var2.getBlockZ());
      HPACluster var6 = this.a(0, var4.aEk, var4.aEl, var4.aEm);
      HPACluster var7 = this.a(0, var5.aEk, var5.aEl, var5.aEm);
      if (var6 != null && var7 != null) {
         var6.b(var4);
         var3.add(var6);
         if (var7 != var6) {
            var7.b(var5);
            var3.add(var7);
         } else if (!var5.equals(var4)) {
            var6.b(var5);
         }

         AStarSolution var11 = this.a(var4, var5, 0);
         Messaging.d(aDO, var1, aDM, var2, aDP, var11.aCP);

         for (HPACluster var10 : var3) {
            var10.a(var4, var5);
         }

         HPAGraph$LazyHPAPath var12 = new HPAGraph$LazyHPAPath(var11, this);
         Messaging.d(aDQ, var1, aDM, var2, aDP, var11.aCP);
         return var12;
      } else {
         Path var8 = new Path(Collections.emptyList());
         Messaging.d(aDL, var1, aDM, var2, aDN);
         return var8;
      }
   }

   HPACluster a(int var1, int var2, int var3, int var4) {
      bk var5 = this.aDy.get(var1).k(new long[]{var2, var3, var4}, new long[]{var2, var3, var4});
      return var5.hasNext() ? (HPACluster)var5.next() : null;
   }

   public void ac(int var1, int var2) {
      LongOpenHashSet var3 = new LongOpenHashSet(this.aDx);
      var3.add(this.af(var1, var2));
      this.a(var3);
   }

   public synchronized void ad(int var1, int var2) {
      this.aDw.add(this.af(var1, var2));
   }

   public synchronized void ae(int var1, int var2) {
      this.ad(var1 << 4, var2 << 4);
   }

   AStarSolution a(HPAGraphNode var1, HPAGraphNode var2, int var3) {
      if (var1.equals(var2)) {
         return new AStarSolution(Lists.newArrayList(new HPAGraphAStarNode[]{new HPAGraphAStarNode(var1, null)}), 0.0F);
      } else {
         Long2FloatOpenHashMap var4 = new Long2FloatOpenHashMap();
         Long2FloatOpenHashMap var5 = new Long2FloatOpenHashMap();
         var4.defaultReturnValue(Float.POSITIVE_INFINITY);
         var5.defaultReturnValue(Float.POSITIVE_INFINITY);
         PriorityQueue var6 = new PriorityQueue();
         HPAGraphAStarNode var7 = new HPAGraphAStarNode(var1, null);
         var6.add(var7);
         var4.put(w(var1.aEk, var1.aEl, var1.aEm), var7.atf);

         while (!var6.isEmpty()) {
            HPAGraphAStarNode var8 = (HPAGraphAStarNode)var6.poll();
            long var9 = w(var8.aEc.aEk, var8.aEc.aEl, var8.aEc.aEm);
            float var11 = var4.get(var9);
            if (Float.isFinite(var11) && !(var8.atf > var11)) {
               List var12 = var8.aEc.M(var3);
               if (var1 != var8.aEc) {
                  var5.put(var9, var8.atf);
               }

               var4.remove(var9);

               for (HPAGraphEdge var14 : var12) {
                  long var15 = w(var14.aEg.aEk, var14.aEg.aEl, var14.aEg.aEm);
                  float var17 = var8.atf + var14.aEi;
                  float var18 = var5.get(var15);
                  if (!(var17 >= var18)) {
                     if (Float.isFinite(var18)) {
                        var5.remove(var15);
                     }

                     if (!(var17 >= var4.get(var15))) {
                        HPAGraphAStarNode var19 = new HPAGraphAStarNode(var14.aEg, var14);
                        var19.aEd = var8;
                        var19.atf = var17;
                        var19.atg = a(var14.aEg.aEk, var14.aEg.aEl, var14.aEg.aEm, var2.aEk, var2.aEl, var2.aEm);
                        if (var14.aEg.equals(var2)) {
                           return new AStarSolution(var19.mQ(), var19.atf);
                        }

                        var4.put(var15, var19.atf);
                        var6.add(var19);
                     }
                  }
               }
            }
         }

         return new AStarSolution(null, Float.POSITIVE_INFINITY);
      }
   }

   private long af(int var1, int var2) {
      return ag(Math.floorDiv(var1 - this.aDt, 64), Math.floorDiv(var2 - this.aDv, 64));
   }

   private void a(LongOpenHashSet var1) {
      this.mM();
      LongIterator var2 = var1.iterator();

      while (var2.hasNext()) {
         long var3 = var2.nextLong();
         this.ab((int)(var3 >> 32) * 64 + this.aDt, (int)var3 * 64 + this.aDv);
      }
   }

   public boolean x(int var1, int var2, int var3) {
      return this.aDr.B(var2 - 1) && this.aDr.B(var2) && this.aDr.B(var2 + 1)
         ? MinecraftBlockExaminer.a(this.aDr.q(var1, var2, var3))
            && MinecraftBlockExaminer.a(this.aDr.q(var1, var2 + 1, var3))
            && MinecraftBlockExaminer.e(this.aDr.q(var1, var2 - 1, var3))
         : false;
   }

   static float a(int var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = var0 - var3;
      int var7 = var1 - var4;
      int var8 = var2 - var5;
      return (float)Math.sqrt(var6 * var6 + var7 * var7 + var8 * var8);
   }

   static long w(int var0, int var1, int var2) {
      return (var0 & 67108863L) << 34 | (var2 & 67108863L) << 8 | var1 & 255L;
   }

   private static long ag(int var0, int var1) {
      return (long)var0 << 32 ^ var1 & 4294967295L;
   }

   static {
      int[][] var0 = new int[26][3];
      int var1 = 0;

      for (int var2 = -1; var2 <= 1; var2++) {
         for (int var3 = -1; var3 <= 1; var3++) {
            for (int var4 = -1; var4 <= 1; var4++) {
               if (var2 != 0 || var3 != 0 || var4 != 0) {
                  var0[var1][0] = var2;
                  var0[var1][1] = var3;
                  var0[var1][2] = var4;
                  var1++;
               }
            }
         }
      }

      aDD = var0;
      float[] var7 = new float[aDD.length];

      for (int var8 = 0; var8 < aDD.length; var8++) {
         int var9 = aDD[var8][0];
         int var5 = aDD[var8][1];
         int var6 = aDD[var8][2];
         var7[var8] = (float)Math.sqrt(var9 * var9 + var5 * var5 + var6 * var6);
      }

      aDC = var7;
   }
}
