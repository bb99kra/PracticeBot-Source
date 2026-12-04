/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.entity.EntityCombustEvent
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityCombustEvent;

public class NPCCombustEvent
extends NPCEvent
implements Cancellable {
    private boolean aqm;
    private final EntityCombustEvent ayP;
    private static final HandlerList ayQ = new HandlerList();

    public NPCCombustEvent(EntityCombustEvent entityCombustEvent, NPC nPC) {
        super(nPC);
        this.ayP = entityCombustEvent;
    }

    public EntityCombustEvent ld() {
        return this.ayP;
    }

    public HandlerList getHandlers() {
        return ayQ;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public static HandlerList getHandlerList() {
        return ayQ;
    }
}

