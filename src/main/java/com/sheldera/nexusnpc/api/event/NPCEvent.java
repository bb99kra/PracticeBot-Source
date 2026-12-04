/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NexusEvent;
import com.sheldera.nexusnpc.api.npc.NPC;

public abstract class NPCEvent
extends NexusEvent {
    final NPC azg;

    public NPCEvent(NPC nPC) {
        this.azg = nPC;
    }

    protected NPCEvent(NPC nPC, boolean bl2) {
        super(bl2);
        this.azg = nPC;
    }

    public NPC getNPC() {
        return this.azg;
    }
}

