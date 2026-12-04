/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerLocaleChangeEvent
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.player;

import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerTask$ReloadPlayer;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.ScoreboardLibraryPlayer;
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

public final class LocaleListener
implements Listener {
    private final ScoreboardLibraryImpl scoreboardLibrary;

    public LocaleListener(@NotNull ScoreboardLibraryImpl scoreboardLibraryImpl) {
        this.scoreboardLibrary = scoreboardLibraryImpl;
    }

    @EventHandler(ignoreCancelled=true, priority=EventPriority.MONITOR)
    public void onPlayerLocaleChanged(PlayerLocaleChangeEvent playerLocaleChangeEvent) {
        Player player = playerLocaleChangeEvent.getPlayer();
        this.scoreboardLibrary.taskScheduler().runNextTick(() -> {
            ScoreboardLibraryPlayer scoreboardLibraryPlayer = this.scoreboardLibrary.getPlayer(player);
            if (scoreboardLibraryPlayer != null) {
                AbstractSidebar abstractSidebar;
                ObjectiveManagerImpl objectiveManagerImpl;
                TeamManagerImpl teamManagerImpl = scoreboardLibraryPlayer.teamManagerQueue().current();
                if (teamManagerImpl != null) {
                    teamManagerImpl.taskQueue().add(new TeamManagerTask$ReloadPlayer(player));
                }
                if ((objectiveManagerImpl = scoreboardLibraryPlayer.objectiveManagerQueue().current()) != null) {
                    objectiveManagerImpl.taskQueue().add(new ObjectiveManagerTask$ReloadPlayer(player));
                }
                if ((abstractSidebar = scoreboardLibraryPlayer.sidebarQueue().current()) instanceof PlayerDependantLocaleSidebar) {
                    abstractSidebar.taskQueue().add(new SidebarTask$ReloadPlayer(player));
                }
            }
        });
    }
}

