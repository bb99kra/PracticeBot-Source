package nexus.libs.megavex.scoreboardlibrary.api.team.enums;

import org.jetbrains.annotations.ApiStatus.Internal;

public enum NameTagVisibility {
   ALWAYS("always"),
   NEVER("never"),
   HIDE_FOR_OTHER_TEAMS("hideForOtherTeams"),
   HIDE_FOR_OWN_TEAM("hideForOwnTeam");

   private final String key;

   private NameTagVisibility(String var3) {
      this.key = var3;
   }

   @Internal
   public String key() {
      return this.key;
   }
}
