package nexus.libs.megavex.scoreboardlibrary.api.noop;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveManager;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreboardObjective;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class NoopObjectiveManager implements ObjectiveManager {
   private final Map<String, ScoreboardObjective> objectives = new HashMap<>();
   private final Set<Player> players = new HashSet<>();
   private boolean isClosed = true;

   @NotNull
   @Override
   public ScoreboardObjective create(@NotNull String var1) {
      return this.objectives.computeIfAbsent(var1, var0 -> new NoopScoreboardObjective());
   }

   @Override
   public void remove(@NotNull ScoreboardObjective var1) {
      this.objectives.values().remove(var1);
   }

   @Override
   public void display(@NotNull ObjectiveDisplaySlot var1, @NotNull ScoreboardObjective var2) {
   }

   @NotNull
   @Override
   public Collection<Player> players() {
      return Collections.unmodifiableSet(this.players);
   }

   @Override
   public boolean addPlayer(@NotNull Player var1) {
      return this.players.add(var1);
   }

   @Override
   public boolean removePlayer(@NotNull Player var1) {
      return this.players.remove(var1);
   }

   @Override
   public CompletableFuture<Void> removePlayerFuture(@NotNull Player var1) {
      this.players.remove(var1);
      return CompletableFuture.completedFuture(null);
   }

   @Override
   public void close() {
      this.isClosed = true;
   }

   @Override
   public boolean closed() {
      return this.isClosed;
   }
}
