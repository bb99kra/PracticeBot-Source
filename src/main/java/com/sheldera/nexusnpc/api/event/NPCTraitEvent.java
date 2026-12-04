/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;

public abstract class NPCTraitEvent
extends NPCEvent {
    private final Trait aAi;

    protected NPCTraitEvent(NPC nPC, Trait trait) {
        super(nPC);
        this.aAi = trait;
    }

    public Trait lH() {
        return this.aAi;
    }
}

