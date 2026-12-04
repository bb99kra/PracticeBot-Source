package com.sheldera.practicebot.x;

import java.util.List;
import java.util.Locale;

public final class ob {
   private static final List<String> csX = List.of("protection", "none");
   private static final List<String> csY = List.of("protection", "blast_protection", "none");
   private static final List<String> csZ = List.of("protection", "blast_protection");

   private ob() {
   }

   public static String d(nN var0, String var1) {
      List var2 = i(var0);
      String var3 = e(var0, var1);
      int var4 = var2.indexOf(var3);
      return (String)var2.get((var4 + 1) % var2.size());
   }

   public static String e(nN var0, String var1) {
      List var2 = i(var0);
      String var3 = var1 == null ? "protection" : var1.trim().toLowerCase(Locale.ROOT);
      return var2.contains(var3) ? var3 : "protection";
   }

   private static List<String> i(nN var0) {
      if (var0 == nN.MACE) {
         return csX;
      } else {
         return var0 == nN.CART ? csY : csZ;
      }
   }
}
