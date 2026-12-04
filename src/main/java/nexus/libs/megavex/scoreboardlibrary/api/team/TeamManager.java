/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.api.team;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import java.util.function.Function;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamDisplay;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface TeamManager {
    @NotNull
    public Collection<ScoreboardTeam> teams();

    @Nullable
    public ScoreboardTeam team(@NotNull String var1);

    public boolean teamExists(@NotNull String var1);

    @NotNull
    default public ScoreboardTeam createIfAbsent(@NotNull String string) {
        return this.createIfAbsent(string, null);
    }

    @NotNull
    public ScoreboardTeam createIfAbsent(@NotNull String var1, @Nullable BiFunction<Player, ScoreboardTeam, TeamDisplay> var2);

    public boolean removeTeam(@NotNull String var1);

    public void removeTeam(@NotNull ScoreboardTeam var1);

    @NotNull
    public Collection<Player> players();

    default public boolean addPlayer(@NotNull Player player) {
        return this.addPlayer(player, null);
    }

    public boolean addPlayer(@NotNull Player var1, @Nullable Function<ScoreboardTeam, TeamDisplay> var2);

    default public void addPlayers(@NotNull Collection<Player> collection) {
        this.addPlayers(collection, null);
    }

    default public void addPlayers(@NotNull Collection<Player> collection, @Nullable Function<ScoreboardTeam, TeamDisplay> function) {
        for (Player player : collection) {
            this.addPlayer(player, function);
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

