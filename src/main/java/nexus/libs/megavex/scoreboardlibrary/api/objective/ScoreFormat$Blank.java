/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.megavex.scoreboardlibrary.api.objective;

import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;

public class ScoreFormat$Blank
implements ScoreFormat {
    private static final ScoreFormat$Blank INSTANCE = new ScoreFormat$Blank();

    private ScoreFormat$Blank() {
    }

    public String toString() {
        return "Blank";
    }

    static /* synthetic */ ScoreFormat$Blank access$000() {
        return INSTANCE;
    }
}

