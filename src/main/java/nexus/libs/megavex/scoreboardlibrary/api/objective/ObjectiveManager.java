/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.api.objective;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreboardObjective;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface ObjectiveManager {
    @NotNull
    public ScoreboardObjective create(@NotNull String var1);

    public void remove(@NotNull ScoreboardObjective var1);

    public void display(@NotNull ObjectiveDisplaySlot var1, @NotNull ScoreboardObjective var2);

    @NotNull
    public Collection<Player> players();

    public boolean addPlayer(@NotNull Player var1);

    default public void addPlayers(@NotNull Collection<Player> collection) {
        for (Player player : collection) {
            this.addPlayer(player);
        }
    }

    public boolean removePlayer(@NotNull Player var1);

    default public void removePlayers(@NotNull Collection<Player> collection) {
        for (Player player : collection) {
            this.removePlayer(player);
        }
    }

    public CompletableFuture<Void> removePlayerFuture(@NotNull Player var1);

    public void close();

    public boolean closed();
}

