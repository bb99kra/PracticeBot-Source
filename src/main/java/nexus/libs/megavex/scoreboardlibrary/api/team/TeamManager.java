package nexus.libs.megavex.scoreboardlibrary.api.team;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface TeamManager {
   @NotNull
   Collection<ScoreboardTeam> teams();

   @Nullable
   ScoreboardTeam team(@NotNull String var1);

   boolean teamExists(@NotNull String var1);

   @NotNull
   default ScoreboardTeam createIfAbsent(@NotNull String var1) {
      return this.createIfAbsent(var1, null);
   }

   @NotNull
   ScoreboardTeam createIfAbsent(@NotNull String var1, @Nullable BiFunction<Player, ScoreboardTeam, TeamDisplay> var2);

   boolean removeTeam(@NotNull String var1);

   void removeTeam(@NotNull ScoreboardTeam var1);

   @NotNull
   Collection<Player> players();

   default boolean addPlayer(@NotNull Player var1) {
      return this.addPlayer(var1, null);
   }

   boolean addPlayer(@NotNull Player var1, @Nullable Function<ScoreboardTeam, TeamDisplay> var2);

   default void addPlayers(@NotNull Collection<Player> var1) {
      this.addPlayers(var1, null);
   }

   default void addPlayers(@NotNull Collection<Player> var1, @Nullable Function<ScoreboardTeam, TeamDisplay> var2) {
      for (Player var4 : var1) {
         this.addPlayer(var4, var2);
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
