/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCTraitEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import org.bukkit.event.HandlerList;

public class NPCAddTraitEvent
extends NPCTraitEvent {
    private static final HandlerList ayE = new HandlerList();

    public NPCAddTraitEvent(NPC nPC, Trait trait) {
        super(nPC, trait);
    }

    public HandlerList getHandlers() {
        return ayE;
    }

    public static HandlerList getHandlerList() {
        return ayE;
    }
}

