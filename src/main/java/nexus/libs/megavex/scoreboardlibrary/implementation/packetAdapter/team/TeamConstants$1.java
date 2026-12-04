package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team;

import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;

// $VF: synthetic class
class TeamConstants$1 {
   static {
      try {
         $SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$team$EntriesPacketType[EntriesPacketType.ADD.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         $SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$team$EntriesPacketType[EntriesPacketType.REMOVE.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      $SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$PropertiesPacketType = new int[PropertiesPacketType.values().length];

      try {
         $SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$PropertiesPacketType[PropertiesPacketType.CREATE.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$PropertiesPacketType[PropertiesPacketType.UPDATE.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
