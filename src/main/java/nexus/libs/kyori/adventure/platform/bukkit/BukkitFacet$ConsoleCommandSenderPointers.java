package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.facet.Facet$Pointers;
import nexus.libs.kyori.adventure.platform.facet.FacetPointers;
import nexus.libs.kyori.adventure.platform.facet.FacetPointers$Type;
import nexus.libs.kyori.adventure.pointer.Pointers$Builder;
import org.bukkit.command.ConsoleCommandSender;

final class BukkitFacet$ConsoleCommandSenderPointers extends BukkitFacet<ConsoleCommandSender> implements Facet$Pointers<ConsoleCommandSender> {
   BukkitFacet$ConsoleCommandSenderPointers() {
      super(ConsoleCommandSender.class);
   }

   public void contributePointers(ConsoleCommandSender var1, Pointers$Builder var2) {
      var2.withStatic(FacetPointers.TYPE, FacetPointers$Type.CONSOLE);
   }
}
