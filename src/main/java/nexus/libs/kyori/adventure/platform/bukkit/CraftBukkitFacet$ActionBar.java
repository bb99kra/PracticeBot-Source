/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PacketFacet;
import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$ActionBar
extends CraftBukkitFacet$PacketFacet<Player>
implements Facet$ActionBar<Player, Object> {
    CraftBukkitFacet$ActionBar() {
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && CraftBukkitFacet.access$600() != null;
    }

    @Override
    @Nullable
    public Object createMessage(@NotNull Player player, @NotNull Component component) {
        try {
            return CraftBukkitFacet.access$700().invoke(CraftBukkitFacet.access$600(), super.createMessage(player, component));
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to invoke PacketPlayOutTitle constructor: %s", component);
            return null;
        }
    }
}

