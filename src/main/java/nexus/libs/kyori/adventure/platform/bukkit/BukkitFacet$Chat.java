package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.facet.Facet$Chat;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

class BukkitFacet$Chat extends BukkitFacet$Message<CommandSender> implements Facet$Chat<CommandSender, String> {
   protected BukkitFacet$Chat() {
      super(CommandSender.class);
   }

   public void sendMessage(@NotNull CommandSender var1, @NotNull Identity var2, @NotNull String var3, @NotNull Object var4) {
      var1.sendMessage(var3);
   }
}
