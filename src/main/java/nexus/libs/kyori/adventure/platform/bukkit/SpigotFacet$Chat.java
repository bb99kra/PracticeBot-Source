package nexus.libs.kyori.adventure.platform.bukkit;

import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.facet.Facet$Chat;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

final class SpigotFacet$Chat extends SpigotFacet$Message<CommandSender> implements Facet$Chat<CommandSender, BaseComponent[]> {
   private static final boolean SUPPORTED = MinecraftReflection.hasClass("org.bukkit.command.CommandSender$Spigot");

   protected SpigotFacet$Chat() {
      super(CommandSender.class);
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && SUPPORTED;
   }

   public void sendMessage(@NotNull CommandSender var1, @NotNull Identity var2, BaseComponent[] var3, @NotNull Object var4) {
      var1.spigot().sendMessage(var3);
   }
}
