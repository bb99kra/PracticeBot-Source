package nexus.libs.kyori.adventure.platform.bukkit;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

final class SpigotFacet$ActionBar extends SpigotFacet$ChatWithType implements Facet$ActionBar<Player, BaseComponent[]> {
   public void sendMessage(@NotNull Player var1, BaseComponent[] var2) {
      var1.spigot().sendMessage(ChatMessageType.ACTION_BAR, var2);
   }
}
