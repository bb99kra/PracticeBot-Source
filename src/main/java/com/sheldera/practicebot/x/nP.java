package com.sheldera.practicebot.x;

import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.Locale;

final class nP {
   private nP() {
   }

   static String normalize(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = Normalizer.normalize(var0, Form.NFKC);
         StringBuilder var2 = new StringBuilder(var1.length());
         var1.codePoints().forEach(var1x -> {
            if (!Character.isWhitespace(var1x) && Character.getType(var1x) != 16) {
               var2.appendCodePoint(ci(var1x) ? 45 : var1x);
            }
         });
         return var2.toString().toUpperCase(Locale.ROOT);
      } else {
         return "";
      }
   }

   private static boolean ci(int var0) {
      return var0 == 8208 || var0 == 8209 || var0 == 8210 || var0 == 8211 || var0 == 8212 || var0 == 8213 || var0 == 8722 || var0 == 65123 || var0 == 65293;
   }
}
