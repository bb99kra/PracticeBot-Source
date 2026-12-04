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
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$BossBar;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar$Builder;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CraftBukkitFacet$BossBar$Builder
extends CraftBukkitFacet<Player>
implements Facet$BossBar$Builder<Player, CraftBukkitFacet$BossBar> {
    protected CraftBukkitFacet$BossBar$Builder() {
        super(Player.class);
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && CraftBukkitFacet$BossBar.access$1800() != null && CraftBukkitFacet$BossBar.access$1900() != null && CraftBukkitFacet$BossBar.access$2000() != null && CraftBukkitFacet$BossBar.access$2100() != null;
    }

    @Override
    public CraftBukkitFacet$BossBar createBossBar(@NotNull Collection<Player> collection) {
        return new CraftBukkitFacet$BossBar(collection, null);
    }
}

