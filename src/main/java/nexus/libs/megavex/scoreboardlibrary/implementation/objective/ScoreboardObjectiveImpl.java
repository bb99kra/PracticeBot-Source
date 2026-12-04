package nexus.libs.megavex.scoreboardlibrary.implementation.objective;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveScore;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreboardObjective;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective.ObjectivePacketAdapter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ScoreboardObjectiveImpl implements ScoreboardObjective {
   private final ObjectivePacketAdapter packetAdapter;
   private final Queue<ObjectiveManagerTask> taskQueue;
   private final String name;
   private final Map<String, ObjectiveScore> scores = new HashMap<>();
   private Component value = Component.empty();
   private ObjectiveRenderType renderType = ObjectiveRenderType.INTEGER;
   private ScoreFormat defaultScoreFormat;
   private boolean closed;
   private boolean wasDisplayed;

   public ScoreboardObjectiveImpl(@NotNull ObjectivePacketAdapter var1, @NotNull Queue<ObjectiveManagerTask> var2, @NotNull String var3) {
      this.packetAdapter = var1;
      this.taskQueue = var2;
      this.name = var3;
   }

   public ObjectivePacketAdapter packetAdapter() {
      return this.packetAdapter;
   }

   @NotNull
   public Map<String, ObjectiveScore> scores() {
      return this.scores;
   }

   @NotNull
   public String name() {
      return this.name;
   }

   public void close() {
      this.closed = true;
   }

   @NotNull
   @Override
   public Component value() {
      return this.value;
   }

   @NotNull
   @Override
   public ScoreboardObjective value(@NotNull ComponentLike var1) {
      Component var2 = var1.asComponent();
      if (!this.value.equals(var2)) {
         this.value = var2;
         if (!this.closed) {
            this.taskQueue.add(new ObjectiveManagerTask$UpdateObjective(this));
         }
      }

      return this;
   }

   @NotNull
   @Override
   public ObjectiveRenderType renderType() {
      return this.renderType;
   }

   @NotNull
   @Override
   public ScoreboardObjective renderType(@NotNull ObjectiveRenderType var1) {
      if (this.renderType != var1) {
         this.renderType = var1;
         if (!this.closed) {
            this.taskQueue.add(new ObjectiveManagerTask$UpdateObjective(this));
         }
      }

      return this;
   }

   @Nullable
   @Override
   public ScoreFormat defaultScoreFormat() {
      return this.defaultScoreFormat;
   }

   @Override
   public void defaultScoreFormat(@Nullable ScoreFormat var1) {
      if (!Objects.equals(this.defaultScoreFormat, var1)) {
         this.defaultScoreFormat = var1;
         this.taskQueue.add(new ObjectiveManagerTask$UpdateObjective(this));
      }
   }

   @Override
   public void refreshProperties() {
      if (!this.closed) {
         this.taskQueue.add(new ObjectiveManagerTask$UpdateObjective(this));
      }
   }

   @Nullable
   @Override
   public ObjectiveScore scoreInfo(@NotNull String var1) {
      return this.scores.get(var1);
   }

   @NotNull
   @Override
   public ScoreboardObjective score(@NotNull String var1, ObjectiveScore var2) {
      ObjectiveScore var3 = this.scores.put(var1, var2);
      if (!Objects.equals(var3, var2)) {
         this.taskQueue.add(new ObjectiveManagerTask$UpdateScore(this, var1, var2));
      }

      return this;
   }

   @NotNull
   @Override
   public ScoreboardObjective removeScore(@NotNull String var1) {
      if (this.scores.remove(var1) != null) {
         this.taskQueue.add(new ObjectiveManagerTask$UpdateScore(this, var1, null));
      }

      return this;
   }

   @Override
   public void refreshScore(@NotNull String var1) {
      ObjectiveScore var2 = this.scores.get(var1);
      if (var2 != null) {
         this.taskQueue.add(new ObjectiveManagerTask$UpdateScore(this, var1, var2));
      }
   }

   public void sendProperties(@NotNull Collection<Player> var1, @NotNull PropertiesPacketType var2) {
      this.packetAdapter.sendProperties(var1, var2, this.value, this.renderType, this.defaultScoreFormat);
   }

   public boolean wasDisplayed() {
      return this.wasDisplayed;
   }

   public void wasDisplayed(boolean var1) {
      this.wasDisplayed = var1;
   }
}
