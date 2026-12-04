package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.function.Supplier;
import org.bukkit.util.Vector;

public class JumpingExaminer implements BlockExaminer$AdditionalNeighbourGenerator {
   private final Supplier<Integer> auT;
   private final Supplier<Float> auU;
   private static final int[] auV = new int[]{1, -1, 0, 0, 1, 1, -1, -1};
   private static final int[] auW = new int[]{0, 0, 1, -1, 1, -1, 1, -1};
   private static final double auXX = 0.08;
   private static final double[] auY = new double[]{1.0, 1.0, 1.0, 1.0, 0.7071067811865476, 0.7071067811865476, 0.7071067811865476, 0.7071067811865476};
   private static final double auZ = 0.42;
   private static final double ava = 0.91;

   public JumpingExaminer(Supplier<Integer> var1, Supplier<Float> var2) {
      this.auT = var1;
      this.auU = var2;
   }

   @Override
   public void a(BlockSource var1, PathPoint var2, List<PathPoint> var3) {
      Vector var4 = var2.ke();
      int var5 = var4.getBlockY() - 3;

      for (int var6 = 0; var6 < 8; var6++) {
         double var7 = auV[var6] * auY[var6] * this.auU.get().floatValue();
         double var9 = 0.42;
         double var11 = auW[var6] * auY[var6] * this.auU.get().floatValue();
         double var13 = var4.getBlockX() + 0.5 + auV[var6] * auY[var6] * 0.3;
         double var15 = var4.getBlockY();
         double var17 = var4.getBlockZ() + 0.5 + auW[var6] * auY[var6] * 0.3;
         int var19 = var4.getBlockX();
         int var20 = var4.getBlockY();
         int var21 = var4.getBlockZ();

         label75:
         for (int var22 = 0; var22 < 60; var22++) {
            var13 += var7;
            var15 += var9;
            var17 += var11;
            var7 *= 0.91;
            var9 = (var9 - 0.08) * 0.98;
            var11 *= 0.91;
            int var23 = floor(var13);
            int var24 = floor(var15);
            int var25 = floor(var17);
            if (var23 != var19 || var24 != var20 || var25 != var21) {
               if (var24 < var5 || !var1.B(var24) || !this.a(var1, var23, var24, var25)) {
                  break;
               }

               int var26 = var19;
               int var27 = var20;
               int var28 = var21;

               while (var26 != var23 || var27 != var24 || var28 != var25) {
                  if (var26 != var23) {
                     var26 += Integer.compare(var23, var26);
                  }

                  if (var27 != var24) {
                     var27 += Integer.compare(var24, var27);
                  }

                  if (var28 != var25) {
                     var28 += Integer.compare(var25, var28);
                  }

                  if (var27 < var5 || !var1.B(var27) || !this.a(var1, var26, var27, var28)) {
                     continue label75;
                  }

                  if (var1.B(var27 - 1) && MinecraftBlockExaminer.e(var1.q(var26, var27 - 1, var28))) {
                     Vector var29 = new Vector(var26 + 0.5 + auV[var6] * auY[var6] * 0.3, (double)var27, var28 + 0.5 + auW[var6] * auY[var6] * 0.3);
                     var2.a(new JumpingExaminer$JumpCallback(var29));
                     Vector var30 = new Vector(var26, var27, var28);
                     PathPoint var31 = var2.a(var30, 1.5F);
                     var31.g(ImmutableList.of(var29, var30));
                     var3.add(var31);
                     continue label75;
                  }
               }

               var19 = var23;
               var20 = var24;
               var21 = var25;
            }
         }
      }
   }

   @Override
   public BlockExaminer$StandableState a(BlockSource var1, PathPoint var2) {
      return BlockExaminer$StandableState.IGNORE;
   }

   @Override
   public float b(BlockSource var1, PathPoint var2) {
      return 0.0F;
   }

   private boolean a(BlockSource var1, int var2, int var3, int var4) {
      int var5 = this.auT.get();

      for (int var6 = 0; var6 < var5; var6++) {
         if (!MinecraftBlockExaminer.a(var1.q(var2, var3 + var6, var4))) {
            return false;
         }
      }

      return true;
   }

   @Override
   public BlockExaminer$PassableState c(BlockSource var1, PathPoint var2) {
      return BlockExaminer$PassableState.IGNORE;
   }

   private static int floor(double var0) {
      int var2 = (int)var0;
      return var0 < var2 ? var2 - 1 : var2;
   }
}
