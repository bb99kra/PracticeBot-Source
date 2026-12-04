package nexus.libs.megavex.scoreboardlibrary.api.team.enums;

import org.jetbrains.annotations.ApiStatus.Internal;

public enum CollisionRule {
   ALWAYS("always"),
   NEVER("never"),
   PUSH_OTHER_TEAMS("pushOtherTeams"),
   PUSH_OWN_TEAM("pushOwnTeam");

   private final String key;

   private CollisionRule(String var3) {
      this.key = var3;
   }

   @Internal
   public String key() {
      return this.key;
   }
}
