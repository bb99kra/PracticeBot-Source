package com.sheldera.practicebot.x;

final class qn {
   static final long cIa = 1000L;
   private static final long cIb = 350L;
   private static final double cIc = 2.95;
   private static final double cId = 0.55;
   private static final double cIe = 0.2;
   private static final double cIf = 0.2;
   private static final double cIg = 0.1;
   private static final double cIh = -0.08;
   private static final double cIi = -0.04;
   private static final double cIj = -0.03;

   private qn() {
   }

   static boolean a(
      boolean var0,
      boolean var1,
      long var2,
      int var4,
      boolean var5,
      boolean var6,
      int var7,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18
   ) {
      return var0
         && !var1
         && var2 >= 0L
         && var2 <= 1000L
         && var4 == 2
         && var5
         && var6
         && var7 >= 2
         && var8 >= 0.55
         && var10 >= 0.2
         && var12 >= 0.2
         && var14 >= 0.1
         && var16 <= -0.08
         && var18 <= -0.04;
   }

   static boolean i(double var0, double var2, double var4) {
      double var6 = Math.max(2.3, Math.min(var4 - 0.2, 2.95));
      return var0 <= var6 && var2 <= 1.45;
   }

   static boolean b(boolean var0, boolean var1, boolean var2, boolean var3, double var4) {
      return var0 && !var1 && !var2 && !var3 && var4 <= -0.03;
   }

   static boolean v(long var0, long var2) {
      long var4 = Math.max(0L, var0 - 350L);
      return var2 >= var4;
   }
}
