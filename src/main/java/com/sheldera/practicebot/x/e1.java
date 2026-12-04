package com.sheldera.practicebot.x;

import java.util.Arrays;

public class e1 {
   public static e0 a(double[][] var0) {
      int var1 = var0.length;
      int var2 = var0[0].length;
      double[] var3 = new double[var2];
      double[] var4 = new double[var2];
      Arrays.fill(var3, Double.MAX_VALUE);
      Arrays.fill(var4, -Double.MAX_VALUE);

      for (int var5 = 0; var5 < var1; var5++) {
         double[] var6 = var0[var5];

         for (int var7 = 0; var7 < var2; var7++) {
            var3[var7] = var6[var7] < var3[var7] ? var6[var7] : var3[var7];
            var4[var7] = var6[var7] > var4[var7] ? var6[var7] : var4[var7];
         }
      }

      double[] var8 = new double[var2];

      for (int var9 = 0; var9 < var2; var9++) {
         var8[var9] = a(var3[var9], var4[var9]);
      }

      return new e0(var8);
   }

   public static e0 a(double[] var0, int var1) {
      int var2 = var0.length / var1;
      double[] var3 = new double[var1];
      double[] var4 = new double[var1];
      Arrays.fill(var3, Double.MAX_VALUE);
      Arrays.fill(var4, -Double.MAX_VALUE);

      for (int var5 = 0; var5 < var2; var5++) {
         int var6 = var5 * var1;

         for (int var7 = 0; var7 < var1; var7++) {
            var3[var7] = var0[var7 + var6] < var3[var7] ? var0[var7 + var6] : var3[var7];
            var4[var7] = var0[var7 + var6] > var4[var7] ? var0[var7 + var6] : var4[var7];
         }
      }

      double[] var8 = new double[var1];

      for (int var9 = 0; var9 < var1; var9++) {
         var8[var9] = a(var3[var9], var4[var9]);
      }

      return new e0(var8);
   }

   private static double a(double var0, double var2) {
      double var4 = 1.0001;
      var0 *= var0 > 0.0 ? 1.0 / var4 : var4;
      var2 *= var2 > 0.0 ? var4 : 1.0 / var4;
      double var6 = var2 - var0;
      if (var0 > 0.0 && var6 < var0) {
         var6 = var0;
      } else if (var2 < 0.0 && var2 < -var6) {
         var6 = -var2;
      }

      if (var6 == 0.0) {
         return 0.0;
      } else {
         double var8;
         if (Math.abs(var6 - 1.0) < 1.0E-4) {
            var8 = Math.log1p(var6 - 1.0) / Math.log(2.0);
         } else {
            var8 = Math.log(var6) / Math.log(2.0);
         }

         var8 = Math.ceil(var8);
         double var10 = Math.pow(2.0, var8);
         if (var2 <= 0.0) {
            return -var10 - var2;
         } else {
            if (var10 < var0) {
            }

            return var10 - var0;
         }
      }
   }
}
