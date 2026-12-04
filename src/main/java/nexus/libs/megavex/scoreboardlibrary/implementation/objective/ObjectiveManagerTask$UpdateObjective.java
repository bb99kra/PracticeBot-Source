/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.objective;

import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerTask;
import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ScoreboardObjectiveImpl;
import org.jetbrains.annotations.NotNull;

public final class ObjectiveManagerTask$UpdateObjective
extends ObjectiveManagerTask {
    private final ScoreboardObjectiveImpl objective;

    public ObjectiveManagerTask$UpdateObjective(@NotNull ScoreboardObjectiveImpl scoreboardObjectiveImpl) {
        super(null);
        this.objective = scoreboardObjectiveImpl;
    }

    @NotNull
    public ScoreboardObjectiveImpl objective() {
        return this.objective;
    }
}

