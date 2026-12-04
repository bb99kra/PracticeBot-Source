/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.npc;

import com.sheldera.practicebot.x.nL;

public final class NPC$NPCUpdate
extends Enum<NPC$NPCUpdate> {
    public static final /* enum */ NPC$NPCUpdate PACKET;
    private static final /* synthetic */ NPC$NPCUpdate[] $VALUES;
    private static final /* synthetic */ String $e$0;

    public static NPC$NPCUpdate[] values() {
        return (NPC$NPCUpdate[])$VALUES.clone();
    }

    public static NPC$NPCUpdate valueOf(String string) {
        return Enum.valueOf(NPC$NPCUpdate.class, string);
    }

    private static /* synthetic */ NPC$NPCUpdate[] $values() {
        return new NPC$NPCUpdate[]{PACKET};
    }

    static {
        $e$0 = nL.h("f8p9pHpF", 1060553261);
        PACKET = new NPC$NPCUpdate();
        $VALUES = NPC$NPCUpdate.$values();
    }
}

