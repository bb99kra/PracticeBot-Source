/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.objective;

import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerTask;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class ObjectiveManagerTask$ReloadPlayer
extends ObjectiveManagerTask {
    private final Player player;

    public ObjectiveManagerTask$ReloadPlayer(@NotNull Player player) {
        super(null);
        this.player = player;
    }

    @NotNull
    public Player player() {
        return this.player;
    }
}

