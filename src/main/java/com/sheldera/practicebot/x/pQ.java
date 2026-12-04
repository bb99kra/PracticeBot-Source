package com.sheldera.practicebot.x;

final class pQ {
   private pQ() {
   }

   static boolean b(boolean var0, boolean var1) {
      return var0 && !var1;
   }

   static boolean c(boolean var0, boolean var1) {
      return var0 && var1;
   }

   static boolean b(boolean var0, boolean var1, boolean var2, boolean var3) {
      return var0 && var1 && !var2 && !var3;
   }

   static long bh(long var0) {
      return Math.max(1L, var0);
   }
}
