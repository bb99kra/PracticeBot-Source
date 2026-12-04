/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.api.objective;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import org.jetbrains.annotations.Nullable;

public final class ObjectiveScore {
    private final int value;
    private final Component displayName;
    private final ScoreFormat format;

    public ObjectiveScore(int n2, @Nullable ComponentLike componentLike, @Nullable ScoreFormat scoreFormat) {
        this.value = n2;
        this.displayName = componentLike == null ? null : componentLike.asComponent();
        this.format = scoreFormat;
    }

    public int value() {
        return this.value;
    }

    @Nullable
    public Component displayName() {
        return this.displayName;
    }

    @Nullable
    public ScoreFormat format() {
        return this.format;
    }

    public String toString() {
        return "ObjectiveScore{value=" + this.value + ", displayName=" + this.displayName + ", format=" + this.format + '}';
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        ObjectiveScore objectiveScore = (ObjectiveScore)object;
        if (this.value != objectiveScore.value) {
            return false;
        }
        if (!Objects.equals(this.displayName, objectiveScore.displayName)) {
            return false;
        }
        return Objects.equals(this.format, objectiveScore.format);
    }

    public int hashCode() {
        int n2 = this.value;
        n2 = 31 * n2 + (this.displayName != null ? this.displayName.hashCode() : 0);
        n2 = 31 * n2 + (this.format != null ? this.format.hashCode() : 0);
        return n2;
    }
}

