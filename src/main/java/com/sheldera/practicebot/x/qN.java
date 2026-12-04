package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.List;

final class qN {
   static final int cLb = 500;
   static final double cLc = 3.0;

   private qN() {
   }

   static Integer dI(String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            return Integer.valueOf(var0);
         } catch (NumberFormatException var2) {
            return null;
         }
      } else {
         return null;
      }
   }

   static boolean cF(int var0) {
      return var0 >= 1 && var0 <= 500;
   }

   static List<qO> cG(int var0) {
      if (!cF(var0)) {
         throw new IllegalArgumentException("amount must be between 1 and 500");
      } else if (var0 == 1) {
         return List.of(new qO(0.0, 0.0));
      } else {
         int var1 = (int)Math.ceil(Math.sqrt(var0));
         int var2 = (int)Math.ceil((double)var0 / var1);
         double var3 = (var1 - 1) * 0.5;
         double var5 = (var2 - 1) * 0.5;
         ArrayList var7 = new ArrayList(var0);

         for (int var8 = 0; var8 < var0; var8++) {
            int var9 = var8 / var1;
            int var10 = var8 % var1;
            var7.add(new qO((var10 - var3) * 3.0, (var9 - var5) * 3.0));
         }

         return List.copyOf(var7);
      }
   }
}
