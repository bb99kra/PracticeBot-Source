package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class SidebarTask$ReloadPlayer extends SidebarTask {
   private final Player player;

   public SidebarTask$ReloadPlayer(@NotNull Player var1) {
      this.player = var1;
   }

   @NotNull
   public Player player() {
      return this.player;
   }
}
