package nexus.libs.megavex.scoreboardlibrary.api.objective;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface ObjectiveManager {
   @NotNull
   ScoreboardObjective create(@NotNull String var1);

   void remove(@NotNull ScoreboardObjective var1);

   void display(@NotNull ObjectiveDisplaySlot var1, @NotNull ScoreboardObjective var2);

   @NotNull
   Collection<Player> players();

   boolean addPlayer(@NotNull Player var1);

   default void addPlayers(@NotNull Collection<Player> var1) {
      for (Player var3 : var1) {
         this.addPlayer(var3);
      }
   }

   boolean removePlayer(@NotNull Player var1);

   default void removePlayers(@NotNull Collection<Player> var1) {
      for (Player var3 : var1) {
         this.removePlayer(var3);
      }
   }

   CompletableFuture<Void> removePlayerFuture(@NotNull Player var1);

   void close();

   boolean closed();
}
