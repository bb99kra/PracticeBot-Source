package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern;

import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;

// $VF: synthetic class
class PacketAccessors$1 {
   static {
      try {
         $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$CollisionRule[CollisionRule.NEVER.ordinal()] = 1;
      } catch (NoSuchFieldError var8) {
      }

      try {
         $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$CollisionRule[CollisionRule.ALWAYS.ordinal()] = 2;
      } catch (NoSuchFieldError var7) {
      }

      try {
         $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$CollisionRule[CollisionRule.PUSH_OTHER_TEAMS.ordinal()] = 3;
      } catch (NoSuchFieldError var6) {
      }

      try {
         $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$CollisionRule[CollisionRule.PUSH_OWN_TEAM.ordinal()] = 4;
      } catch (NoSuchFieldError var5) {
      }

      $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$NameTagVisibility = new int[NameTagVisibility.values().length];

      try {
         $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$NameTagVisibility[NameTagVisibility.NEVER.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$NameTagVisibility[NameTagVisibility.ALWAYS.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$NameTagVisibility[NameTagVisibility.HIDE_FOR_OTHER_TEAMS.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$NameTagVisibility[NameTagVisibility.HIDE_FOR_OWN_TEAM.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
