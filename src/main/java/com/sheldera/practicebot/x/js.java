package com.sheldera.practicebot.x;

import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import org.bukkit.scoreboard.Team.OptionStatus;

public enum js implements ju<NameTagVisibility> {
   ALWAYS_SHOW(NameTagVisibility.ALWAYS, OptionStatus.ALWAYS),
   HIDE_FOR_OTHER_TEAMS(NameTagVisibility.HIDE_FOR_OTHER_TEAMS, OptionStatus.FOR_OTHER_TEAMS),
   HIDE_FOR_OWN_TEAM(NameTagVisibility.HIDE_FOR_OWN_TEAM, OptionStatus.FOR_OWN_TEAM),
   NEVER_SHOW(NameTagVisibility.NEVER, OptionStatus.NEVER);

   private final OptionStatus bukkitValue;
   private final NameTagVisibility packetBasedValue;

   private js(NameTagVisibility var3, OptionStatus var4) {
      this.packetBasedValue = var3;
      this.bukkitValue = var4;
   }

   @Override
   public OptionStatus getBukkitValue() {
      return this.bukkitValue;
   }

   public NameTagVisibility getFoliaValue() {
      return this.packetBasedValue;
   }

   public static js fromBukkit(OptionStatus var0) {
      return ju.a(values(), var0);
   }

   public static js fromPacket(NameTagVisibility var0) {
      return ju.a(values(), var0);
   }
}
