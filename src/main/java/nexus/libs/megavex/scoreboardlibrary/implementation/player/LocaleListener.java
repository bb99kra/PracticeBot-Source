package nexus.libs.megavex.scoreboardlibrary.implementation.player;

import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerTask$ReloadPlayer;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.AbstractSidebar;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.PlayerDependantLocaleSidebar;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.SidebarTask$ReloadPlayer;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask$ReloadPlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerLocaleChangeEvent;
import org.jetbrains.annotations.NotNull;

public final class LocaleListener implements Listener {
   private final ScoreboardLibraryImpl scoreboardLibrary;

   public LocaleListener(@NotNull ScoreboardLibraryImpl var1) {
      this.scoreboardLibrary = var1;
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.MONITOR
   )
   public void onPlayerLocaleChanged(PlayerLocaleChangeEvent var1) {
      Player var2 = var1.getPlayer();
      this.scoreboardLibrary.taskScheduler().runNextTick(() -> {
         ScoreboardLibraryPlayer var2x = this.scoreboardLibrary.getPlayer(var2);
         if (var2x != null) {
            TeamManagerImpl var3 = var2x.teamManagerQueue().current();
            if (var3 != null) {
               var3.taskQueue().add(new TeamManagerTask$ReloadPlayer(var2));
            }

            ObjectiveManagerImpl var4 = var2x.objectiveManagerQueue().current();
            if (var4 != null) {
               var4.taskQueue().add(new ObjectiveManagerTask$ReloadPlayer(var2));
            }

            AbstractSidebar var5 = var2x.sidebarQueue().current();
            if (var5 instanceof PlayerDependantLocaleSidebar) {
               var5.taskQueue().add(new SidebarTask$ReloadPlayer(var2));
            }
         }
      });
   }
}
