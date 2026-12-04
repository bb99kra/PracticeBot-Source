/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.megavex.scoreboardlibrary.api.objective;

import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;

public class ObjectiveDisplaySlot$PlayerList
implements ObjectiveDisplaySlot {
    private static final ObjectiveDisplaySlot$PlayerList INSTANCE = new ObjectiveDisplaySlot$PlayerList();

    private ObjectiveDisplaySlot$PlayerList() {
    }

    public String toString() {
        return "PlayerList";
    }

    static /* synthetic */ ObjectiveDisplaySlot$PlayerList access$000() {
        return INSTANCE;
    }
}

