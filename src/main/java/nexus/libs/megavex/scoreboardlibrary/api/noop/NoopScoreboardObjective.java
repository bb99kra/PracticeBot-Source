package nexus.libs.megavex.scoreboardlibrary.api.noop;

import java.util.HashMap;
import java.util.Map;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveScore;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreboardObjective;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class NoopScoreboardObjective implements ScoreboardObjective {
   private final Map<String, ObjectiveScore> scores = new HashMap<>();
   private Component value = Component.empty();
   private ObjectiveRenderType renderType;
   private ScoreFormat defaultScoreFormat;

   @NotNull
   @Override
   public Component value() {
      return this.value;
   }

   @NotNull
   @Override
   public ScoreboardObjective value(@NotNull ComponentLike var1) {
      this.value = var1.asComponent();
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
      this.renderType = var1;
      return this;
   }

   @Nullable
   @Override
   public ScoreFormat defaultScoreFormat() {
      return this.defaultScoreFormat;
   }

   @Override
   public void defaultScoreFormat(@Nullable ScoreFormat var1) {
      this.defaultScoreFormat = var1;
   }

   @Override
   public void refreshProperties() {
   }

   @Nullable
   @Override
   public ObjectiveScore scoreInfo(@NotNull String var1) {
      return this.scores.get(var1);
   }

   @NotNull
   @Override
   public ScoreboardObjective score(@NotNull String var1, ObjectiveScore var2) {
      this.scores.put(var1, var2);
      return this;
   }

   @NotNull
   @Override
   public ScoreboardObjective removeScore(@NotNull String var1) {
      this.scores.remove(var1);
      return this;
   }

   @Override
   public void refreshScore(@NotNull String var1) {
   }
}
