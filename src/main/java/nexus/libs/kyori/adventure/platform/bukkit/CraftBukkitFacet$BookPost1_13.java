package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

final class CraftBukkitFacet$BookPost1_13 extends CraftBukkitFacet$AbstractBook {
   private static final Class<?> CLASS_ENUM_HAND = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("EnumHand"),
      MinecraftReflection.findMcClassName("world.EnumHand"),
      MinecraftReflection.findMcClassName("world.InteractionHand")
   );
   private static final Object HAND_MAIN = MinecraftReflection.findEnum(CLASS_ENUM_HAND, "MAIN_HAND", 0);
   private static final Class<?> PACKET_OPEN_BOOK = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("PacketPlayOutOpenBook"),
      MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutOpenBook"),
      MinecraftReflection.findMcClassName("network.protocol.game.ClientboundOpenBookPacket")
   );
   private static final MethodHandle NEW_PACKET_OPEN_BOOK = MinecraftReflection.findConstructor(PACKET_OPEN_BOOK, CLASS_ENUM_HAND);

   @Override
   public boolean isSupported() {
      return super.isSupported() && HAND_MAIN != null && NEW_PACKET_OPEN_BOOK != null;
   }

   @Override
   protected void sendOpenPacket(@NotNull Player var1) {
      this.sendMessage(var1, (Object)NEW_PACKET_OPEN_BOOK.invoke((Object)HAND_MAIN));
   }
}
