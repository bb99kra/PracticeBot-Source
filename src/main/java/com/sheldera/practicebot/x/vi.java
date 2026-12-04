package com.sheldera.practicebot.x;

final class vi {
   private vi() {
   }

   static boolean a(double var0, double var2, boolean var4, boolean var5, boolean var6, boolean var7) {
      return var0 <= -3.25 && var2 <= 10.0 && var4 && var5 && var6 && var7;
   }

   static boolean a(float var0, double var1, int var3, int var4) {
      byte var5 = switch (Math.max(0, Math.min(3, var4))) {
         case 0 -> 7;
         case 1 -> 9;
         case 2 -> 11;
         default -> 13;
      };
      return var0 >= 1.15F && var1 <= -0.2 && var3 > 0 && var3 <= var5;
   }

   static boolean b(int var0, double var1) {
      return var0 > 0 && var0 <= 5 && var1 >= 0.0 && var1 <= 4.45;
   }
}
