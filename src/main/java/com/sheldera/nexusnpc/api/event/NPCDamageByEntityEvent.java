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

public class NPCDamageByEntityEvent
extends NPCDamageEvent {
    private final Entity ayW;
    private static final HandlerList ayX = new HandlerList();

    public NPCDamageByEntityEvent(NPC nPC, EntityDamageByEntityEvent entityDamageByEntityEvent) {
        super(nPC, (EntityDamageEvent)entityDamageByEntityEvent);
        this.ayW = entityDamageByEntityEvent.getDamager();
    }

    public Entity lg() {
        return this.ayW;
    }

    @Override
    public HandlerList getHandlers() {
        return ayX;
    }

    public static HandlerList getHandlerList() {
        return ayX;
    }
}

