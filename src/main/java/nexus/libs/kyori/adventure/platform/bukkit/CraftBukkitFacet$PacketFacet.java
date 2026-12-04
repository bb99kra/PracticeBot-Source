/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftComponentSerializer;
import nexus.libs.kyori.adventure.platform.facet.Facet$Message;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$PacketFacet<V extends CommandSender>
extends CraftBukkitFacet<V>
implements Facet$Message<V, Object> {
    protected CraftBukkitFacet$PacketFacet() {
        super(CLASS_CRAFT_PLAYER);
    }

    public void sendPacket(@NotNull Player player, @Nullable Object object) {
        if (object == null) {
            return;
        }
        try {
            CraftBukkitFacet.access$100().invoke(CraftBukkitFacet.access$000().invoke(CRAFT_PLAYER_GET_HANDLE.invoke(player)), object);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to invoke CraftBukkit sendPacket: %s", object);
        }
    }

    public void sendMessage(@NotNull V v2, @Nullable Object object) {
        this.sendPacket((Player)v2, object);
    }

    @Override
    @Nullable
    public Object createMessage(@NotNull V v2, @NotNull Component component) {
        try {
            return MinecraftComponentSerializer.get().serialize(component);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to serialize net.minecraft.server IChatBaseComponent: %s", component);
            return null;
        }
    }
}

