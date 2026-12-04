/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.objective;

import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerTask;
import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ScoreboardObjectiveImpl;
import org.jetbrains.annotations.NotNull;

public final class ObjectiveManagerTask$UpdateDisplaySlot
extends ObjectiveManagerTask {
    private final ObjectiveDisplaySlot displaySlot;
    private final ScoreboardObjectiveImpl objective;

    public ObjectiveManagerTask$UpdateDisplaySlot(@NotNull ObjectiveDisplaySlot objectiveDisplaySlot, @NotNull ScoreboardObjectiveImpl scoreboardObjectiveImpl) {
        super(null);
        this.displaySlot = objectiveDisplaySlot;
        this.objective = scoreboardObjectiveImpl;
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

