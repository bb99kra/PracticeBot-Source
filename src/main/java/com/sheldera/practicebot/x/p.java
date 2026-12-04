package com.sheldera.practicebot.x;

import java.util.Arrays;

public class p implements k {
   public static final k ag = new p(new f1());
   private final f0 ah;

   public p(f0 var1) {
      this.ah = var1;
   }

   @Override
   public double a(long[] var1, long[] var2) {
      double var3 = 0.0;
      double[] var5 = new double[var1.length];
      double[] var6 = new double[var2.length];
      this.ah.a(var1, var5);
      this.ah.a(var2, var6);

      for (int var7 = 0; var7 < var1.length; var7++) {
         double var8 = var5[var7] - var6[var7];
         var3 += var8 * var8;
      }

      return Math.sqrt(var3);
   }

   @Override
   public void a(double var1, long[] var3, long[] var4, long[] var5) {
      double[] var6 = new double[var3.length];
      double[] var7 = new double[var4.length];
      double[] var8 = new double[var5.length];
      this.ah.a(var3, var6);

      for (int var9 = 0; var9 < var3.length; var9++) {
         var7[var9] = var6[var9] - var1;
         var8[var9] = var6[var9] + var1;
      }

      this.ah.a(var7, var4);
      this.ah.a(var8, var5);
   }

   @Override
   public void a(long[] var1, long[] var2, int var3, double[] var4) {
      long var5 = 1L << var3 - 1;
      if (var5 >= 0L) {
         long var7 = -1L << var3;
         long var9 = ~var7 >> 1;

         for (int var11 = 0; var11 < var2.length; var11++) {
            long var12 = var2[var11] & var7;
            boolean var14 = var1[var11] > (var12 | var9);
            var12 |= var14 ? var9 : var5;
            double var15 = this.ah.f(var12) - this.ah.f(var1[var11]);
            var4[var11] = var15 * var15;
         }

         Arrays.sort(var4);

         for (int var17 = 1; var17 < var4.length; var17++) {
            var4[var17] += var4[var17 - 1];
         }

         for (int var18 = 0; var18 < var4.length; var18++) {
            var4[var18] = Math.sqrt(var4[var18]);
         }
      }
   }
}
