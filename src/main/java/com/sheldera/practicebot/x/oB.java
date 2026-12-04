package com.sheldera.practicebot.x;

final class oB {
   static final long cxB = 900L;
   static final long cxC = 450L;

   private oB() {
   }

   static boolean a(boolean var0, boolean var1, long var2, long var4, long var6) {
      if (!var0) {
         return true;
      } else {
         return var1 ? var2 > 0L && var6 - var2 <= 450L : var4 > 0L && var6 - var4 <= 900L;
      }
   }

   static boolean a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, double var6, long var8, long var10) {
      return var0 && var1 && !var2 && var10 >= var8 && var6 <= 6.25 && (var3 && (!var4 || var6 <= 3.35) || var5 && !var4);
   }

   static boolean a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, double var5) {
      return var0 && var1 && !var2 && var5 <= 4.25 && (!var3 || !var4);
   }

   static boolean a(int var0, double var1, double var3, double var5) {
      int var7 = Math.max(0, Math.min(3, var0));
      double var8 = 7.0 + var7 * 0.75;
      return var1 <= var8 || var3 <= var8 + 1.5 || var3 - Math.max(0.0, var5) <= 4.5;
   }

   static boolean a(boolean var0, boolean var1, boolean var2, boolean var3, double var4) {
      return var0 && var1 && var2 && var3 && var4 <= 5.75;
   }

   static boolean a(boolean var0, double var1, boolean var3, boolean var4) {
      if (var0) {
         return false;
      } else {
         double var5 = !var3 && !var4 ? 4.25 : 5.0;
         return var1 <= var5;
      }
   }

   static int p(long var0, long var2) {
      if (var0 <= 0L) {
         return 72;
      } else {
         long var4 = Math.max(0L, var2 - var0);
         return (int)Math.min(132L, var4 / 125L);
      }
   }
}
