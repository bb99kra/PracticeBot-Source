/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PacketSender;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.LegacyMinecraftClasses;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.MinecraftClasses;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ReflectUtil;
import org.bukkit.entity.Player;

public final class LegacyPacketSender
implements PacketSender<Object> {
    public static final LegacyPacketSender INSTANCE = new LegacyPacketSender();
    private static final MethodHandle GET_HANDLE_METHOD;
    private static final MethodHandle PLAYER_CONNECTION_FIELD;
    private static final MethodHandle SEND_PACKET_METHOD;

    private LegacyPacketSender() {
    }

    @Override
    public void sendPacket(Player player, Object object) {
        try {
            Object object2 = GET_HANDLE_METHOD.invoke(player);
            Object object3 = PLAYER_CONNECTION_FIELD.invoke(object2);
            SEND_PACKET_METHOD.invoke(object3, object);
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    static {
        Class<?> clazz = ReflectUtil.getClassOrThrow(LegacyMinecraftClasses.server("Packet"));
        Class<?> clazz2 = ReflectUtil.getClassOrThrow(MinecraftClasses.craftBukkit("entity.CraftPlayer"));
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        try {
            Method method = clazz2.getMethod("getHandle", new Class[0]);
            GET_HANDLE_METHOD = lookup.unreflect(method);
            Field field = method.getReturnType().getField("playerConnection");
            PLAYER_CONNECTION_FIELD = lookup.unreflectGetter(field);
            Method method2 = field.getType().getMethod("sendPacket", clazz);
            SEND_PACKET_METHOD = lookup.unreflect(method2);
        }
        catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException reflectiveOperationException) {
            throw new ExceptionInInitializerError(reflectiveOperationException);
        }
    }
}

