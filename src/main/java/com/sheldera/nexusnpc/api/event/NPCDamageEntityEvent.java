/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.entity.EntityDamageByEntityEvent
 *  org.bukkit.event.entity.EntityDamageEvent
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCDamageEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public class NPCDamageEntityEvent
extends NPCDamageEvent {
    private final Entity ayY;
    private static final HandlerList ayZ = new HandlerList();

    public NPCDamageEntityEvent(NPC nPC, EntityDamageByEntityEvent entityDamageByEntityEvent) {
        super(nPC, (EntityDamageEvent)entityDamageByEntityEvent);
        this.ayY = entityDamageByEntityEvent.getEntity();
    }

    public Entity lh() {
        return this.ayY;
    }

    @Override
    public HandlerList getHandlers() {
        return ayZ;
    }

    public static HandlerList getHandlerList() {
        return ayZ;
    }
}

