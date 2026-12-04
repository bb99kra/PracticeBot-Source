package com.sheldera.practicebot.x;

import java.util.Locale;

enum eO {
   MESSAGE,
   PLAYER_COMMAND,
   CONSOLE_COMMAND,
   TELEPORT,
   SEND_TO_SERVER,
   PLAY_SOUND,
   WAIT,
   SET_STATE,
   ADD_STATE,
   CLEAR_STATE,
   OPEN_SHOP,
   CONDITION_PERMISSION,
   CONDITION_ITEM,
   CONDITION_STATE_EQUALS,
   CONDITION_STATE_AT_LEAST,
   CONDITION_CHANCE,
   LOOP,
   END;

   static eO fromLegacy(String var0) {
      String var1 = var0.toUpperCase(Locale.ROOT);
      if (var1.equals($e$0)) {
         return CONDITION_PERMISSION;
      } else if (var1.equals($e$1)) {
         return CONDITION_ITEM;
      } else if (var1.equals($e$2)) {
         return SEND_TO_SERVER;
      } else if (!var1.equals($e$3) && !var1.equals($e$4)) {
         try {
            return valueOf(var1);
         } catch (IllegalArgumentException var3) {
            return END;
         }
      } else {
         return END;
      }
   }

   boolean isCondition() {
      return this.name().startsWith($e$5);
   }
}
