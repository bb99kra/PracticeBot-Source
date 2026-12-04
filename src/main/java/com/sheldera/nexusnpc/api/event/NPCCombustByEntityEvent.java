/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.entity.EntityCombustByEntityEvent
 *  org.bukkit.event.entity.EntityCombustEvent
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCCombustEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityCombustByEntityEvent;
import org.bukkit.event.entity.EntityCombustEvent;

public class NPCCombustByEntityEvent
extends NPCCombustEvent {
    private final EntityCombustByEntityEvent ayN;
    private static final HandlerList ayO = new HandlerList();

    public NPCCombustByEntityEvent(EntityCombustByEntityEvent entityCombustByEntityEvent, NPC nPC) {
        super((EntityCombustEvent)entityCombustByEntityEvent, nPC);
        this.ayN = entityCombustByEntityEvent;
    }

    public Entity lc() {
        return this.ayN.getCombuster();
    }

    @Override
    public HandlerList getHandlers() {
        return ayO;
    }

    public static HandlerList getHandlerList() {
        return ayO;
    }
}

