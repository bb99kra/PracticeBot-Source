package com.sheldera.practicebot.x;

import java.util.Arrays;

public class m implements k {
   public static final m ad = new m();

   @Override
   public double a(long[] var1, long[] var2) {
      double var3 = 0.0;

      for (int var5 = 0; var5 < var1.length; var5++) {
         double var6 = k0.g(var1[var5]) - k0.g(var2[var5]);
         var3 += Math.abs(var6);
      }

      return var3;
   }

   @Override
   public void a(double var1, long[] var3, long[] var4, long[] var5) {
      for (int var6 = 0; var6 < var3.length; var6++) {
         double var7 = k0.g(var3[var6]);
         var4[var6] = k0.e(var7 - var1);
         var5[var6] = k0.e(var7 + var1);
      }
   }

   @Deprecated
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
            double var15 = k0.g(var12) - k0.g(var1[var11]);
            var4[var11] = Math.abs(var15);
         }

         Arrays.sort(var4);

         for (int var17 = 1; var17 < var4.length; var17++) {
            var4[var17] += var4[var17 - 1];
         }
      }
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName();
   }
}
