package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TextComponent;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$ActionBarLegacy extends CraftBukkitFacet$PacketFacet<Player> implements Facet$ActionBar<Player, Object> {
   @Override
   public boolean isSupported() {
      return super.isSupported() && CraftBukkitFacet.access$800() != null;
   }

   @Nullable
   public Object createMessage(@NotNull Player var1, @NotNull Component var2) {
      TextComponent var3 = Component.text(BukkitComponentSerializer.legacy().serialize(var2));

      try {
         return (Object)CraftBukkitFacet.access$800().invoke((Object)super.createMessage(var1, var3), (byte)2);
      } catch (Throwable var5) {
         Knob.logError(var5, "Failed to invoke PacketPlayOutChat constructor: %s", var3);
         return null;
      }
   }
}
