package com.sheldera.practicebot.x;

import java.util.Locale;

enum fs {
   LEGACY_NPC,
   LEGACY_YAML,
   LEGACY_FLATFILE;

   static fs parse(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String var1 = var0.toLowerCase(Locale.ROOT).replace($e$0, "").replace($e$1, "");
         if (var1.equals($e$2)) {
            return LEGACY_NPC;
         } else if (var1.equals($e$3)) {
            return LEGACY_YAML;
         } else {
            return var1.equals($e$4) ? LEGACY_FLATFILE : null;
         }
      }
   }
}
