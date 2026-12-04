package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class TeamManagerTask$ReloadPlayer extends TeamManagerTask {
   private final Player player;

   public TeamManagerTask$ReloadPlayer(@NotNull Player var1) {
      this.player = var1;
   }

   @NotNull
   public Player player() {
      return this.player;
   }
}
