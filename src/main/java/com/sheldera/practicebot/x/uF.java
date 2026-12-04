package com.sheldera.practicebot.x;

import java.util.Locale;

enum uF {
   VICTIM,
   WORLD,
   GLOBAL;

   static uF parse(String var0) {
      try {
         return valueOf(var0 == null ? "WORLD" : var0.trim().toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var2) {
         return WORLD;
      }
   }
}
