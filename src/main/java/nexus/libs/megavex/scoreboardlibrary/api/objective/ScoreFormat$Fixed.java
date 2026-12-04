/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.api.objective;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import org.jetbrains.annotations.NotNull;

public class ScoreFormat$Fixed
implements ScoreFormat {
    private final Component content;

    public ScoreFormat$Fixed(@NotNull Component component) {
        this.content = component;
    }

    @NotNull
    public Component content() {
        return this.content;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        ScoreFormat$Fixed scoreFormat$Fixed = (ScoreFormat$Fixed)object;
        return this.content.equals(scoreFormat$Fixed.content);
    }

    public int hashCode() {
        return this.content.hashCode();
    }

    public String toString() {
        return "Fixed{content=" + this.content + "}";
    }
}

