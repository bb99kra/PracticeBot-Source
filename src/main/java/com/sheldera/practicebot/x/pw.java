package com.sheldera.practicebot.x;

final class pw {
   private static final double cEr = 0.12;
   private static final double cEs = 0.68;
   private static final double cEt = 1.0E-9;

   private pw() {
   }

   static boolean b(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = var4 - var0;
      double var14 = var6 - var2;
      double var16 = Math.hypot(var12, var14);
      if (Double.isFinite(var16) && !(var16 < 1.0E-9)) {
         var12 /= var16;
         var14 /= var16;
         double var18 = var8 - var4;
         double var20 = var10 - var6;
         double var22 = var18 * var12 + var20 * var14;
         double var24 = Math.abs(var18 * var14 - var20 * var12);
         return var22 <= 0.12 || var24 >= 0.68;
      } else {
         return false;
      }
   }

   static boolean a(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22,
      double var24
   ) {
      if (j(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var20, var22, var24)
         && !(var24 < 0.0)
         && !(var12 > var18)
         && !(var14 > var20)
         && !(var16 > var22)) {
         double[] var26 = new double[]{var0, var2, var4};
         double[] var27 = new double[]{var6 - var0, var8 - var2, var10 - var4};
         double[] var28 = new double[]{var12 - var24, var14 - var24 * 0.35, var16 - var24};
         double[] var29 = new double[]{var18 + var24, var20 + var24 * 0.35, var22 + var24};
         double var30 = 0.0;
         double var32 = 1.0;

         for (int var34 = 0; var34 < 3; var34++) {
            if (Math.abs(var27[var34]) < 1.0E-9) {
               if (var26[var34] < var28[var34] || var26[var34] > var29[var34]) {
                  return false;
               }
            } else {
               double var35 = (var28[var34] - var26[var34]) / var27[var34];
               double var37 = (var29[var34] - var26[var34]) / var27[var34];
               if (var35 > var37) {
                  double var39 = var35;
                  var35 = var37;
                  var37 = var39;
               }

               var30 = Math.max(var30, var35);
               var32 = Math.min(var32, var37);
               if (var30 > var32) {
                  return false;
               }
            }
         }

         return var32 >= 0.0 && var30 <= 0.99999;
      } else {
         return true;
      }
   }

   private static boolean j(double... var0) {
      for (double var4 : var0) {
         if (!Double.isFinite(var4)) {
            return false;
         }
      }

      return true;
   }
}
