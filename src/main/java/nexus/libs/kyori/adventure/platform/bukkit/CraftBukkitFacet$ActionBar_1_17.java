package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$ActionBar_1_17 extends CraftBukkitFacet$PacketFacet<Player> implements Facet$ActionBar<Player, Object> {
   @Nullable
   private static final Class<?> CLASS_SET_ACTION_BAR_TEXT_PACKET = MinecraftReflection.findMcClass("network.protocol.game.ClientboundSetActionBarTextPacket");
   @Nullable
   private static final MethodHandle CONSTRUCTOR_ACTION_BAR = MinecraftReflection.findConstructor(
      CLASS_SET_ACTION_BAR_TEXT_PACKET, CraftBukkitFacet.access$500()
   );

   @Override
   public boolean isSupported() {
      return super.isSupported() && CONSTRUCTOR_ACTION_BAR != null;
   }

   @Nullable
   public Object createMessage(@NotNull Player var1, @NotNull Component var2) {
      try {
         return (Object)CONSTRUCTOR_ACTION_BAR.invoke((Object)super.createMessage(var1, var2));
      } catch (Throwable var4) {
         Knob.logError(var4, "Failed to invoke PacketPlayOutTitle constructor: %s", var2);
         return null;
      }
   }
}
