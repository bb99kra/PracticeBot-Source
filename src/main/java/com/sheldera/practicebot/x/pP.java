package com.sheldera.practicebot.x;

final class pP {
   private pP() {
   }

   static boolean u(long var0, long var2) {
      return var0 >= var2;
   }

   static boolean a(long var0, long var2, long var4, double var6, long var8) {
      return var2 > 0L && var0 >= var2 && var0 - var2 <= var8 && (var4 == 0L || var4 < var2) && var6 >= 4.25;
   }

   static float c(float var0, float var1, float var2) {
      if (Float.isFinite(var0) && Float.isFinite(var1) && Float.isFinite(var2) && !(var2 <= 0.0F)) {
         float var3 = var1 - var0;
         float var4 = Math.max(-var2, Math.min(var2, var3));
         return Math.max(-90.0F, Math.min(90.0F, var0 + var4));
      } else {
         throw new IllegalArgumentException("invalid utility pitch input");
      }
   }

   static boolean d(float var0, float var1, float var2) {
      return Float.isFinite(var0) && Float.isFinite(var1) && Float.isFinite(var2) && var2 >= 0.0F && Math.abs(var1 - var0) <= var2;
   }

   static int a(int var0, double var1) {
      if (var0 > 0 && Double.isFinite(var1)) {
         double var3 = Math.max(0.0, Math.min(1.0, var1));
         return var3 <= 0.0 ? 0 : Math.max(1, (int)Math.floor(var0 * var3));
      } else {
         return 0;
      }
   }

   static boolean b(long var0, long var2, long var4) {
      return var2 <= 0L || var0 < var2 || var0 - var2 > var4;
   }
}
