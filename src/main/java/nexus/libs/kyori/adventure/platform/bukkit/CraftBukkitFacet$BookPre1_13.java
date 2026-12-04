package nexus.libs.kyori.adventure.platform.bukkit;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.lang.invoke.MethodHandle;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

final class CraftBukkitFacet$BookPre1_13 extends CraftBukkitFacet$AbstractBook {
   private static final String PACKET_TYPE_BOOK_OPEN = "MC|BOpen";
   private static final Class<?> CLASS_BYTE_BUF = MinecraftReflection.findClass("io.netty.buffer.ByteBuf");
   private static final Class<?> CLASS_PACKET_CUSTOM_PAYLOAD = MinecraftReflection.findNmsClass("PacketPlayOutCustomPayload");
   private static final Class<?> CLASS_PACKET_DATA_SERIALIZER = MinecraftReflection.findNmsClass("PacketDataSerializer");
   private static final MethodHandle NEW_PACKET_CUSTOM_PAYLOAD = MinecraftReflection.findConstructor(
      CLASS_PACKET_CUSTOM_PAYLOAD, String.class, CLASS_PACKET_DATA_SERIALIZER
   );
   private static final MethodHandle NEW_PACKET_BYTE_BUF = MinecraftReflection.findConstructor(CLASS_PACKET_DATA_SERIALIZER, CLASS_BYTE_BUF);

   @Override
   public boolean isSupported() {
      return super.isSupported() && CLASS_BYTE_BUF != null && CLASS_PACKET_CUSTOM_PAYLOAD != null && NEW_PACKET_CUSTOM_PAYLOAD != null;
   }

   @Override
   protected void sendOpenPacket(@NotNull Player var1) {
      ByteBuf var2 = Unpooled.buffer();
      var2.writeByte(0);
      Object var3 = (Object)NEW_PACKET_BYTE_BUF.invoke((ByteBuf)var2);
      this.sendMessage(var1, (Object)NEW_PACKET_CUSTOM_PAYLOAD.invoke((String)"MC|BOpen", (Object)var3));
   }
}
