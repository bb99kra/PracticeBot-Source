/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.api.noop;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import nexus.libs.megavex.scoreboardlibrary.api.noop.NoopScoreboardObjective;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveManager;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreboardObjective;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class NoopObjectiveManager
implements ObjectiveManager {
    private final Map<String, ScoreboardObjective> objectives = new HashMap<String, ScoreboardObjective>();
    private final Set<Player> players = new HashSet<Player>();
    private boolean isClosed = true;

    NoopObjectiveManager() {
    }

    @Override
    @NotNull
    public ScoreboardObjective create(@NotNull String string2) {
        return this.objectives.computeIfAbsent(string2, string -> new NoopScoreboardObjective());
    }

    @Override
    public void remove(@NotNull ScoreboardObjective scoreboardObjective) {
        this.objectives.values().remove(scoreboardObjective);
    }

    @Override
    public void display(@NotNull ObjectiveDisplaySlot objectiveDisplaySlot, @NotNull ScoreboardObjective scoreboardObjective) {
    }

    @Override
    @NotNull
    public Collection<Player> players() {
        return Collections.unmodifiableSet(this.players);
    }

    @Override
    public boolean addPlayer(@NotNull Player player) {
        return this.players.add(player);
    }

    @Override
    public boolean removePlayer(@NotNull Player player) {
        return this.players.remove(player);
    }

    @Override
    public CompletableFuture<Void> removePlayerFuture(@NotNull Player player) {
        this.players.remove(player);
        return CompletableFuture.completedFuture(null);
    }

    @Override
    public void close() {
        this.isClosed = true;
    }

    @Override
    public boolean closed() {
        return this.isClosed;
    }
}

