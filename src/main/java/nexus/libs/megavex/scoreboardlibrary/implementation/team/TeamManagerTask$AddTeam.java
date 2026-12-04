package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import org.jetbrains.annotations.NotNull;

public final class TeamManagerTask$AddTeam extends TeamManagerTask {
   private final ScoreboardTeamImpl team;

   public TeamManagerTask$AddTeam(@NotNull ScoreboardTeamImpl var1) {
      this.team = var1;
   }

   @NotNull
   public ScoreboardTeamImpl team() {
      return this.team;
   }
}
