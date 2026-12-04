package com.sheldera.practicebot.x;

public final class pr {
   private pr() {
   }

   public static ps a(pt var0, long var1) {
      if (var0 == null) {
         throw new IllegalArgumentException("state cannot be null");
      } else if (var1 < 0L) {
         throw new IllegalArgumentException("now cannot be negative");
      } else if (var1 >= var0.Fp()) {
         return ps.RESOLVE;
      } else {
         return var0.Fl() && var0.Fm() > 0 && var0.Fn() == var0.Fm() ? ps.RESOLVE : ps.WAIT;
      }
   }

   public static boolean aa(double var0) {
      return Double.isFinite(var0) && var0 > 1.0E-6;
   }

   public static double a(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (!i(var0, var2, var4, var6, var8, var10)) {
         return 0.0;
      } else {
         double var12 = Math.hypot(var8, var10);
         return var12 < 1.0E-6 ? 0.0 : (var4 - var0) * (var8 / var12) + (var6 - var2) * (var10 / var12);
      }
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
