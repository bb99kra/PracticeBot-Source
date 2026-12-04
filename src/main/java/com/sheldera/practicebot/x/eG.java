package com.sheldera.practicebot.x;

import java.util.Locale;

enum eG {
   ANY_CLICK,
   LEFT_CLICK,
   RIGHT_CLICK;

   static eG parse(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String var1 = eD.normalize(var0);

         for (eG var5 : values()) {
            if (var5.name().toLowerCase(Locale.ROOT).equals(var1)) {
               return var5;
            }
         }

         return null;
      }
   }
}
