package com.sheldera.practicebot.x;

import java.util.SplittableRandom;
import java.util.concurrent.ThreadLocalRandom;

public final class qe {
   private final SplittableRandom cHb;
   private final double cHc;
   private final double cHd;
   private final double cHe;
   private qf cHf;
   private qf cHg;
   private long cHh;
   private long cHi;
   private long cHj;

   public qe() {
      this(ThreadLocalRandom.current().nextLong());
   }

   public qe(long var1) {
      this.cHb = new SplittableRandom(var1);
      this.cHc = this.c(-0.1, 0.1);
      this.cHd = this.c(-0.035, 0.035);
      this.cHe = this.c(0.88, 1.12);
   }

   public void reset() {
      this.cHf = null;
      this.cHg = null;
      this.cHh = 0L;
      this.cHi = 0L;
      this.cHj = 0L;
   }

   public qf a(int var1, int var2, long var3, boolean var5) {
      int var6 = ad(var1, 0, 3);
      int var7 = ad(var2, 0, 100);
      if (this.cHf != null && this.cHg != null) {
         qf var11 = this.bj(var3);
         if (!var5 && var3 >= this.cHj) {
            this.cHf = var11;
            this.cHg = this.aj(var6, var7);
            this.cHh = var3;
            long var9 = Math.round((95L + this.cHb.nextLong(96L)) * this.cHe);
            this.cHi = var3 + Math.max(80L, var9);
            this.b(var6, var7, var3);
            var11 = this.cHf;
         }

         return var11;
      } else {
         qf var8 = this.aj(var6, var7);
         this.cHf = var8;
         this.cHg = var8;
         this.cHh = var3;
         this.cHi = var3;
         this.b(var6, var7, var3);
         return var8;
      }
   }

   public static qg a(qf var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
      if (var0 != null && i(var1, var3, var5, var7, var9, var11, var13, var15) && !(var11 <= var5) && !(var13 <= var7) && !(var15 <= var9)) {
         double var17 = (var5 + var11) * 0.5;
         double var19 = (var9 + var15) * 0.5;
         double var21 = var17 - var1;
         double var23 = var19 - var3;
         double var25 = Math.hypot(var21, var23);
         if (var25 < 1.0E-5) {
            var21 = 0.0;
            var23 = 1.0;
         } else {
            var21 /= var25;
            var23 /= var25;
         }

         double var27 = -var23;
         double var31 = Math.min(var11 - var5, var15 - var9) * 0.42;
         double var33 = var17 + var27 * var0.Gw() * var31 + var21 * var0.Gy() * var31;
         double var35 = var19 + var21 * var0.Gw() * var31 + var23 * var0.Gy() * var31;
         double var37 = 0.015;
         var33 = d(var33, var5 + var37, var11 - var37);
         var35 = d(var35, var9 + var37, var15 - var37);
         double var39 = var7 + var0.Gx() * (var13 - var7);
         var39 = d(var39, var7 + 0.08, var13 - 0.08);
         return new qg(var33, var39, var35);
      } else {
         throw new IllegalArgumentException("invalid combat gaze geometry");
      }
   }

   private qf bj(long var1) {
      if (this.cHi > this.cHh && var1 < this.cHi) {
         double var3 = d((double)(var1 - this.cHh) / (this.cHi - this.cHh), 0.0, 1.0);
         double var5 = var3 * var3 * (3.0 - 2.0 * var3);
         return new qf(h(this.cHf.Gw(), this.cHg.Gw(), var5), h(this.cHf.Gx(), this.cHg.Gx(), var5), h(this.cHf.Gy(), this.cHg.Gy(), var5));
      } else {
         return this.cHg;
      }
   }

   private qf aj(int var1, int var2) {
      double var3 = 0.58 + var2 / 100.0 * 0.42;
      double var5 = new double[]{0.46, 0.39, 0.33, 0.28}[var1] * var3;
      double var7 = new double[]{0.17, 0.145, 0.12, 0.1}[var1] * var3;
      double var9 = new double[]{0.18, 0.15, 0.12, 0.1}[var1] * var3;
      double var11 = new double[]{0.68, 0.7, 0.72, 0.74}[var1] + this.cHd;
      return new qf(d(this.cHc + this.Gv() * var5, -0.56, 0.56), d(var11 + this.Gv() * var7, 0.52, 0.87), d(this.Gv() * var9, -0.24, 0.24));
   }

   private void b(int var1, int var2, long var3) {
      long var5 = new long[]{500L, 410L, 320L, 240L}[var1];
      long var7 = new long[]{360L, 320L, 280L, 240L}[var1];
      double var9 = 0.9 + var2 / 100.0 * 0.2;
      long var11 = Math.round((var5 + this.cHb.nextLong(var7 + 1L)) * this.cHe * var9);
      this.cHj = var3 + Math.max(180L, var11);
   }

   private double Gv() {
      return this.cHb.nextDouble() + this.cHb.nextDouble() - 1.0;
   }

   private double c(double var1, double var3) {
      return var1 + this.cHb.nextDouble() * (var3 - var1);
   }

   private static double h(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private static int ad(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static double d(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private static boolean i(double... var0) {
      for (double var4 : var0) {
         if (!Double.isFinite(var4)) {
            return false;
         }
      }

      return true;
   }
}
