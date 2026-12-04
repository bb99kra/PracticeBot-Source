/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import java.util.concurrent.CompletableFuture;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TeamManagerTask$RemovePlayer
extends TeamManagerTask {
    private final Player player;
    private final CompletableFuture<Void> future;

    public TeamManagerTask$RemovePlayer(@NotNull Player player, @Nullable CompletableFuture<Void> completableFuture) {
        super(null);
        this.player = player;
        this.future = completableFuture;
    }

    @NotNull
    public Player player() {
        return this.player;
    }

    @Nullable
    public CompletableFuture<Void> future() {
        return this.future;
    }
}

