/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.entity.EntityDamageByBlockEvent
 *  org.bukkit.event.entity.EntityDamageEvent
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCDamageEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.block.Block;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityDamageByBlockEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public class NPCDamageByBlockEvent
extends NPCDamageEvent {
    private final Block ayU;
    private static final HandlerList ayV = new HandlerList();

    public NPCDamageByBlockEvent(NPC nPC, EntityDamageByBlockEvent entityDamageByBlockEvent) {
        super(nPC, (EntityDamageEvent)entityDamageByBlockEvent);
        this.ayU = entityDamageByBlockEvent.getDamager();
    }

    public Block lf() {
        return this.ayU;
    }

    @Override
    public HandlerList getHandlers() {
        return ayV;
    }

    public static HandlerList getHandlerList() {
        return ayV;
    }
}

