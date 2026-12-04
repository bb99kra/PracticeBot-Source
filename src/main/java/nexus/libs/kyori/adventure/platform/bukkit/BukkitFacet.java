package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.facet.FacetBase;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.Nullable;

class BukkitFacet<V extends CommandSender> extends FacetBase<V> {
   protected BukkitFacet(@Nullable Class<? extends V> var1) {
      super(var1);
   }
}
