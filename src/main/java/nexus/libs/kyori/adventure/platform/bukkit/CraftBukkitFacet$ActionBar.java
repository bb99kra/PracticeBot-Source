package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$ActionBar extends CraftBukkitFacet$PacketFacet<Player> implements Facet$ActionBar<Player, Object> {
   @Override
   public boolean isSupported() {
      return super.isSupported() && CraftBukkitFacet.access$600() != null;
   }

   @Nullable
   public Object createMessage(@NotNull Player var1, @NotNull Component var2) {
      try {
         return (Object)CraftBukkitFacet.access$700().invoke((Object)CraftBukkitFacet.access$600(), (Object)super.createMessage(var1, var2));
      } catch (Throwable var4) {
         Knob.logError(var4, "Failed to invoke PacketPlayOutTitle constructor: %s", var2);
         return null;
      }
   }
}
