package com.sheldera.practicebot.x;

final class vl {
   private static final long dBU = 125L;
   private static final long dBV = 425L;
   static final long dBW = 10000L;

   private vl() {
   }

   static boolean a(boolean var0, double var1, long var3) {
      return var0 && var1 < 3.45 && var3 > 240L;
   }

   static boolean i(boolean var0, boolean var1) {
      return var0 && !var1;
   }

   static boolean bf(double var0) {
      return Double.isFinite(var0) && var0 >= 2.55 && var0 <= 3.35;
   }

   static boolean bg(double var0) {
      return Double.isFinite(var0) && var0 < 2.45;
   }

   static boolean j(boolean var0, boolean var1) {
      return !var0 || var1;
   }

   static boolean a(boolean var0, boolean var1, double var2, boolean var4) {
      return var0 && var1 && var2 >= 4.15 && !var4;
   }

   static boolean a(double var0, double var2, double var4, long var6) {
      double var8 = Math.max(0.045, Math.max(0.0, var4) - 0.043);
      double var10 = Math.max(0.0, var0 - (var2 + 0.35));
      double var12 = var10 / var8 * 50.0;
      return var12 >= var6 + 240L;
   }

   static boolean b(long var0, double var2, double var4) {
      return var0 >= 4200L ? true : var4 <= 0.5 && (var2 <= 6.0 && var0 >= 1600L || var2 <= 8.0 && var0 >= 2200L);
   }

   static boolean e0(long var0) {
      return var0 >= 0L && var0 < 75L;
   }

   static boolean a(boolean var0, boolean var1, boolean var2, long var3, long var5) {
      return var0 && var1 && !var2 && var3 >= 75L && !e0(var5);
   }

   static double aD(boolean var0) {
      double var1 = 0.04317;
      return var0 ? var1 * 0.3 : var1;
   }

   static boolean a(boolean var0, boolean var1, boolean var2, double var3, boolean var5, double var6, long var8) {
      if (var0 && var1 && var2 && Double.isFinite(var3) && !(var3 < 0.0) && !(var3 > 4.45) && Double.isFinite(var6) && !(var6 < 0.0)) {
         boolean var10 = var8 >= 0L && var8 <= 950L;
         boolean var11 = var5 && var6 < 19.0;
         boolean var12 = var6 <= 14.0 && var10;
         return var11 || var12;
      } else {
         return false;
      }
   }

   static boolean a(boolean var0, int var1, int var2) {
      return var0 || var2 > 0 && var1 <= 0;
   }

   static boolean f(long var0, long var2, int var4) {
      return var4 > 0 || var2 > 0L && var0 <= var2;
   }

   static long e1(long var0) {
      return var0 > 9223372036854775757L ? Long.MAX_VALUE : var0 + 50L;
   }

   static long c(int var0, double var1) {
      if (Double.isFinite(var1) && !(var1 < 0.0) && !(var1 > 1.0)) {
         long var3;
         long var5;
         switch (dC(var0)) {
            case 0:
               var3 = 380L;
               var5 = 760L;
               break;
            case 1:
               var3 = 300L;
               var5 = 640L;
               break;
            case 2:
               var3 = 220L;
               var5 = 520L;
               break;
            default:
               var3 = 150L;
               var5 = 410L;
         }

         return var3 + Math.round((var5 - var3) * var1);
      } else {
         throw new IllegalArgumentException("sampledUnitInterval must be in [0, 1]");
      }
   }

   static double dw(int var0) {
      return switch (dC(var0)) {
         case 0 -> 0.7;
         case 1 -> 0.82;
         case 2 -> 0.92;
         default -> 1.0;
      };
   }

   static double dx(int var0) {
      return switch (dC(var0)) {
         case 0 -> 0.42;
         case 1 -> 0.18;
         case 2 -> 0.0;
         default -> -0.14;
      };
   }

   static double dy(int var0) {
      return switch (dC(var0)) {
         case 0 -> -0.16;
         case 1 -> -0.07;
         case 2 -> 0.04;
         default -> 0.14;
      };
   }

   static double dz(int var0) {
      return switch (dC(var0)) {
         case 0 -> 1.1;
         case 1 -> 1.04;
         case 2 -> 0.96;
         default -> 0.88;
      };
   }

   static double dA(int var0) {
      return switch (dC(var0)) {
         case 0 -> 0.58;
         case 1 -> 0.78;
         case 2 -> 1.0;
         default -> 1.15;
      };
   }

   static boolean a(boolean var0, boolean var1, boolean var2, boolean var3, long var4) {
      if (var4 >= 0L && var4 <= 400L) {
         boolean var6 = var0 && !var1 && !var3;
         boolean var7 = var2 && !var3;
         return var6 || var7;
      } else {
         return false;
      }
   }

   static boolean k(boolean var0, boolean var1) {
      return var0 || var1;
   }

   static long h(double var0, double var2) {
      if (Double.isFinite(var2) && !(var2 < 0.0) && !(var2 > 1.0)) {
         long var4;
         long var6;
         if (var0 <= 6.0) {
            var4 = 500L;
            var6 = 1000L;
         } else if (var0 <= 12.0) {
            var4 = 1000L;
            var6 = 1500L;
         } else {
            var4 = 1000L;
            var6 = 2000L;
         }

         return var4 + Math.round((var6 - var4) * var2);
      } else {
         throw new IllegalArgumentException("sampledUnitInterval must be in [0, 1]");
      }
   }

   static boolean l(boolean var0, boolean var1) {
      return var1 && !var0;
   }

   static boolean a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, double var5, long var7, long var9, int var11, int var12) {
      return var0 && var1 && var2 && !var3 && !var4 && var5 > 8.0 && var7 >= var9 && var11 > 0 && var11 != var12;
   }

   static int dB(int var0) {
      return switch (Math.max(0, Math.min(3, var0))) {
         case 0 -> 3;
         case 1 -> 5;
         case 2 -> 7;
         default -> 9;
      };
   }

   static long f0(long var0) {
      return var0 > 9223372036854765807L ? Long.MAX_VALUE : var0 + 10000L;
   }

   static boolean a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      return var0 && !var1 && !var2 && !var3 && !var4 && !var5 && !var6;
   }

   static boolean d(int var0, long var1, long var3) {
      return var0 <= 0 && var3 > var1;
   }

   static boolean an(int var0, int var1) {
      if (var1 >= 0 && var1 < 100) {
         int var2 = Math.max(0, Math.min(100, var0));
         return var2 >= 100 || var2 > 0 && var1 < var2;
      } else {
         throw new IllegalArgumentException("sampledBucket must be in [0, 99]");
      }
   }

   static boolean a(boolean var0, double var1, boolean var3, boolean var4, boolean var5) {
      return var0 && Double.isFinite(var1) && var1 >= 0.0 && var1 <= 22.0 && var3 && (var4 || var5);
   }

   static long ao(int var0, int var1) {
      int var2 = Math.max(1, var1 / 2);
      return var0 <= var2 ? 0L : (var0 - var2 + 1) * 50L;
   }

   static long i(double var0, double var2) {
      if (Double.isFinite(var0) && !(var0 <= 0.0) && Double.isFinite(var2)) {
         double var4 = Math.max(0.0, Math.min(1.0, var2));
         return Math.max(50L, Math.min(2000L, Math.round(var0 * 50.0 * var4)));
      } else {
         return 550L;
      }
   }

   static long ah(long var0, long var2) {
      long var4 = Math.max(125L, Math.min(425L, var2));
      return var0 > Long.MAX_VALUE - var4 ? Long.MAX_VALUE : var0 + var4;
   }

   static boolean a(boolean var0, long var1, long var3) {
      return var0 || var1 >= var3;
   }

   static boolean a(boolean var0, long var1, long var3, long var5, long var7) {
      if (var0 && var7 > 0L && var5 >= var3 && var1 >= var3) {
         long var9 = var3 > Long.MAX_VALUE - var7 ? Long.MAX_VALUE : var3 + var7;
         return var1 <= Math.min(var5, var9);
      } else {
         return false;
      }
   }

   static double a(double var0, long var2, double var4, int var6) {
      if (!(var4 <= 0.0) && var6 > 0) {
         double var7 = Math.max(-1.0, Math.min(1.0, var0));
         double var9 = Math.pow(0.5, Math.max(0L, var2) / var4);
         double var11 = Math.min(1.0, 0.45 + var6 / 20.0);
         return var7 * var9 * var11;
      } else {
         return 0.0;
      }
   }

   private static int dC(int var0) {
      return Math.max(0, Math.min(3, var0));
   }
}
