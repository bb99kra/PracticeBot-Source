/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.player;

import java.util.UUID;
import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.DisplayableQueue;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.AbstractSidebar;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerImpl;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class ScoreboardLibraryPlayer {
    private final DisplayableQueue<TeamManagerImpl> teamManagerQueue;
    private final DisplayableQueue<ObjectiveManagerImpl> objectiveManagerQueue;
    private final DisplayableQueue<AbstractSidebar> sidebarQueue;

    public ScoreboardLibraryPlayer(@NotNull Player player) {
        UUID uUID = player.getUniqueId();
        this.teamManagerQueue = new DisplayableQueue(uUID);
        this.objectiveManagerQueue = new DisplayableQueue(uUID);
        this.sidebarQueue = new DisplayableQueue(uUID);
    }

    @NotNull
    public DisplayableQueue<TeamManagerImpl> teamManagerQueue() {
        return this.teamManagerQueue;
    }

    @NotNull
    public DisplayableQueue<ObjectiveManagerImpl> objectiveManagerQueue() {
        return this.objectiveManagerQueue;
    }

    @NotNull
    public DisplayableQueue<AbstractSidebar> sidebarQueue() {
        return this.sidebarQueue;
    }
}

