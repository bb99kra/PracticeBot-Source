package com.sheldera.practicebot.x;

import java.util.Locale;

enum ft {
   RENAME,
   SKIP;

   static ft parse(String var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            return valueOf(var0.toUpperCase(Locale.ROOT));
         } catch (IllegalArgumentException var2) {
            return null;
         }
      }
   }
}
