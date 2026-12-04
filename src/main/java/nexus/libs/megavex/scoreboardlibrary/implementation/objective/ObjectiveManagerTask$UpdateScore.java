/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.objective;

import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveScore;
import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerTask;
import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ScoreboardObjectiveImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ObjectiveManagerTask$UpdateScore
extends ObjectiveManagerTask {
    private final ScoreboardObjectiveImpl objective;
    private final String entry;
    private final ObjectiveScore score;

    public ObjectiveManagerTask$UpdateScore(@NotNull ScoreboardObjectiveImpl scoreboardObjectiveImpl, @NotNull String string, @Nullable ObjectiveScore objectiveScore) {
        super(null);
        this.objective = scoreboardObjectiveImpl;
        this.entry = string;
        this.score = objectiveScore;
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

