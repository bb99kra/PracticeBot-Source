package com.sheldera.practicebot.x;

import java.util.Arrays;

public class s implements q {
   private final h1 al;
   private final double[] am;
   private final double[] an;

   public s(h1 var1, int var2) {
      this.al = var1;
      this.am = new double[var2];
      Arrays.fill(this.am, Double.NEGATIVE_INFINITY);
      this.an = new double[var2];
      Arrays.fill(this.an, Double.POSITIVE_INFINITY);
   }

   @Override
   public double a(long[] var1, long[] var2) {
      double var3 = 0.0;
      double[] var5 = new double[var1.length >> 1];
      double[] var6 = new double[var1.length >> 1];
      double[] var7 = new double[var2.length >> 1];
      double[] var8 = new double[var2.length >> 1];
      this.al.a(var1, var5, var6);
      this.al.a(var2, var7, var8);

      for (int var9 = 0; var9 < var5.length; var9++) {
         double var10 = 0.0;
         if (var6[var9] < var7[var9]) {
            var10 = var7[var9] - var6[var9];
         } else if (var5[var9] > var8[var9]) {
            var10 = var5[var9] - var8[var9];
         }

         var3 += var10 * var10;
      }

      return Math.sqrt(var3);
   }

   @Override
   public void a(double var1, long[] var3, long[] var4, long[] var5) {
      int var6 = var3.length >> 1;
      double[] var7 = new double[var6];
      double[] var8 = new double[var6];
      double[] var9 = new double[var6];
      double[] var10 = new double[var6];
      this.al.a(var3, var7, var8);

      for (int var11 = 0; var11 < var6; var11++) {
         var9[var11] = var7[var11] - var1;
         var10[var11] = var8[var11] + var1;
      }

      this.al.a(this.am, var9, var4);
      this.al.a(var10, this.an, var5);
   }

   @Override
   public void a(long[] var1, long[] var2, int var3, double[] var4) {
      long var5 = 1L << var3 - 1;
      if (var5 >= 0L) {
         long[] var7 = new long[var2.length];
         long var8 = -1L << var3;
         long var10 = ~var8 >> 1;

         for (int var12 = 0; var12 < var2.length; var12++) {
            long var13 = var2[var12] & var8;
            boolean var15 = var1[var12] > (var13 | var10);
            var13 |= var15 ? var10 : var5;
            var7[var12] = var13;
         }

         int var20 = var1.length >> 1;
         double[] var22 = new double[var20];
         double[] var14 = new double[var20];
         double[] var23 = new double[var20];
         double[] var16 = new double[var20];
         this.al.a(var1, var22, var14);
         this.al.a(var7, var23, var16);

         for (int var17 = 0; var17 < var20; var17++) {
            double var18 = 0.0;
            if (var14[var17] < var23[var17]) {
               var18 = var23[var17] - var14[var17];
            } else if (var22[var17] > var16[var17]) {
               var18 = var22[var17] - var16[var17];
            }

            var4[var17] = var18 * var18;
         }

         Arrays.sort(var4, 0, var20);

         for (int var24 = 1; var24 < var20; var24++) {
            var4[var24] += var4[var24 - 1];
         }

         for (int var25 = 0; var25 < var4.length; var25++) {
            var4[var25] = Math.sqrt(var4[var25]);
         }
      }
   }
}
