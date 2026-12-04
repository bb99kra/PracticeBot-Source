package com.sheldera.practicebot.x;

import org.bukkit.util.Vector;

final class px {
   static final double cEu = 0.99;
   static final double cEv = 0.05;
   private static final long cEw = 300L;
   private static final long cEx = 700L;

   private px() {
   }

   static long a(pO var0, double var1, int var3, double var4) {
      double var6 = d(var1, 2.0, 11.0);
      int var8 = Math.max(0, Math.min(3, var3));

      double var9 = switch (var0) {
         case PRE_CART, LEDGE -> 35.0;
         case PRE_RAIL -> -25.0;
         case INSTA, BLOCK_CART -> -80.0;
         case PEARL_CART -> 10.0;
         case CHAIN -> -10.0;
         case XBOW -> 0.0;
      };
      double var11 = (3 - var8) * 24.0;
      double var13 = d(var4, 0.85, 1.18);
      long var15 = Math.round((260.0 + var6 * 40.0 + var9 + var11) * var13);

      long var17 = switch (var0) {
         case INSTA, BLOCK_CART -> 250L;
         case PEARL_CART -> 275L;
         default -> 300L;
      };

      long var19 = switch (var0) {
         case INSTA, BLOCK_CART -> 375L;
         case PEARL_CART -> 425L;
         default -> 700L;
      };
      return Math.max(var17, Math.min(var19, var15));
   }

   static long s(long var0, long var2) {
      long var4 = Math.max(0L, var2);
      return var0 > 0L ? Math.min(var0, var4) : var4;
   }

   static float bg(long var0) {
      float var2 = Math.min(1.0F, Math.max(0.0F, (float)var0) / 1000.0F);
      return Math.min(1.0F, (var2 * var2 + var2 * 2.0F) / 3.0F);
   }

   static Vector b(Vector var0, float var1) {
      if (var0 != null && m(var0) && !(var0.lengthSquared() < 1.0E-8) && !(var1 < 0.1F)) {
         double var2 = 3.0 * Math.min(1.0, (double)var1);
         double var4 = Math.hypot(var0.getX(), var0.getZ());
         if (var4 < 1.0E-5) {
            return var0.clone().normalize().multiply(var2);
         } else {
            Vector var6 = new Vector(var0.getX(), 0.0, var0.getZ()).normalize();
            double var7 = var0.getY();
            double var9 = f(var4, var7, var2);
            double var11 = var9;
            double var13 = Double.POSITIVE_INFINITY;

            for (double var15 = Math.max(-68.0, var9 - 18.0); var15 <= Math.min(55.0, var9 + 18.0); var15 += 0.5) {
               Vector var17 = a(var6, var2, var15);
               double var18 = a(var17, var4);
               if (Double.isFinite(var18)) {
                  double var20 = Math.abs(var18 - var7);
                  if (var20 < var13) {
                     var13 = var20;
                     var11 = var15;
                  }
               }
            }

            double var26 = Math.max(-68.0, var11 - 0.55);
            double var27 = Math.min(55.0, var11 + 0.55);

            for (double var19 = var26; var19 <= var27; var19 += 0.025) {
               Vector var21 = a(var6, var2, var19);
               double var22 = a(var21, var4);
               if (Double.isFinite(var22)) {
                  double var24 = Math.abs(var22 - var7);
                  if (var24 < var13) {
                     var13 = var24;
                     var11 = var19;
                  }
               }
            }

            Vector var28 = a(var6, var2, var11);
            return m(var28) ? var28 : null;
         }
      } else {
         return null;
      }
   }

   static double a(Vector var0, double var1) {
      if (var0 != null && m(var0) && !(var1 < 0.0)) {
         Vector var3 = new Vector();
         Vector var4 = var0.clone();
         double var5 = 0.0;
         double var7 = 0.0;

         for (int var9 = 0; var9 < 80; var9++) {
            Vector var10 = var3.clone().add(var4);
            double var11 = Math.hypot(var10.getX(), var10.getZ());
            if (var11 >= var1 && var11 > var5 + 1.0E-8) {
               double var13 = (var1 - var5) / (var11 - var5);
               return var7 + (var10.getY() - var7) * d(var13, 0.0, 1.0);
            }

            var3 = var10;
            var5 = var11;
            var7 = var10.getY();
            var4.multiply(0.99);
            var4.setY(var4.getY() - 0.05);
         }

         return Double.NaN;
      } else {
         return Double.NaN;
      }
   }

   private static double f(double var0, double var2, double var4) {
      double var6 = var4 * var4;
      double var8 = var6 * var6 - 0.05 * (0.05 * var0 * var0 + 2.0 * var2 * var6);
      if (var8 < 0.0) {
         return Math.toDegrees(Math.atan2(var2, var0));
      } else {
         double var10 = (var6 - Math.sqrt(var8)) / (0.05 * var0);
         return Math.toDegrees(Math.atan(var10));
      }
   }

   private static Vector a(Vector var0, double var1, double var3) {
      double var5 = Math.toRadians(var3);
      double var7 = Math.cos(var5) * var1;
      return var0.clone().multiply(var7).setY(Math.sin(var5) * var1);
   }

   private static boolean m(Vector var0) {
      return Double.isFinite(var0.getX()) && Double.isFinite(var0.getY()) && Double.isFinite(var0.getZ());
   }

   private static double d(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }
}
