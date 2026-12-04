package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.UUID;
import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.facet.Facet$Chat;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

class CraftBukkitFacet$Chat extends CraftBukkitFacet$PacketFacet<CommandSender> implements Facet$Chat<CommandSender, Object> {
   @Override
   public boolean isSupported() {
      return super.isSupported() && CraftBukkitFacet.access$200() != null;
   }

   public void sendMessage(@NotNull CommandSender var1, @NotNull Identity var2, @NotNull Object var3, @NotNull Object var4) {
      Object var5 = var4 == MessageType.CHAT ? CraftBukkitFacet.access$300() : CraftBukkitFacet.access$400();

      try {
         this.sendMessage(var1, (Object)CraftBukkitFacet.access$200().invoke((Object)var3, (Object)var5, (UUID)var2.uuid()));
      } catch (Throwable var7) {
         Knob.logError(var7, "Failed to invoke PacketPlayOutChat constructor: %s %s", var3, var5);
      }
   }
}
