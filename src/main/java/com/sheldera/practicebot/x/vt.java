package com.sheldera.practicebot.x;

final class vt {
   private static final double dCc = 24.0;
   private static final int dCd = 24;
   private static final double dCe = 0.58;
   private static final double dCf = 0.99;
   private static final double dCg = 0.05;
   private static final double dCh = 0.05;
   private static final double[] dCi = new double[24];
   private static final double[] dCj;
   private static final double[] dCk;
   private static final double[] dCl;
   private final double[] dCm = new double[25];
   private final double[] dCn = new double[25];
   private final double[] dCo = new double[25];
   private final double[] dCp = new double[25];
   private final double[] dCq = new double[25];
   private final double[] dCr = new double[25];

   vt(double var1, double var3, double var5, double var7, double var9) {
      this.dCp[0] = var1;
      this.dCq[0] = var3;
      this.dCr[0] = var5;
      double var11 = Math.sqrt(var1 * var1 + var5 * var5);
      double var13 = Math.max(0.34, Math.min(0.78, var11 + 0.16));

      for (int var15 = 0; var15 < 24; var15++) {
         this.dCm[var15 + 1] = this.dCm[var15] + this.dCp[var15];
         this.dCn[var15 + 1] = this.dCn[var15] + this.dCq[var15];
         this.dCo[var15 + 1] = this.dCo[var15] + this.dCr[var15];
         double var16 = this.dCp[var15] + var7 * dCi[var15];
         double var18 = this.dCq[var15];
         double var20 = this.dCr[var15] + var9 * dCi[var15];
         double var22 = Math.sqrt(var16 * var16 + var20 * var20);
         if (var22 > var13) {
            double var24 = var13 / var22;
            var16 *= var24;
            var20 *= var24;
         }

         this.dCp[var15 + 1] = var16;
         this.dCq[var15 + 1] = var18;
         this.dCr[var15 + 1] = var20;
      }
   }

   void a(double var1, double var3, double[] var5) {
      if (var5 == null || var5.length < 3) {
         throw new IllegalArgumentException("result must contain at least three elements");
      } else if (!(var1 > 0.0)) {
         var5[0] = 0.0;
         var5[1] = 0.0;
         var5[2] = 0.0;
      } else {
         double var6 = Math.min(24.0, var1);
         int var8 = Math.min(24, (int)Math.floor(var6));
         double var9 = this.dCm[var8];
         double var11 = this.dCn[var8];
         double var13 = this.dCo[var8];
         double var15 = var6 - var8;
         if (var15 > 1.0E-6 && var8 < 24) {
            var9 += this.dCp[var8] * var15;
            var11 += this.dCq[var8] * var15;
            var13 += this.dCr[var8] * var15;
         }

         double var17 = Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13);
         if (var17 > var3) {
            double var19 = var3 / var17;
            var9 *= var19;
            var11 *= var19;
            var13 *= var19;
         }

         var5[0] = var9;
         var5[1] = var11;
         var5[2] = var13;
      }
   }

   static int QT() {
      return dCj.length;
   }

   static double dE(int var0) {
      return dCj[var0];
   }

   static double dF(int var0) {
      return dCk[var0];
   }

   static double dG(int var0) {
      return dCl[var0];
   }

   static {
      for (int var0 = 0; var0 < dCi.length; var0++) {
         dCi[var0] = Math.pow(0.58, var0);
      }

      int var8 = 0;

      for (double var1 = 1.0; var1 <= 24.0; var1 += 0.05) {
         var8++;
      }

      dCj = new double[var8];
      dCk = new double[var8];
      dCl = new double[var8];
      int var9 = 0;

      for (double var2 = 1.0; var2 <= 24.0; var2 += 0.05) {
         double var4 = Math.pow(0.99, var2);
         double var6 = (1.0 - var4) / 0.010000000000000009;
         dCj[var9] = var2;
         dCk[var9] = var6;
         dCl[var9] = 4.999999999999996 * (var2 - var6);
         var9++;
      }
   }
}
