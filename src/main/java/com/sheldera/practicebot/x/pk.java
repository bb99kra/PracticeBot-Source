package com.sheldera.practicebot.x;

import java.util.Objects;

public final class pk {
   private pk() {
   }

   public static pn ai(int var0, int var1) {
      int var2 = cx(var0);
      int var3 = cx(var1);
      int[] var4 = new int[]{4, 3, 2, 1};
      int[] var5 = new int[]{7, 6, 4, 3};
      int[] var6 = new int[]{3, 2, 1, 1};
      int[] var7 = new int[]{5, 4, 3, 2};
      int[] var8 = new int[]{2, 2, 1, 1};
      int[] var9 = new int[]{4, 3, 2, 2};
      int[] var10 = new int[]{5, 4, 3, 2};
      int[] var11 = new int[]{9, 8, 6, 5};
      double[] var12 = new double[]{0.72, 0.82, 0.91, 0.96};
      int var13 = var3 >= 2 ? 1 : 0;
      int var14 = Math.max(1, var4[var2] - var13);
      int var15 = Math.max(var14, var5[var2] - var13);
      int var16 = Math.max(1, var6[var2] - (var3 == 3 ? 1 : 0));
      int var17 = Math.max(var16, var7[var2] - (var3 == 3 ? 1 : 0));
      double var18 = var3 * 0.005;
      return new pn(var2, var3, var14, var15, var16, var17, var8[var2], var9[var2], var10[var2], var11[var2], var12[var2] - var18);
   }

   public static po a(pn var0, pO var1, double var2, double var4, double var6) {
      Objects.requireNonNull(var0, "profile");
      Objects.requireNonNull(var1, "technique");
      a(var2, "tempoRoll");
      a(var4, "executionRoll");
      a(var6, "missShapeRoll");
      int var8 = var2 < 0.2 ? -1 : (var2 > 0.8 ? 1 : 0);
      int var9 = a(var0.EV(), var0.EW(), var2);
      int var10 = a(var0.EX(), var0.EY(), var2);
      int var11 = a(var0.EZ(), var0.Fa(), var2);
      int var12 = a(var0.Fb(), var0.Fc(), var2);

      byte var13 = switch (var1) {
         case PRE_CART, PEARL_CART, LEDGE -> 2;
         case PRE_RAIL, INSTA, XBOW, BLOCK_CART, CHAIN -> 1;
      };
      int var14 = Math.max(0, var13 + var8);
      pm var15 = var4 < var0.e(var1) ? pm.NONE : z(var6);
      if (var15 == pm.EARLY_RELEASE) {
         var14 = Math.max(0, var14 - 1);
      }

      return new po(var1, var9, var10, var11, var14, var12, var8, var15);
   }

   private static pm z(double var0) {
      if (var0 < 0.27) {
         return pm.EARLY_RELEASE;
      } else if (var0 < 0.56) {
         return pm.LATE_RELEASE;
      } else {
         return var0 < 0.82 ? pm.PLACEMENT_FUMBLE : pm.AIM_ABORT;
      }
   }

   private static int a(int var0, int var1, double var2) {
      return var0 + (int)Math.round((var1 - var0) * var2);
   }

   static int cx(int var0) {
      return Math.max(0, Math.min(3, var0));
   }

   static void c(int var0, int var1, String var2) {
      if (var0 < 0 || var1 < var0) {
         throw new IllegalArgumentException("invalid " + var2 + " range");
      }
   }

   private static void a(double var0, String var2) {
      if (!Double.isFinite(var0) || var0 < 0.0 || var0 > 1.0) {
         throw new IllegalArgumentException(var2 + " must be in [0, 1]");
      }
   }
}
