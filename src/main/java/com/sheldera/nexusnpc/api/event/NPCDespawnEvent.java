/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCDespawnEvent
extends NPCEvent
implements Cancellable {
    private boolean aqm;
    private final DespawnReason aze;
    private static final HandlerList azf = new HandlerList();

    public NPCDespawnEvent(NPC nPC, DespawnReason despawnReason) {
        super(nPC);
        this.aze = despawnReason;
    }

    public HandlerList getHandlers() {
        return azf;
    }

    public DespawnReason lo() {
        return this.aze;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public static HandlerList getHandlerList() {
        return azf;
    }
}

