package nexus.libs.kyori.adventure.platform.bukkit;

import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.platform.facet.Facet$Message;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.bungeecord.BungeeComponentSerializer;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class SpigotFacet$Message<V extends CommandSender> extends SpigotFacet<V> implements Facet$Message<V, BaseComponent[]> {
   private static final BungeeComponentSerializer SERIALIZER = BungeeComponentSerializer.of(
      BukkitComponentSerializer.gson(), BukkitComponentSerializer.legacy()
   );

   protected SpigotFacet$Message(@Nullable Class<? extends V> var1) {
      super(var1);
   }

   @NotNull
   public BaseComponent[] createMessage(@NotNull V var1, @NotNull Component var2) {
      return SERIALIZER.serialize(var2);
   }
}
