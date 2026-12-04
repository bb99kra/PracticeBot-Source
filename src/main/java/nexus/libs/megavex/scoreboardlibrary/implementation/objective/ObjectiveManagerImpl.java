package nexus.libs.megavex.scoreboardlibrary.implementation.objective;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveManager;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveScore;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreboardObjective;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.PlayerDisplayable;
import nexus.libs.megavex.scoreboardlibrary.implementation.player.ScoreboardLibraryPlayer;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class ObjectiveManagerImpl implements ObjectiveManager, PlayerDisplayable {
   private final ScoreboardLibraryImpl library;
   private final Map<String, ScoreboardObjectiveImpl> objectives = new ConcurrentHashMap<>();
   private final Map<ObjectiveDisplaySlot, ScoreboardObjectiveImpl> displaySlots = new HashMap<>();
   private final Set<Player> players = new HashSet<>(8);
   private final Set<Player> displayingPlayers = new HashSet<>(8);
   private final Queue<ObjectiveManagerTask> taskQueue = new ConcurrentLinkedQueue<>();
   private boolean closed;

   public ObjectiveManagerImpl(@NotNull ScoreboardLibraryImpl var1) {
      this.library = var1;
   }

   @NotNull
   public Queue<ObjectiveManagerTask> taskQueue() {
      return this.taskQueue;
   }

   @NotNull
   @Override
   public ScoreboardObjective create(@NotNull String var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      return this.objectives.computeIfAbsent(var1, var2 -> {
         ObjectivePacketAdapter var3 = this.library.packetAdapter().createObjectiveAdapter(var1);
         ScoreboardObjectiveImpl var4 = new ScoreboardObjectiveImpl(var3, this.taskQueue, var1);
         this.taskQueue.add(new ObjectiveManagerTask$AddObjective(var4));
         return var4;
      });
   }

   @Override
   public void remove(@NotNull ScoreboardObjective var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      if (var1 instanceof ScoreboardObjectiveImpl) {
         ScoreboardObjectiveImpl var2 = (ScoreboardObjectiveImpl)var1;
         if (this.objectives.values().remove(var2)) {
            this.displaySlots.values().removeIf(var1x -> var1x == var2);
            var2.close();
            this.taskQueue.add(new ObjectiveManagerTask$RemoveObjective(var2));
         }
      }
   }

   @Override
   public void display(@NotNull ObjectiveDisplaySlot var1, @NotNull ScoreboardObjective var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      this.checkClosed();
      if (!(var2 instanceof ScoreboardObjectiveImpl)) {
         throw new IllegalArgumentException("Invalid objective implementation");
      } else {
         ScoreboardObjectiveImpl var3 = (ScoreboardObjectiveImpl)var2;
         if (this.objectives.get(var3.name()) != var3) {
            throw new IllegalArgumentException("Objective is from a different manager");
         } else {
            this.displaySlots.put(var1, var3);
            this.taskQueue.add(new ObjectiveManagerTask$UpdateDisplaySlot(var1, var3));
         }
      }
   }

   @NotNull
   @Override
   public Collection<Player> players() {
      return Collections.unmodifiableSet(this.players);
   }

   @Override
   public boolean addPlayer(@NotNull Player var1) {
      Preconditions.checkNotNull(var1);
      this.checkClosed();
      if (!this.players.add(var1)) {
         return false;
      } else {
         this.taskQueue.add(new ObjectiveManagerTask$AddPlayer(var1));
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
         this.taskQueue.add(new ObjectiveManagerTask$RemovePlayer(var1, null));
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
         this.taskQueue.add(new ObjectiveManagerTask$RemovePlayer(var1, var2));
         return var2;
      }
   }

   @Override
   public void close() {
      if (!this.closed) {
         this.closed = true;
         this.taskQueue.add(ObjectiveManagerTask$Close.INSTANCE);
      }
   }

   @Override
   public boolean closed() {
      return this.closed;
   }

   public boolean tick() {
      while (true) {
         ObjectiveManagerTask var1 = this.taskQueue.poll();
         if (var1 == null) {
            return true;
         }

         if (var1 instanceof ObjectiveManagerTask$Close) {
            for (ScoreboardObjectiveImpl var22 : this.objectives.values()) {
               var22.packetAdapter().remove(this.displayingPlayers);
            }

            for (Player var23 : this.players) {
               Objects.requireNonNull(this.library.getPlayer(var23)).objectiveManagerQueue().remove(this);
            }

            return false;
         }

         if (var1 instanceof ObjectiveManagerTask$AddPlayer) {
            Player var15 = ((ObjectiveManagerTask$AddPlayer)var1).player();
            ScoreboardLibraryPlayer var21 = this.library.getOrCreatePlayer(var15);
            var21.objectiveManagerQueue().add(this);
         } else if (var1 instanceof ObjectiveManagerTask$RemovePlayer) {
            ObjectiveManagerTask$RemovePlayer var14 = (ObjectiveManagerTask$RemovePlayer)var1;
            Set var20 = Collections.singleton(var14.player());

            for (ScoreboardObjectiveImpl var28 : this.objectives.values()) {
               var28.packetAdapter().remove(var20);
            }

            this.displayingPlayers.remove(var14.player());
            Objects.requireNonNull(this.library.getPlayer(var14.player())).objectiveManagerQueue().remove(this);
            if (var14.future() != null) {
               var14.future().complete(null);
            }
         } else if (!(var1 instanceof ObjectiveManagerTask$ReloadPlayer)) {
            if (var1 instanceof ObjectiveManagerTask$AddObjective) {
               ScoreboardObjectiveImpl var13 = ((ObjectiveManagerTask$AddObjective)var1).objective();
               var13.sendProperties(this.displayingPlayers, PropertiesPacketType.CREATE);
               var13.wasDisplayed(true);
            } else if (var1 instanceof ObjectiveManagerTask$RemoveObjective) {
               ScoreboardObjectiveImpl var12 = ((ObjectiveManagerTask$RemoveObjective)var1).objective();
               var12.packetAdapter().remove(this.displayingPlayers);
            } else if (var1 instanceof ObjectiveManagerTask$UpdateObjective) {
               ScoreboardObjectiveImpl var11 = ((ObjectiveManagerTask$UpdateObjective)var1).objective();
               var11.sendProperties(this.displayingPlayers, PropertiesPacketType.UPDATE);
            } else if (var1 instanceof ObjectiveManagerTask$UpdateScore) {
               ObjectiveManagerTask$UpdateScore var10 = (ObjectiveManagerTask$UpdateScore)var1;
               ScoreboardObjectiveImpl var19 = var10.objective();
               String var25 = var10.entry();
               ObjectiveScore var27 = var10.score();
               if (var27 != null) {
                  var19.packetAdapter().sendScore(this.displayingPlayers, var25, var27.value(), var27.displayName(), var27.format());
               } else {
                  var19.packetAdapter().removeScore(this.displayingPlayers, var25);
               }
            } else if (var1 instanceof ObjectiveManagerTask$UpdateDisplaySlot) {
               ObjectiveManagerTask$UpdateDisplaySlot var9 = (ObjectiveManagerTask$UpdateDisplaySlot)var1;
               ObjectiveDisplaySlot var18 = var9.displaySlot();
               ScoreboardObjectiveImpl var24 = var9.objective();
               var24.packetAdapter().display(this.displayingPlayers, var18);
            }
         } else {
            Player var2 = ((ObjectiveManagerTask$ReloadPlayer)var1).player();
            Set var3 = Collections.singleton(var2);

            for (ScoreboardObjectiveImpl var5 : this.objectives.values()) {
               var5.sendProperties(var3, PropertiesPacketType.UPDATE);

               for (Entry var7 : var5.scores().entrySet()) {
                  ObjectiveScore var8 = (ObjectiveScore)var7.getValue();
                  var5.packetAdapter().sendScore(var3, (String)var7.getKey(), var8.value(), var8.displayName(), var8.format());
               }
            }
         }
      }
   }

   @Override
   public void display(@NotNull Player var1) {
      this.displayingPlayers.add(var1);
      Set var2 = Collections.singleton(var1);

      for (ScoreboardObjectiveImpl var4 : this.objectives.values()) {
         if (var4.wasDisplayed()) {
            var4.sendProperties(var2, PropertiesPacketType.CREATE);

            for (Entry var6 : var4.scores().entrySet()) {
               ObjectiveScore var7 = (ObjectiveScore)var6.getValue();
               var4.packetAdapter().sendScore(var2, (String)var6.getKey(), var7.value(), var7.displayName(), var7.format());
            }
         }
      }

      for (Entry var9 : this.displaySlots.entrySet()) {
         if (((ScoreboardObjectiveImpl)var9.getValue()).wasDisplayed()) {
            ((ScoreboardObjectiveImpl)var9.getValue()).packetAdapter().display(var2, (ObjectiveDisplaySlot)var9.getKey());
         }
      }
   }

   private void checkClosed() {
      if (this.closed) {
         throw new IllegalStateException("ObjectiveManager is closed");
      }
   }
}
