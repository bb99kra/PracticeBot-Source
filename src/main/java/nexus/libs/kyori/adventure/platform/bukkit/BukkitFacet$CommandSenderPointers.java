package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.permission.PermissionChecker;
import nexus.libs.kyori.adventure.platform.facet.Facet$Pointers;
import nexus.libs.kyori.adventure.pointer.Pointers$Builder;
import nexus.libs.kyori.adventure.util.TriState;
import org.bukkit.command.CommandSender;

final class BukkitFacet$CommandSenderPointers extends BukkitFacet<CommandSender> implements Facet$Pointers<CommandSender> {
   BukkitFacet$CommandSenderPointers() {
      super(CommandSender.class);
   }

   public void contributePointers(CommandSender var1, Pointers$Builder var2) {
      var2.withDynamic(Identity.NAME, var1::getName);
      var2.withStatic(PermissionChecker.POINTER, var1x -> {
         if (var1.isPermissionSet(var1x)) {
            return var1.hasPermission(var1x) ? TriState.TRUE : TriState.FALSE;
         } else {
            return TriState.NOT_SET;
         }
      });
   }
}
