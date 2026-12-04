/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PacketFacet;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$ActionBar_1_17
extends CraftBukkitFacet$PacketFacet<Player>
implements Facet$ActionBar<Player, Object> {
    @Nullable
    private static final Class<?> CLASS_SET_ACTION_BAR_TEXT_PACKET = MinecraftReflection.findMcClass("network.protocol.game.ClientboundSetActionBarTextPacket");
    @Nullable
    private static final MethodHandle CONSTRUCTOR_ACTION_BAR = MinecraftReflection.findConstructor(CLASS_SET_ACTION_BAR_TEXT_PACKET, CraftBukkitFacet.access$500());

    CraftBukkitFacet$ActionBar_1_17() {
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && CONSTRUCTOR_ACTION_BAR != null;
    }

    @Override
    @Nullable
    public Object createMessage(@NotNull Player player, @NotNull Component component) {
        try {
            return CONSTRUCTOR_ACTION_BAR.invoke(super.createMessage(player, component));
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to invoke PacketPlayOutTitle constructor: %s", component);
            return null;
        }
    }
}

