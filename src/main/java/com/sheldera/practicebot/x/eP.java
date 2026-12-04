package com.sheldera.practicebot.x;

final class eP {
   final String OY;
   final String OZ;

   private eP(String var1, String var2) {
      this.OY = var1;
      this.OZ = var2;
   }

   static eP ak(String var0) {
      int var1 = var0.indexOf(61);
      if (var1 < 0) {
         var1 = var0.indexOf(32);
      }

      return var1 > 0 && var1 + 1 < var0.length() ? new eP(var0.substring(0, var1).trim(), var0.substring(var1 + 1).trim()) : null;
   }
}
