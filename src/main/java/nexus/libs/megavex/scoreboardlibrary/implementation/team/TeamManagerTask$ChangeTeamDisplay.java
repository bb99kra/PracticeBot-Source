package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class TeamManagerTask$ChangeTeamDisplay extends TeamManagerTask {
   private final Player player;
   private final ScoreboardTeamImpl team;
   private final TeamDisplayImpl oldTeamDisplay;
   private final TeamDisplayImpl newTeamDisplay;

   public TeamManagerTask$ChangeTeamDisplay(
      @NotNull Player var1, @NotNull ScoreboardTeamImpl var2, @NotNull TeamDisplayImpl var3, @NotNull TeamDisplayImpl var4
   ) {
      this.player = var1;
      this.team = var2;
      this.oldTeamDisplay = var3;
      this.newTeamDisplay = var4;
   }

   @NotNull
   public Player player() {
      return this.player;
   }

   @NotNull
   public ScoreboardTeamImpl team() {
      return this.team;
   }

   @NotNull
   public TeamDisplayImpl oldTeamDisplay() {
      return this.oldTeamDisplay;
   }

   @NotNull
   public TeamDisplayImpl newTeamDisplay() {
      return this.newTeamDisplay;
   }
}
