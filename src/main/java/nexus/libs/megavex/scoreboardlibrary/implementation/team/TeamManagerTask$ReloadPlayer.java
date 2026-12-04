/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class TeamManagerTask$ReloadPlayer
extends TeamManagerTask {
    private final Player player;

    public TeamManagerTask$ReloadPlayer(@NotNull Player player) {
        super(null);
        this.player = player;
    }

    @NotNull
    public Player player() {
        return this.player;
    }
}

