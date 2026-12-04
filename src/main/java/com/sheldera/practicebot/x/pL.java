package com.sheldera.practicebot.x;

import java.util.ArrayDeque;
import java.util.Deque;

final class pL {
   private static final int cFe = 24;
   private static final double cFf = 0.72;
   private static final double cFg = 0.085;
   private final Deque<pN> cFh = new ArrayDeque<>(24);
   private double cFi = 1.0;
   private double cFj;
   private int cFk;

   void a(long var1, double var3, double var5, double var7, double var9, double var11, double var13, boolean var15) {
      if (var1 >= 0L && i(var3, var5, var7, var9, var11, var13)) {
         pN var16 = this.cFh.peekLast();
         if (var16 == null || var1 > var16.FW()) {
            double[] var17 = g(var9, var13, 0.72);
            pN var18 = new pN(var1, var3, var5, var7, var17[0], var11, var17[1], var15);
            if (var16 != null) {
               this.a(var16, var18);
            }

            this.cFh.addLast(var18);

            while (this.cFh.size() > 24) {
               this.cFh.removeFirst();
            }
         }
      }
   }

   pM a(long var1, double var3, double var5) {
      pN var7 = this.cFh.peekLast();
      if (var7 == null) {
         return new pM(0.0, 0.0, 0.0, 0.0, 1.0, 0.0);
      } else {
         double var8 = d(var1 / 50.0, 0.0, 12.0) * this.cFi;
         pN var10 = this.FS();
         double var11 = 0.0;
         double var13 = 0.0;
         if (var10 != null) {
            double var15 = Math.max(1.0, (var7.FW() - var10.FW()) / 50.0);
            var11 = d((var7.FX() - var10.FX()) / var15, -0.085, 0.085);
            var13 = d((var7.FZ() - var10.FZ()) / var15, -0.085, 0.085);
         }

         double var33 = var7.x() + var7.FX() * var8 + 0.5 * var11 * var8 * var8;
         double var17 = var7.z() + var7.FZ() * var8 + 0.5 * var13 * var8 * var8;
         double var19 = var7.x() - var3;
         double var21 = var7.z() - var5;
         double var23 = Math.hypot(var19, var21);
         if (var23 > 1.0E-4) {
            double var25 = -var21 / var23;
            double var27 = var19 / var23;
            double var29 = this.cFj * Math.min(0.85, var8 * 0.07);
            var33 += var25 * var29;
            var17 += var27 * var29;
         }

         double var34 = var7.y();
         if (!var7.Ga()) {
            var34 += var7.FY() * var8 - 0.035 * var8 * var8;
            var34 = Math.max(var7.y() - 3.25, var34);
         }

         double var36 = this.FR();
         double var37 = Math.min(1.0, this.cFh.size() / 9.0);
         double var31 = d(var37 * (1.0 - var36 * 0.62), 0.08, 1.0);
         return new pM(var33, var34, var17, var31, var36, this.cFj);
      }
   }

   void a(boolean var1, double var2) {
      if (Double.isFinite(var2)) {
         this.cFk++;
         if (var1) {
            this.cFi = this.cFi + (1.0 - this.cFi) * 0.28;
         } else {
            double var4 = d(var2, -2.5, 2.5) * 0.035;
            this.cFi = d(this.cFi + var4, 0.72, 1.34);
         }
      }
   }

   int FO() {
      return this.cFh.size();
   }

   int FP() {
      return this.cFk;
   }

   double FQ() {
      return this.cFi;
   }

   private void a(pN var1, pN var2) {
      double var3 = var2.x() - var1.x();
      double var5 = var2.z() - var1.z();
      double var7 = Math.hypot(var1.FX(), var1.FZ());
      double var9 = Math.hypot(var3, var5);
      if (!(var7 < 0.045) && !(var9 < 0.015)) {
         double var11 = var1.FX() * var5 - var1.FZ() * var3;
         double var13 = var11 / Math.max(0.02, var7 * var9);
         this.cFj = d(this.cFj * 0.84 + d(var13, -1.0, 1.0) * 0.16, -1.0, 1.0);
      } else {
         this.cFj *= 0.94;
      }
   }

   private double FR() {
      if (this.cFh.size() < 3) {
         return 0.65;
      } else {
         pN var1 = null;
         double var2 = 0.0;
         int var4 = 0;

         for (pN var6 : this.cFh) {
            if (var1 != null) {
               double var7 = Math.atan2(var1.FZ(), var1.FX());
               double var9 = Math.atan2(var6.FZ(), var6.FX());
               double var11 = Math.abs(ab(var9 - var7));
               if (Math.hypot(var1.FX(), var1.FZ()) > 0.04 || Math.hypot(var6.FX(), var6.FZ()) > 0.04) {
                  var2 += Math.min(Math.PI, var11) / Math.PI;
                  var4++;
               }
            }

            var1 = var6;
         }

         return var4 == 0 ? 0.25 : d(var2 / var4, 0.0, 1.0);
      }
   }

   private pN FS() {
      if (this.cFh.size() < 2) {
         return null;
      } else {
         pN var1 = null;

         for (pN var3 : this.cFh) {
            if (var3 == this.cFh.peekLast()) {
               return var1;
            }

            var1 = var3;
         }

         return var1;
      }
   }

   private static double[] g(double var0, double var2, double var4) {
      double var6 = Math.hypot(var0, var2);
      if (!(var6 <= var4) && !(var6 < 1.0E-8)) {
         double var8 = var4 / var6;
         return new double[]{var0 * var8, var2 * var8};
      } else {
         return new double[]{var0, var2};
      }
   }

   private static double ab(double var0) {
      while (var0 <= -Math.PI) {
         var0 += Math.PI * 2;
      }

      while (var0 > Math.PI) {
         var0 -= Math.PI * 2;
      }

      return var0;
   }

   private static boolean i(double... var0) {
      for (double var4 : var0) {
         if (!Double.isFinite(var4)) {
            return false;
         }
      }

      return true;
   }

   private static double d(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }
}
