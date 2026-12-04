/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Collection;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$BossBarWither;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar$Builder;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CraftBukkitFacet$BossBarWither$Builder
extends CraftBukkitFacet<Player>
implements Facet$BossBar$Builder<Player, CraftBukkitFacet$BossBarWither> {
    protected CraftBukkitFacet$BossBarWither$Builder() {
        super(Player.class);
    }

    @Override
    @NotNull
    public CraftBukkitFacet$BossBarWither createBossBar(@NotNull Collection<Player> collection) {
        return new CraftBukkitFacet$BossBarWither(collection, null);
    }
}

