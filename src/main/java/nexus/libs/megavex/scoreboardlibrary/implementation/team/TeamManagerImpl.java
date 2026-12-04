package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BiFunction;
import java.util.function.Function;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamDisplay;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamManager;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.PlayerDisplayable;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.ScoreboardLibraryPlayer;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TeamManagerImpl implements TeamManager, PlayerDisplayable {
   private final ScoreboardLibraryImpl scoreboardLibrary;
   private final Set<Player> players = new HashSet<>(8);
   private final List<Player> internalPlayers = new ArrayList<>(8);
   private final Map<String, ScoreboardTeamImpl> teams = new ConcurrentHashMap<>();
   private final Queue<TeamManagerTask> taskQueue = new ConcurrentLinkedQueue<>();
   private boolean closed;

   public TeamManagerImpl(@NotNull ScoreboardLibraryImpl var1) {
      this.scoreboardLibrary = var1;
   }

   @Override
   public void close() {
      if (!this.closed) {
         this.closed = true;
         this.taskQueue.add(TeamManagerTask$Close.INSTANCE);
      }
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
      ScoreboardTeamImpl var3 = this.teams.get(var1);
      if (var3 != null) {
         return var3;
      } else {
         var3 = new ScoreboardTeamImpl(this, var1);
         this.teams.put(var1, var3);

         for (Player var5 : this.players) {
            Object var6 = var2 == null ? var3.defaultDisplay() : (TeamDisplay)var2.apply(var5, var3);
            this.validateTeamDisplay(var3, (TeamDisplay)var6);
            var3.displayMap().put(var5, (TeamDisplayImpl)var6);
         }

         TeamManagerTask$AddTeam var9 = new TeamManagerTask$AddTeam(var3);
         this.taskQueue.add(var9);
         return var3;
      }
   }

   @Override
   public boolean removeTeam(@NotNull String var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      ScoreboardTeamImpl var2 = this.teams.remove(var1.toLowerCase());
      if (var2 != null) {
         this.taskQueue.add(new TeamManagerTask$RemoveTeam(var2));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void removeTeam(@NotNull ScoreboardTeam var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(var1.teamManager() == this);
      this.checkClosed();
      if (this.teams.remove(var1.name(), (ScoreboardTeamImpl)var1)) {
         this.taskQueue.add(new TeamManagerTask$RemoveTeam((ScoreboardTeamImpl)var1));
      }
   }

   @Override
   public boolean addPlayer(@NotNull Player var1, @Nullable Function<ScoreboardTeam, TeamDisplay> var2) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      if (!this.players.add(var1)) {
         return false;
      } else {
         for (ScoreboardTeamImpl var4 : this.teams.values()) {
            Object var5 = var2 == null ? var4.defaultDisplay() : (TeamDisplay)var2.apply(var4);
            this.validateTeamDisplay(var4, (TeamDisplay)var5);
            var4.displayMap().put(var1, (TeamDisplayImpl)var5);
         }

         this.taskQueue.add(new TeamManagerTask$AddPlayer(var1));
         return true;
      }
   }

   @Override
   public boolean removePlayer(@NotNull Player var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      if (!this.players.remove(var1)) {
         return false;
      } else {
         TeamManagerTask$RemovePlayer var2 = new TeamManagerTask$RemovePlayer(var1, null);
         this.taskQueue.add(var2);
         return true;
      }
   }

   @Override
   public CompletableFuture<Void> removePlayerFuture(@NotNull Player var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      if (!this.players.remove(var1)) {
         return CompletableFuture.completedFuture(null);
      } else {
         CompletableFuture var2 = new CompletableFuture();
         TeamManagerTask$RemovePlayer var3 = new TeamManagerTask$RemovePlayer(var1, var2);
         this.taskQueue.add(var3);
         return var2;
      }
   }

   @NotNull
   public ScoreboardLibraryImpl scoreboardLibrary() {
      return this.scoreboardLibrary;
   }

   @NotNull
   public Queue<TeamManagerTask> taskQueue() {
      return this.taskQueue;
   }

   @Override
   public void display(@NotNull Player var1) {
      for (ScoreboardTeamImpl var3 : this.teams.values()) {
         var3.addPlayer(var1);
      }
   }

   public boolean tick() {
      while (true) {
         TeamManagerTask var1 = this.taskQueue.poll();
         if (var1 == null) {
            return true;
         }

         if (var1 instanceof TeamManagerTask$Close) {
            for (ScoreboardTeamImpl var24 : this.teams.values()) {
               for (TeamDisplayImpl var31 : var24.displayMap().values()) {
                  var31.packetAdapter().removeTeam(var31.players());
               }
            }

            for (Player var25 : this.internalPlayers) {
               Objects.requireNonNull(this.scoreboardLibrary.getPlayer(var25)).teamManagerQueue().remove(this);
            }

            return false;
         }

         if (var1 instanceof TeamManagerTask$AddPlayer) {
            TeamManagerTask$AddPlayer var14 = (TeamManagerTask$AddPlayer)var1;
            ScoreboardLibraryPlayer var23 = this.scoreboardLibrary.getOrCreatePlayer(var14.player());
            var23.teamManagerQueue().add(this);
            this.internalPlayers.add(var14.player());
         } else if (!(var1 instanceof TeamManagerTask$RemovePlayer)) {
            if (var1 instanceof TeamManagerTask$ReloadPlayer) {
               TeamManagerTask$ReloadPlayer var13 = (TeamManagerTask$ReloadPlayer)var1;

               for (ScoreboardTeamImpl var28 : this.teams.values()) {
                  TeamDisplayImpl var30 = var28.displayMap().get(var13.player());
                  if (var30 != null) {
                     var30.packetAdapter().sendProperties(PropertiesPacketType.UPDATE, Collections.singleton(var13.player()));
                  }
               }
            } else if (var1 instanceof TeamManagerTask$AddTeam) {
               TeamManagerTask$AddTeam var12 = (TeamManagerTask$AddTeam)var1;
               ScoreboardTeamImpl var21 = var12.team();

               for (Player var5 : var21.displayMap().keySet()) {
                  ScoreboardLibraryPlayer var6 = this.scoreboardLibrary.getPlayer(var5);
                  if (var6 != null && var6.teamManagerQueue().current() == this) {
                     var21.addPlayer(var5);
                  }
               }
            } else if (var1 instanceof TeamManagerTask$RemoveTeam) {
               TeamManagerTask$RemoveTeam var11 = (TeamManagerTask$RemoveTeam)var1;

               for (TeamDisplayImpl var26 : var11.team().displayMap().values()) {
                  var26.packetAdapter().removeTeam(var26.players());
               }
            } else if (var1 instanceof TeamManagerTask$UpdateTeamDisplay) {
               TeamManagerTask$UpdateTeamDisplay var10 = (TeamManagerTask$UpdateTeamDisplay)var1;
               TeamDisplayImpl var19 = var10.teamDisplay();
               var19.handleUpdateDisplay();
            } else if (var1 instanceof TeamManagerTask$AddEntries) {
               TeamManagerTask$AddEntries var9 = (TeamManagerTask$AddEntries)var1;
               TeamDisplayImpl var18 = var9.teamDisplay();
               var18.handleAddEntries(var9.entries());
            } else if (var1 instanceof TeamManagerTask$RemoveEntries) {
               TeamManagerTask$RemoveEntries var8 = (TeamManagerTask$RemoveEntries)var1;
               TeamDisplayImpl var17 = var8.teamDisplay();
               var17.handleRemoveEntries(var8.entries());
            } else if (var1 instanceof TeamManagerTask$ChangeTeamDisplay) {
               TeamManagerTask$ChangeTeamDisplay var7 = (TeamManagerTask$ChangeTeamDisplay)var1;
               var7.team().changeTeamDisplay(var7.player(), var7.oldTeamDisplay(), var7.newTeamDisplay());
            }
         } else {
            TeamManagerTask$RemovePlayer var2 = (TeamManagerTask$RemovePlayer)var1;

            for (ScoreboardTeamImpl var4 : this.teams.values()) {
               var4.removePlayer(var2.player());
            }

            this.internalPlayers.remove(var2.player());
            Objects.requireNonNull(this.scoreboardLibrary.getPlayer(var2.player())).teamManagerQueue().remove(this);
            if (var2.future() != null) {
               var2.future().complete(null);
            }
         }
      }
   }

   private void checkClosed() {
      if (this.closed) {
         throw new IllegalStateException("TeamManager is closed");
      }
   }

   private void validateTeamDisplay(@NotNull ScoreboardTeam var1, @Nullable TeamDisplay var2) {
      if (var2 == null || var2.team() != var1) {
         throw new IllegalArgumentException("invalid TeamDisplay");
      } else if (!(var2 instanceof TeamDisplayImpl)) {
         throw new IllegalArgumentException("must be TeamDisplayImpl");
      }
   }
}
