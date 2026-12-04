/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.viaversion.viaversion.api.ViaAPI
 *  io.netty.channel.Channel
 *  org.bukkit.entity.Player
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util;

import com.viaversion.viaversion.api.ViaAPI;
import io.netty.channel.Channel;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PacketSender;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.MinecraftClasses;
import org.bukkit.entity.Player;

public final class ModernPacketSender
implements PacketSender<Object> {
    private static final MethodHandle GET_HANDLE;
    private static final MethodHandle PLAYER_CONNECTION;
    private static final MethodHandle SEND_PACKET;
    private final ViaAPI<Player> via;

    public ModernPacketSender(ViaAPI<Player> viaAPI) {
        this.via = viaAPI;
    }

    @Override
    public void sendPacket(Player player, Object object) {
        Object object2;
        Object object3;
        if (this.via != null && (object3 = this.via.getConnection(player.getUniqueId())) != null && (object2 = object3.getChannel()) != null) {
            object2.eventLoop().execute(() -> ModernPacketSender.lambda$sendPacket$0((Channel)object2, object));
            return;
        }
        try {
            object3 = GET_HANDLE.invoke(player);
            object2 = PLAYER_CONNECTION.invoke(object3);
            SEND_PACKET.invoke(object2, object);
        }
        catch (Throwable throwable) {
            throw new IllegalStateException("couldn't send packet to player", throwable);
        }
    }

    private static /* synthetic */ void lambda$sendPacket$0(Channel channel, Object object) {
        channel.writeAndFlush(object);
    }

    static {
        String[] stringArray;
        Class<?> clazz;
        try {
            clazz = Class.forName(MinecraftClasses.craftBukkit("entity.CraftPlayer"));
        }
        catch (ClassNotFoundException classNotFoundException) {
            throw new ExceptionInInitializerError(classNotFoundException);
        }
        MethodHandles.Lookup lookup = MethodHandles.publicLookup();
        MethodType methodType = MethodType.methodType(PacketAccessors.SERVER_PLAYER_CLASS);
        try {
            GET_HANDLE = lookup.findVirtual(clazz, "getHandle", methodType);
        }
        catch (IllegalAccessException | NoSuchMethodException reflectiveOperationException) {
            throw new ExceptionInInitializerError(reflectiveOperationException);
        }
        MethodHandle methodHandle = null;
        for (Field field : PacketAccessors.SERVER_PLAYER_CLASS.getFields()) {
            if (field.getType() != PacketAccessors.PLAYER_CONNECTION_CLASS) continue;
            try {
                methodHandle = lookup.unreflectGetter(field);
            }
            catch (IllegalAccessException illegalAccessException) {
                throw new ExceptionInInitializerError(illegalAccessException);
            }
        }
        if (methodHandle == null) {
            throw new ExceptionInInitializerError("failed to find player connection field");
        }
        PLAYER_CONNECTION = methodHandle;
        MethodType methodType2 = MethodType.methodType(Void.TYPE, PacketAccessors.PKT_CLASS);
        MethodHandle methodHandle2 = null;
        for (String string : stringArray = new String[]{"a", "sendPacket", "b", "send"}) {
            try {
                methodHandle2 = lookup.findVirtual(PacketAccessors.PLAYER_CONNECTION_CLASS, string, methodType2);
            }
            catch (NoSuchMethodException noSuchMethodException) {
            }
            catch (IllegalAccessException illegalAccessException) {
                throw new ExceptionInInitializerError(illegalAccessException);
            }
        }
        if (methodHandle2 == null) {
            throw new ExceptionInInitializerError(new RuntimeException("Couldn't find send packet method"));
        }
        SEND_PACKET = methodHandle2;
    }
}

