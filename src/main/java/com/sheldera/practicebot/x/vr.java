package com.sheldera.practicebot.x;

final class vr {
   private vr() {
   }

   static vs a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, long var5, long var7) {
      if (var1) {
         return vs.YIELD_SURVIVAL;
      } else if (!var0 || !var3) {
         return vs.ABORT;
      } else if (!var2) {
         return vs.WAIT_REACTION;
      } else if (var4) {
         return vs.EXECUTE;
      } else {
         return var7 > 0L && var5 > var7 ? vs.ABORT : vs.AIM;
      }
   }

   static long ai(long var0, long var2) {
      if (var0 < 0L || var2 < 1L) {
         throw new IllegalArgumentException("invalid placement aim window");
      } else {
         return var0 > Long.MAX_VALUE - var2 ? Long.MAX_VALUE : var0 + var2;
      }
   }

   static boolean a(boolean var0, boolean var1, int var2, int var3, int var4) {
      if (!var0) {
         return false;
      } else {
         return !var1 ? true : Math.abs(var2) > 1 || Math.abs(var3) > 1 || Math.abs(var4) > 1;
      }
   }
}
