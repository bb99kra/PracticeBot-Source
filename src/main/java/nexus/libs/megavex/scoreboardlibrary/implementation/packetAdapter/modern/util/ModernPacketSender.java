package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util;

import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.connection.UserConnection;
import io.netty.channel.Channel;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PacketSender;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.MinecraftClasses;
import org.bukkit.entity.Player;

public final class ModernPacketSender implements PacketSender<Object> {
   private static final MethodHandle GET_HANDLE;
   private static final MethodHandle PLAYER_CONNECTION;
   private static final MethodHandle SEND_PACKET;
   private final ViaAPI<Player> via;

   public ModernPacketSender(ViaAPI<Player> var1) {
      this.via = var1;
   }

   @Override
   public void sendPacket(Player var1, Object var2) {
      if (this.via != null) {
         UserConnection var3 = this.via.getConnection(var1.getUniqueId());
         if (var3 != null) {
            Channel var4 = var3.getChannel();
            if (var4 != null) {
               var4.eventLoop().execute(() -> var4.writeAndFlush(var2));
               return;
            }
         }
      }

      try {
         Object var6 = (Object)GET_HANDLE.invoke((Player)var1);
         Object var7 = (Object)PLAYER_CONNECTION.invoke((Object)var6);
         SEND_PACKET.invoke((Object)var7, (Object)var2);
      } catch (Throwable var5) {
         throw new IllegalStateException("couldn't send packet to player", var5);
      }
   }

   static {
      Class var0;
      try {
         var0 = Class.forName(MinecraftClasses.craftBukkit("entity.CraftPlayer"));
      } catch (ClassNotFoundException var16) {
         throw new ExceptionInInitializerError(var16);
      }

      Lookup var1 = MethodHandles.publicLookup();
      MethodType var2 = MethodType.methodType(PacketAccessors.SERVER_PLAYER_CLASS);

      try {
         GET_HANDLE = var1.findVirtual(var0, "getHandle", var2);
      } catch (IllegalAccessException | NoSuchMethodException var15) {
         throw new ExceptionInInitializerError(var15);
      }

      MethodHandle var3 = null;

      for (Field var7 : PacketAccessors.SERVER_PLAYER_CLASS.getFields()) {
         if (var7.getType() == PacketAccessors.PLAYER_CONNECTION_CLASS) {
            try {
               var3 = var1.unreflectGetter(var7);
            } catch (IllegalAccessException var14) {
               throw new ExceptionInInitializerError(var14);
            }
         }
      }

      if (var3 == null) {
         throw new ExceptionInInitializerError("failed to find player connection field");
      } else {
         PLAYER_CONNECTION = var3;
         MethodType var17 = MethodType.methodType(void.class, PacketAccessors.PKT_CLASS);
         MethodHandle var18 = null;
         String[] var19 = new String[]{"a", "sendPacket", "b", "send"};

         for (String var10 : var19) {
            try {
               var18 = var1.findVirtual(PacketAccessors.PLAYER_CONNECTION_CLASS, var10, var17);
            } catch (NoSuchMethodException var12) {
            } catch (IllegalAccessException var13) {
               throw new ExceptionInInitializerError(var13);
            }
         }

         if (var18 == null) {
            throw new ExceptionInInitializerError(new RuntimeException("Couldn't find send packet method"));
         } else {
            SEND_PACKET = var18;
         }
      }
   }
}
