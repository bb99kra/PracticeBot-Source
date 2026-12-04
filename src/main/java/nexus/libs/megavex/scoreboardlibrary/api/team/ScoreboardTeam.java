package nexus.libs.megavex.scoreboardlibrary.api.team;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface ScoreboardTeam {
   @NotNull
   TeamManager teamManager();

   @NotNull
   String name();

   @NotNull
   TeamDisplay defaultDisplay();

   @NotNull
   TeamDisplay display(@NotNull Player var1);

   void display(@NotNull Player var1, @NotNull TeamDisplay var2);

   @NotNull
   TeamDisplay createDisplay();
}
