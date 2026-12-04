package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PacketSender;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.MinecraftClasses;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ReflectUtil;
import org.bukkit.entity.Player;

public final class LegacyPacketSender implements PacketSender<Object> {
   public static final LegacyPacketSender INSTANCE = new LegacyPacketSender();
   private static final MethodHandle GET_HANDLE_METHOD;
   private static final MethodHandle PLAYER_CONNECTION_FIELD;
   private static final MethodHandle SEND_PACKET_METHOD;

   private LegacyPacketSender() {
   }

   @Override
   public void sendPacket(Player var1, Object var2) {
      try {
         Object var3 = (Object)GET_HANDLE_METHOD.invoke((Player)var1);
         Object var4 = (Object)PLAYER_CONNECTION_FIELD.invoke((Object)var3);
         SEND_PACKET_METHOD.invoke((Object)var4, (Object)var2);
      } catch (Throwable var5) {
         throw new RuntimeException(var5);
      }
   }

   static {
      Class var0 = ReflectUtil.getClassOrThrow(LegacyMinecraftClasses.server("Packet"));
      Class var1 = ReflectUtil.getClassOrThrow(MinecraftClasses.craftBukkit("entity.CraftPlayer"));
      Lookup var2 = MethodHandles.lookup();

      try {
         Method var3 = var1.getMethod("getHandle");
         GET_HANDLE_METHOD = var2.unreflect(var3);
         Field var4 = var3.getReturnType().getField("playerConnection");
         PLAYER_CONNECTION_FIELD = var2.unreflectGetter(var4);
         Method var5 = var4.getType().getMethod("sendPacket", var0);
         SEND_PACKET_METHOD = var2.unreflect(var5);
      } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException var6) {
         throw new ExceptionInInitializerError(var6);
      }
   }
}
