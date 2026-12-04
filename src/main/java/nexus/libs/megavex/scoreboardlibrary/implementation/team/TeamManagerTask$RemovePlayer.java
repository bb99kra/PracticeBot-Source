package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TeamManagerTask$RemovePlayer extends TeamManagerTask {
   private final Player player;
   private final CompletableFuture<Void> future;

   public TeamManagerTask$RemovePlayer(@NotNull Player var1, @Nullable CompletableFuture<Void> var2) {
      this.player = var1;
      this.future = var2;
   }

   @NotNull
   public Player player() {
      return this.player;
   }

   @Nullable
   public CompletableFuture<Void> future() {
      return this.future;
   }
}
