package com.sheldera.practicebot.x;

import java.util.Locale;

public final class vm {
   public static final String dBX = "diamond";
   public static final String dBY = "protection:3";

   private vm() {
   }

   public static String fr(String var0) {
      int var1 = (fs(var0) + 1) % 5;
      return dD(var1);
   }

   public static int fs(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim().toLowerCase(Locale.ROOT);
         if ("protection".equals(var1) || "prot".equals(var1)) {
            return 4;
         } else if (!var1.startsWith("protection:") && !var1.startsWith("prot:")) {
            return 0;
         } else {
            int var2 = var1.indexOf(58);

            try {
               return Math.max(0, Math.min(4, Integer.parseInt(var1.substring(var2 + 1).trim())));
            } catch (NumberFormatException var4) {
               return 0;
            }
         }
      } else {
         return 0;
      }
   }

   public static String ft(String var0) {
      return dD(fs(var0));
   }

   public static String dD(int var0) {
      int var1 = Math.max(0, Math.min(4, var0));
      return var1 == 0 ? "none" : "protection:" + var1;
   }

   public static String fu(String var0) {
      return "iron".equalsIgnoreCase(var0) ? "diamond" : "iron";
   }

   public static String fv(String var0) {
      return "iron".equalsIgnoreCase(var0) ? "iron" : "diamond";
   }
}
