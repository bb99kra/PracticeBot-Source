/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar;

import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.SidebarTask;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class SidebarTask$RemovePlayer
extends SidebarTask {
    private final Player player;

    public SidebarTask$RemovePlayer(@NotNull Player player) {
        super(null);
        this.player = player;
    }

    @NotNull
    public Player player() {
        return this.player;
    }
}

