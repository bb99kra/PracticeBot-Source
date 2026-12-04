/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$Message;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Facet$TabList;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

final class BukkitFacet$TabList
extends BukkitFacet$Message<Player>
implements Facet$TabList<Player, String> {
    private static final boolean SUPPORTED = MinecraftReflection.hasMethod(Player.class, "setPlayerListHeader", String.class);

    BukkitFacet$TabList() {
        super(Player.class);
    }

    @Override
    public boolean isSupported() {
        return SUPPORTED && super.isSupported();
    }

    @Override
    public void send(Player player, @Nullable String string, @Nullable String string2) {
        if (string != null && string2 != null) {
            player.setPlayerListHeaderFooter(string, string2);
        } else if (string != null) {
            player.setPlayerListHeader(string);
        } else if (string2 != null) {
            player.setPlayerListFooter(string2);
        }
    }
}

