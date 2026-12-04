package nexus.libs.megavex.scoreboardlibrary.implementation.objective;

import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import org.jetbrains.annotations.NotNull;

public final class ObjectiveManagerTask$UpdateDisplaySlot extends ObjectiveManagerTask {
   private final ObjectiveDisplaySlot displaySlot;
   private final ScoreboardObjectiveImpl objective;

   public ObjectiveManagerTask$UpdateDisplaySlot(@NotNull ObjectiveDisplaySlot var1, @NotNull ScoreboardObjectiveImpl var2) {
      this.displaySlot = var1;
      this.objective = var2;
   }

   @NotNull
   public ObjectiveDisplaySlot displaySlot() {
      return this.displaySlot;
   }

   @NotNull
   public ScoreboardObjectiveImpl objective() {
      return this.objective;
   }
}
