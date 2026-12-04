package nexus.libs.megavex.scoreboardlibrary.api.noop;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import java.util.function.Function;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamDisplay;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamManager;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class NoopTeamManager implements TeamManager {
   private final Set<Player> players = new HashSet<>();
   private final Map<String, NoopScoreboardTeam> teams = new HashMap<>();
   private boolean closed;

   @Override
   public void close() {
      this.closed = true;
   }

   @Override
   public boolean closed() {
      return this.closed;
   }

   @NotNull
   @Override
   public Collection<Player> players() {
      return this.closed ? Collections.emptySet() : Collections.unmodifiableSet(this.players);
   }

   @Override
   public boolean removePlayer(@NotNull Player var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      if (!this.players.remove(var1)) {
         return false;
      } else {
         for (NoopScoreboardTeam var3 : this.teams.values()) {
            var3.displayMap().remove(var1);
         }

         return true;
      }
   }

   @Override
   public CompletableFuture<Void> removePlayerFuture(@NotNull Player var1) {
      this.removePlayer(var1);
      return CompletableFuture.completedFuture(null);
   }

   @NotNull
   @Override
   public Collection<ScoreboardTeam> teams() {
      return (Collection<ScoreboardTeam>)(this.closed ? Collections.emptySet() : Collections.unmodifiableCollection(this.teams.values()));
   }

   @Nullable
   @Override
   public ScoreboardTeam team(@NotNull String var1) {
      return this.teams.get(var1.toLowerCase());
   }

   @Override
   public boolean teamExists(@NotNull String var1) {
      return this.teams.containsKey(var1.toLowerCase());
   }

   @NotNull
   @Override
   public ScoreboardTeam createIfAbsent(@NotNull String var1, @Nullable BiFunction<Player, ScoreboardTeam, TeamDisplay> var2) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      var1 = var1.toLowerCase();
      NoopScoreboardTeam var3 = this.teams.get(var1);
      if (var3 != null) {
         return var3;
      } else {
         var3 = new NoopScoreboardTeam(this, var1);

         for (Player var5 : this.players) {
            Object var6 = var2 == null ? var3.defaultDisplay() : (TeamDisplay)var2.apply(var5, var3);
            this.validateTeamDisplay(var3, (TeamDisplay)var6);
            var3.displayMap().put(var5, (TeamDisplay)var6);
         }

         this.teams.put(var1, var3);
         return var3;
      }
   }

   @Override
   public boolean removeTeam(@NotNull String var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      return this.teams.remove(var1.toLowerCase()) != null;
   }

   @Override
   public void removeTeam(@NotNull ScoreboardTeam var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(var1.teamManager() == this);
      this.checkClosed();
      this.teams.remove(var1.name(), (NoopScoreboardTeam)var1);
   }

   @Override
   public boolean addPlayer(@NotNull Player var1, @Nullable Function<ScoreboardTeam, TeamDisplay> var2) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      if (!this.players.add(var1)) {
         return false;
      } else {
         for (NoopScoreboardTeam var4 : this.teams.values()) {
            Object var5 = var2 == null ? var4.defaultDisplay() : (TeamDisplay)var2.apply(var4);
            this.validateTeamDisplay(var4, (TeamDisplay)var5);
            var4.displayMap().put(var1, (TeamDisplay)var5);
         }

         return true;
      }
   }

   private void validateTeamDisplay(@NotNull ScoreboardTeam var1, @Nullable TeamDisplay var2) {
      if (var2 == null || var2.team() != var1) {
         throw new IllegalArgumentException("invalid TeamDisplay");
      } else if (!(var2 instanceof NoopTeamDisplay)) {
         throw new IllegalArgumentException("must be TeamDisplayImpl");
      }
   }

   private void checkClosed() {
      if (this.closed) {
         throw new IllegalStateException("NoopTeamManager is closed");
      }
   }
}
