package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import org.jetbrains.annotations.NotNull;

public final class TeamManagerTask$UpdateTeamDisplay extends TeamManagerTask {
   private final TeamDisplayImpl teamDisplay;

   public TeamManagerTask$UpdateTeamDisplay(@NotNull TeamDisplayImpl var1) {
      this.teamDisplay = var1;
   }

   @NotNull
   public TeamDisplayImpl teamDisplay() {
      return this.teamDisplay;
   }
}
