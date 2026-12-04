/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.bukkit.BukkitComponentSerializer;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PacketFacet;
import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TextComponent;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$ActionBarLegacy
extends CraftBukkitFacet$PacketFacet<Player>
implements Facet$ActionBar<Player, Object> {
    CraftBukkitFacet$ActionBarLegacy() {
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && CraftBukkitFacet.access$800() != null;
    }

    @Override
    @Nullable
    public Object createMessage(@NotNull Player player, @NotNull Component component) {
        TextComponent textComponent = Component.text(BukkitComponentSerializer.legacy().serialize(component));
        try {
            return CraftBukkitFacet.access$800().invoke(super.createMessage(player, (Component)textComponent), (byte)2);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to invoke PacketPlayOutChat constructor: %s", textComponent);
            return null;
        }
    }
}

