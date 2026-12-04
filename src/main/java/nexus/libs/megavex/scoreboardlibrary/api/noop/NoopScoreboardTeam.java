package nexus.libs.megavex.scoreboardlibrary.api.noop;

import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamDisplay;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamManager;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class NoopScoreboardTeam implements ScoreboardTeam {
   private final NoopTeamManager teamManager;
   private final String name;
   private final Map<Player, TeamDisplay> displayMap = new HashMap<>();
   private final NoopTeamDisplay defaultDisplay = new NoopTeamDisplay(this);

   NoopScoreboardTeam(@NotNull NoopTeamManager var1, String var2) {
      this.teamManager = var1;
      this.name = var2;
   }

   @NotNull
   @Override
   public TeamManager teamManager() {
      return this.teamManager;
   }

   @NotNull
   @Override
   public String name() {
      return this.name;
   }

   @NotNull
   public NoopTeamDisplay defaultDisplay() {
      return this.defaultDisplay;
   }

   @NotNull
   @Override
   public TeamDisplay display(@NotNull Player var1) {
      Preconditions.checkNotNull(var1);
      if (!this.teamManager.players().contains(var1)) {
         throw new IllegalArgumentException("player not in TeamManager");
      } else {
         return Objects.requireNonNull(this.displayMap.get(var1));
      }
   }

   @Override
   public void display(@NotNull Player var1, @NotNull TeamDisplay var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      if (!this.teamManager.players().contains(var1)) {
         throw new IllegalArgumentException("player not in TeamManager");
      } else if (var2.team() == this && var2 instanceof NoopTeamDisplay) {
         this.displayMap.put(var1, var2);
      } else {
         throw new IllegalArgumentException("invalid TeamDisplay");
      }
   }

   @NotNull
   @Override
   public TeamDisplay createDisplay() {
      return new NoopTeamDisplay(this);
   }

   @NotNull
   Map<Player, TeamDisplay> displayMap() {
      return this.displayMap;
   }
}
