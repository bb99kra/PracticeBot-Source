/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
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

public class NoopScoreboardObjective
implements ScoreboardObjective {
    private final Map<String, ObjectiveScore> scores = new HashMap<String, ObjectiveScore>();
    private Component value = Component.empty();
    private ObjectiveRenderType renderType;
    private ScoreFormat defaultScoreFormat;

    @Override
    @NotNull
    public Component value() {
        return this.value;
    }

    @Override
    @NotNull
    public ScoreboardObjective value(@NotNull ComponentLike componentLike) {
        this.value = componentLike.asComponent();
        return this;
    }

    @Override
    @NotNull
    public ObjectiveRenderType renderType() {
        return this.renderType;
    }

    @Override
    @NotNull
    public ScoreboardObjective renderType(@NotNull ObjectiveRenderType objectiveRenderType) {
        this.renderType = objectiveRenderType;
        return this;
    }

    @Override
    @Nullable
    public ScoreFormat defaultScoreFormat() {
        return this.defaultScoreFormat;
    }

    @Override
    public void defaultScoreFormat(@Nullable ScoreFormat scoreFormat) {
        this.defaultScoreFormat = scoreFormat;
    }

    @Override
    public void refreshProperties() {
    }

    @Override
    @Nullable
    public ObjectiveScore scoreInfo(@NotNull String string) {
        return this.scores.get(string);
    }

    @Override
    @NotNull
    public ScoreboardObjective score(@NotNull String string, ObjectiveScore objectiveScore) {
        this.scores.put(string, objectiveScore);
        return this;
    }

    @Override
    @NotNull
    public ScoreboardObjective removeScore(@NotNull String string) {
        this.scores.remove(string);
        return this;
    }

    @Override
    public void refreshScore(@NotNull String string) {
    }
}

