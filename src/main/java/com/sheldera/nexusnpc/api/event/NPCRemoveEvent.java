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

public class NPCRemoveEvent
extends NPCEvent {
    private static final HandlerList azL = new HandlerList();

    public NPCRemoveEvent(NPC nPC) {
        super(nPC);
    }

    public HandlerList getHandlers() {
        return azL;
    }

    public static HandlerList getHandlerList() {
        return azL;
    }
}

