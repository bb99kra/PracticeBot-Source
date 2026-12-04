package nexus.libs.megavex.scoreboardlibrary.implementation.objective;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class ObjectiveManagerTask$ReloadPlayer extends ObjectiveManagerTask {
   private final Player player;

   public ObjectiveManagerTask$ReloadPlayer(@NotNull Player var1) {
      this.player = var1;
   }

   @NotNull
   public Player player() {
      return this.player;
   }
}
