/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.lang.invoke.MethodHandle;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$AbstractBook;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

final class CraftBukkitFacet$BookPre1_13
extends CraftBukkitFacet$AbstractBook {
    private static final String PACKET_TYPE_BOOK_OPEN = "MC|BOpen";
    private static final Class<?> CLASS_BYTE_BUF = MinecraftReflection.findClass("io.netty.buffer.ByteBuf");
    private static final Class<?> CLASS_PACKET_CUSTOM_PAYLOAD = MinecraftReflection.findNmsClass("PacketPlayOutCustomPayload");
    private static final Class<?> CLASS_PACKET_DATA_SERIALIZER = MinecraftReflection.findNmsClass("PacketDataSerializer");
    private static final MethodHandle NEW_PACKET_CUSTOM_PAYLOAD = MinecraftReflection.findConstructor(CLASS_PACKET_CUSTOM_PAYLOAD, String.class, CLASS_PACKET_DATA_SERIALIZER);
    private static final MethodHandle NEW_PACKET_BYTE_BUF = MinecraftReflection.findConstructor(CLASS_PACKET_DATA_SERIALIZER, CLASS_BYTE_BUF);

    CraftBukkitFacet$BookPre1_13() {
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && CLASS_BYTE_BUF != null && CLASS_PACKET_CUSTOM_PAYLOAD != null && NEW_PACKET_CUSTOM_PAYLOAD != null;
    }

    @Override
    protected void sendOpenPacket(@NotNull Player player) {
        ByteBuf byteBuf = Unpooled.buffer();
        byteBuf.writeByte(0);
        Object object = NEW_PACKET_BYTE_BUF.invoke(byteBuf);
        this.sendMessage(player, NEW_PACKET_CUSTOM_PAYLOAD.invoke(PACKET_TYPE_BOOK_OPEN, object));
    }
}

