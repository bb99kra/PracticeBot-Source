/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCCloneEvent
extends NPCEvent {
    private final NPC ayH;
    private static final HandlerList ayI = new HandlerList();

    public NPCCloneEvent(NPC nPC, NPC nPC2) {
        super(nPC);
        this.ayH = nPC2;
    }

    public NPC kZ() {
        return this.ayH;
    }

    public HandlerList getHandlers() {
        return ayI;
    }

    public static HandlerList getHandlerList() {
        return ayI;
    }
}

