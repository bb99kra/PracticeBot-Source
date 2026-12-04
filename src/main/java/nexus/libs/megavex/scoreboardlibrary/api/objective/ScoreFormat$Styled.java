/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.api.objective;

import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import org.jetbrains.annotations.NotNull;

public class ScoreFormat$Styled
implements ScoreFormat {
    private final Style style;

    public ScoreFormat$Styled(@NotNull Style style) {
        this.style = style;
    }

    @NotNull
    public Style style() {
        return this.style;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        ScoreFormat$Styled scoreFormat$Styled = (ScoreFormat$Styled)object;
        return this.style.equals(scoreFormat$Styled.style);
    }

    public int hashCode() {
        return this.style.hashCode();
    }

    public String toString() {
        return "Styled{style=" + this.style + "}";
    }
}

