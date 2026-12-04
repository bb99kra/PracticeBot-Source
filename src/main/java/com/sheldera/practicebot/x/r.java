package com.sheldera.practicebot.x;

import java.util.Arrays;

public class r implements q {
   private final h1 ai;
   private final double[] aj;
   private final double[] ak;

   public r(h1 var1, int var2) {
      this.ai = var1;
      this.aj = new double[var2];
      Arrays.fill(this.aj, Double.NEGATIVE_INFINITY);
      this.ak = new double[var2];
      Arrays.fill(this.ak, Double.POSITIVE_INFINITY);
   }

   @Override
   public double a(long[] var1, long[] var2) {
      int var3 = var1.length >> 1;
      double[] var4 = new double[var3];
      double[] var5 = new double[var3];
      double[] var6 = new double[var3];
      double[] var7 = new double[var3];
      this.ai.a(var1, var4, var5);
      this.ai.a(var2, var6, var7);
      double var8 = 0.0;

      for (int var10 = 0; var10 < var3; var10++) {
         double var11 = var4[var10] - var6[var10] + var5[var10] - var7[var10];
         var11 /= 2.0;
         var8 += var11 * var11;
      }

      return Math.sqrt(var8);
   }

   @Override
   public void a(double var1, long[] var3, long[] var4, long[] var5) {
      int var6 = var3.length >> 1;
      double[] var7 = new double[var6];
      double[] var8 = new double[var6];
      double[] var9 = new double[var6];
      double[] var10 = new double[var6];
      this.ai.a(var3, var7, var8);

      for (int var11 = 0; var11 < var6; var11++) {
         double var12 = (var8[var11] + var7[var11]) / 2.0;
         var9[var11] = var12 - var1;
         var10[var11] = var12 + var1;
      }

      this.ai.a(this.aj, var9, var4);
      this.ai.a(var10, this.ak, var5);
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
         this.ai.a(var1, var22, var14);
         this.ai.a(var7, var23, var16);

         for (int var17 = 0; var17 < var20; var17++) {
            double var18 = var22[var17] - var23[var17] + var14[var17] - var16[var17];
            var18 /= 2.0;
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
