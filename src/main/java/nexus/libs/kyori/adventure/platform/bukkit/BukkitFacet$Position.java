/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet;
import nexus.libs.kyori.adventure.platform.facet.Facet$Position;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;

class BukkitFacet$Position
extends BukkitFacet<Player>
implements Facet$Position<Player, Vector> {
    protected BukkitFacet$Position() {
        super(Player.class);
    }

    @Override
    @NotNull
    public Vector createPosition(@NotNull Player player) {
        return player.getLocation().toVector();
    }

    @Override
    @NotNull
    public Vector createPosition(double d2, double d3, double d4) {
        return new Vector(d2, d3, d4);
    }
}

