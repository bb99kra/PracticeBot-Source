package com.sheldera.practicebot.x;

final class qp {
   private static final long cIs = 50L;

   private qp() {
   }

   static int bl(long var0) {
      if (var0 <= 0L) {
         return 0;
      } else {
         long var2 = (var0 + 50L - 1L) / 50L;
         return (int)Math.min(2147483647L, var2);
      }
   }

   static long c(long var0, long var2, long var4) {
      long var6 = Math.max(0L, var4);

      long var8;
      try {
         var8 = Math.addExact(var2, var6);
      } catch (ArithmeticException var11) {
         var8 = Long.MAX_VALUE;
      }

      return Math.max(var0, var8);
   }

   static boolean e(long var0, long var2, int var4) {
      return var0 < var2 || var4 > 0;
   }
}
