package com.sheldera.practicebot.x;

final class pu {
   private static final long cEp = 75L;
   private static final long cEq = 420L;

   private pu() {
   }

   static pv b(long var0, boolean var2) {
      if (var0 < 0L || var0 >= 1600L) {
         return var2 ? pv.NORMAL : pv.BLEND;
      } else if (var0 >= 0L && var0 < 75L) {
         return pv.PRESERVE_RAW;
      } else {
         return var0 < 75L || var0 >= 420L && var2 ? pv.NORMAL : pv.BLEND;
      }
   }

   static double be(long var0) {
      return var0 < 420L ? 0.12 : 0.06;
   }

   static double bf(long var0) {
      return var0 < 420L ? 0.48 : 0.3;
   }

   static boolean a(int var0, double var1, double var3, boolean var5, boolean var6) {
      return var0 != 0 && Math.abs(var1) >= 0.85 && (var6 || Math.abs(var1) >= 1.65) && (var3 <= 10.0 || var5);
   }

   static boolean a(double var0, boolean var2, boolean var3, boolean var4) {
      return var0 >= 0.23 && !var2 && !var3 && !var4;
   }

   static boolean a(long var0, boolean var2, double var3, double var5, double var7) {
      if (var0 < 0L) {
         return false;
      } else {
         double var9 = var3 * var3 + var7 * var7;
         boolean var11 = var0 <= 260L && var2 && var9 < 0.0025 && Math.abs(var5) <= 0.05;
         boolean var12 = var0 >= 520L && var2 && var5 <= 0.05;
         return var11 || var12 || var0 >= 1600L;
      }
   }
}
