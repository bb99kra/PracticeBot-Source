package nexus.libs.megavex.scoreboardlibrary.implementation.objective;

import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveScore;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ObjectiveManagerTask$UpdateScore extends ObjectiveManagerTask {
   private final ScoreboardObjectiveImpl objective;
   private final String entry;
   private final ObjectiveScore score;

   public ObjectiveManagerTask$UpdateScore(@NotNull ScoreboardObjectiveImpl var1, @NotNull String var2, @Nullable ObjectiveScore var3) {
      this.objective = var1;
      this.entry = var2;
      this.score = var3;
   }

   @NotNull
   public ScoreboardObjectiveImpl objective() {
      return this.objective;
   }

   @NotNull
   public String entry() {
      return this.entry;
   }

   @Nullable
   public ObjectiveScore score() {
      return this.score;
   }
}
