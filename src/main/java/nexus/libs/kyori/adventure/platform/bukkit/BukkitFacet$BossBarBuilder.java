/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Collection;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$BossBar;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar$Builder;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class BukkitFacet$BossBarBuilder
extends BukkitFacet<Player>
implements Facet$BossBar$Builder<Player, BukkitFacet$BossBar> {
    private static final boolean SUPPORTED = MinecraftReflection.hasClass("org.bukkit.boss.BossBar");

    protected BukkitFacet$BossBarBuilder() {
        super(Player.class);
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && SUPPORTED;
    }

    @Override
    public BukkitFacet$BossBar createBossBar(@NotNull Collection<Player> collection) {
        return new BukkitFacet$BossBar(collection);
    }
}

