package com.sheldera.practicebot.x;

final class ua {
   private static final double dox = 1.0E-8;

   private ua() {
   }

   static boolean c(double var0, double var2, double var4, double var6) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && Double.isFinite(var6)) {
         double var8 = var0 * var0 + var2 * var2;
         double var10 = var4 * var4 + var6 * var6;
         if (!(var8 < 1.0E-8) && !(var10 < 1.0E-8)) {
            double var12 = (var0 * var4 + var2 * var6) / Math.sqrt(var8 * var10);
            return var12 >= -1.0E-6;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
