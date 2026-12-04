/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.megavex.scoreboardlibrary.api.objective;

import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;

public class ObjectiveDisplaySlot$BelowName
implements ObjectiveDisplaySlot {
    private static final ObjectiveDisplaySlot$BelowName INSTANCE = new ObjectiveDisplaySlot$BelowName();

    private ObjectiveDisplaySlot$BelowName() {
    }

    public String toString() {
        return "BelowName";
    }

    static /* synthetic */ ObjectiveDisplaySlot$BelowName access$200() {
        return INSTANCE;
    }
}

