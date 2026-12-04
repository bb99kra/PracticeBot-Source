package com.sheldera.practicebot.x;

import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import org.bukkit.scoreboard.Team.OptionStatus;

public enum jr implements ju<CollisionRule> {
   ALWAYS(CollisionRule.ALWAYS, OptionStatus.ALWAYS),
   NEVER(CollisionRule.NEVER, OptionStatus.NEVER),
   PUSH_OTHER_TEAMS(CollisionRule.PUSH_OTHER_TEAMS, OptionStatus.FOR_OTHER_TEAMS),
   PUSH_OWN_TEAM(CollisionRule.PUSH_OWN_TEAM, OptionStatus.FOR_OWN_TEAM);

   private final OptionStatus bukkitValue;
   private final CollisionRule packetBasedValue;

   private jr(CollisionRule var3, OptionStatus var4) {
      this.packetBasedValue = var3;
      this.bukkitValue = var4;
   }

   @Override
   public OptionStatus getBukkitValue() {
      return this.bukkitValue;
   }

   public CollisionRule getFoliaValue() {
      return this.packetBasedValue;
   }

   public static jr fromBukkit(OptionStatus var0) {
      return ju.a(values(), var0);
   }

   public static jr fromPacket(CollisionRule var0) {
      return ju.a(values(), var0);
   }
}
