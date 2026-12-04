package nexus.libs.megavex.scoreboardlibrary.api.objective;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ScoreboardObjective {
   @NotNull
   Component value();

   @NotNull
   ScoreboardObjective value(@NotNull ComponentLike var1);

   @NotNull
   ObjectiveRenderType renderType();

   @NotNull
   ScoreboardObjective renderType(@NotNull ObjectiveRenderType var1);

   @Nullable
   ScoreFormat defaultScoreFormat();

   void defaultScoreFormat(@Nullable ScoreFormat var1);

   void refreshProperties();

   @Nullable
   ObjectiveScore scoreInfo(@NotNull String var1);

   @Deprecated
   @Nullable
   default Integer score(@NotNull String var1) {
      ObjectiveScore var2 = this.scoreInfo(var1);
      return var2 == null ? null : var2.value();
   }

   @NotNull
   ScoreboardObjective score(@NotNull String var1, ObjectiveScore var2);

   @NotNull
   default ScoreboardObjective score(@NotNull String var1, int var2) {
      return this.score(var1, new ObjectiveScore(var2, null, null));
   }

   @NotNull
   default ScoreboardObjective score(@NotNull String var1, int var2, @Nullable ComponentLike var3, @Nullable ScoreFormat var4) {
      return this.score(var1, new ObjectiveScore(var2, var3, var4));
   }

   @NotNull
   default ScoreboardObjective score(@NotNull String var1, int var2, @Nullable ComponentLike var3) {
      return this.score(var1, new ObjectiveScore(var2, var3, null));
   }

   @NotNull
   default ScoreboardObjective score(@NotNull String var1, int var2, @Nullable ScoreFormat var3) {
      return this.score(var1, new ObjectiveScore(var2, null, var3));
   }

   @NotNull
   ScoreboardObjective removeScore(@NotNull String var1);

   void refreshScore(@NotNull String var1);
}
