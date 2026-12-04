package com.sheldera.practicebot.x;

final class vq {
   private vq() {
   }

   static boolean a(long var0, double var2, boolean var4) {
      return var4 && var0 >= 700L && Double.isFinite(var2) && var2 < 0.04;
   }

   static boolean a(int var0, double var1, double var3, boolean var5, boolean var6) {
      return var0 != 0 && Math.abs(var1) >= 0.85 && (var6 || Math.abs(var1) >= 1.65) && (var3 <= 10.0 || var5);
   }

   static boolean a(double var0, boolean var2, boolean var3, boolean var4) {
      return var0 >= 0.23 && !var2 && !var3 && !var4;
   }
}
