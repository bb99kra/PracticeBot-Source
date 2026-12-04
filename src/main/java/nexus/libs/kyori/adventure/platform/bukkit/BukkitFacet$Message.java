package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.facet.Facet$Message;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class BukkitFacet$Message<V extends CommandSender> extends BukkitFacet<V> implements Facet$Message<V, String> {
   protected BukkitFacet$Message(@Nullable Class<? extends V> var1) {
      super(var1);
   }

   @NotNull
   public String createMessage(@NotNull V var1, @NotNull Component var2) {
      return BukkitComponentSerializer.legacy().serialize(var2);
   }
}
