package nexus.libs.kyori.adventure.platform.bukkit;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

final class CraftBukkitFacet$Book1_13 extends CraftBukkitFacet$AbstractBook {
   private static final Class<?> CLASS_BYTE_BUF = MinecraftReflection.findClass("io.netty.buffer.ByteBuf");
   private static final Class<?> CLASS_PACKET_CUSTOM_PAYLOAD = MinecraftReflection.findNmsClass("PacketPlayOutCustomPayload");
   private static final Class<?> CLASS_FRIENDLY_BYTE_BUF = MinecraftReflection.findNmsClass("PacketDataSerializer");
   private static final Class<?> CLASS_RESOURCE_LOCATION = MinecraftReflection.findNmsClass("MinecraftKey");
   private static final Object PACKET_TYPE_BOOK_OPEN;
   private static final MethodHandle NEW_PACKET_CUSTOM_PAYLOAD = MinecraftReflection.findConstructor(
      CLASS_PACKET_CUSTOM_PAYLOAD, CLASS_RESOURCE_LOCATION, CLASS_FRIENDLY_BYTE_BUF
   );
   private static final MethodHandle NEW_FRIENDLY_BYTE_BUF = MinecraftReflection.findConstructor(CLASS_FRIENDLY_BYTE_BUF, CLASS_BYTE_BUF);

   @Override
   public boolean isSupported() {
      return super.isSupported() && CLASS_BYTE_BUF != null && NEW_PACKET_CUSTOM_PAYLOAD != null && PACKET_TYPE_BOOK_OPEN != null;
   }

   @Override
   protected void sendOpenPacket(@NotNull Player var1) {
      ByteBuf var2 = Unpooled.buffer();
      var2.writeByte(0);
      Object var3 = (Object)NEW_FRIENDLY_BYTE_BUF.invoke((ByteBuf)var2);
      this.sendMessage(var1, (Object)NEW_PACKET_CUSTOM_PAYLOAD.invoke((Object)PACKET_TYPE_BOOK_OPEN, (Object)var3));
   }

   static {
      Object var0 = null;
      if (CLASS_RESOURCE_LOCATION != null) {
         try {
            var0 = CLASS_RESOURCE_LOCATION.getConstructor(String.class).newInstance("minecraft:book_open");
         } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException | InstantiationException var2) {
         }
      }

      PACKET_TYPE_BOOK_OPEN = var0;
   }
}
