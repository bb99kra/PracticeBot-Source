package nexus.libs.megavex.scoreboardlibrary.implementation.objective;

import org.jetbrains.annotations.NotNull;

public final class ObjectiveManagerTask$UpdateObjective extends ObjectiveManagerTask {
   private final ScoreboardObjectiveImpl objective;

   public ObjectiveManagerTask$UpdateObjective(@NotNull ScoreboardObjectiveImpl var1) {
      this.objective = var1;
   }

   @NotNull
   public ScoreboardObjectiveImpl objective() {
      return this.objective;
   }
}
