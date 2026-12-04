/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Wither
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Collection;
import nexus.libs.kyori.adventure.bossbar.BossBar;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$1;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$FakeEntity;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBarEntity;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.jetbrains.annotations.NotNull;

final class CraftBukkitFacet$BossBarWither
extends CraftBukkitFacet$FakeEntity<Wither>
implements Facet$BossBarEntity<Player, Location> {
    private volatile boolean initialized = false;

    private CraftBukkitFacet$BossBarWither(@NotNull Collection<Player> collection) {
        super(Wither.class, collection.iterator().next().getWorld().getSpawnLocation());
        this.invisible(true);
        this.metadata(20, 890);
    }

    @Override
    public void bossBarInitialized(BossBar bossBar) {
        Facet$BossBarEntity.super.bossBarInitialized(bossBar);
        this.initialized = true;
    }

    @Override
    @NotNull
    public Location createPosition(@NotNull Player player) {
        Location location = super.createPosition(player);
        location.setPitch(location.getPitch() - 30.0f);
        location.setYaw(location.getYaw() + 0.0f);
        location.add(location.getDirection().multiply(40));
        return location;
    }

    @Override
    public boolean isEmpty() {
        return !this.initialized || this.viewers.isEmpty();
    }

    /* synthetic */ CraftBukkitFacet$BossBarWither(Collection collection, CraftBukkitFacet$1 craftBukkitFacet$1) {
        this(collection);
    }
}

