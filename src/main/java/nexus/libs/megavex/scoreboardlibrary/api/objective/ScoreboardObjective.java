/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.api.objective;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveRenderType;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveScore;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ScoreboardObjective {
    @NotNull
    public Component value();

    @NotNull
    public ScoreboardObjective value(@NotNull ComponentLike var1);

    @NotNull
    public ObjectiveRenderType renderType();

    @NotNull
    public ScoreboardObjective renderType(@NotNull ObjectiveRenderType var1);

    @Nullable
    public ScoreFormat defaultScoreFormat();

    public void defaultScoreFormat(@Nullable ScoreFormat var1);

    public void refreshProperties();

    @Nullable
    public ObjectiveScore scoreInfo(@NotNull String var1);

    @Deprecated
    @Nullable
    default public Integer score(@NotNull String string) {
        ObjectiveScore objectiveScore = this.scoreInfo(string);
        return objectiveScore == null ? null : Integer.valueOf(objectiveScore.value());
    }

    @NotNull
    public ScoreboardObjective score(@NotNull String var1, ObjectiveScore var2);

    @NotNull
    default public ScoreboardObjective score(@NotNull String string, int n2) {
        return this.score(string, new ObjectiveScore(n2, null, null));
    }

    @NotNull
    default public ScoreboardObjective score(@NotNull String string, int n2, @Nullable ComponentLike componentLike, @Nullable ScoreFormat scoreFormat) {
        return this.score(string, new ObjectiveScore(n2, componentLike, scoreFormat));
    }

    @NotNull
    default public ScoreboardObjective score(@NotNull String string, int n2, @Nullable ComponentLike componentLike) {
        return this.score(string, new ObjectiveScore(n2, componentLike, null));
    }

    @NotNull
    default public ScoreboardObjective score(@NotNull String string, int n2, @Nullable ScoreFormat scoreFormat) {
        return this.score(string, new ObjectiveScore(n2, null, scoreFormat));
    }

    @NotNull
    public ScoreboardObjective removeScore(@NotNull String var1);

    public void refreshScore(@NotNull String var1);
}

