/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCPistonPushEvent
extends NPCEvent
implements Cancellable {
    private boolean aqm;
    private static final HandlerList azF = new HandlerList();

    public NPCPistonPushEvent(NPC nPC) {
        super(nPC);
    }

    public HandlerList getHandlers() {
        return azF;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public static HandlerList getHandlerList() {
        return azF;
    }
}

