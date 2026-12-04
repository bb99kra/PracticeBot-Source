/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.entity.EntityCombustByBlockEvent
 *  org.bukkit.event.entity.EntityCombustEvent
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCCombustEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.block.Block;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityCombustByBlockEvent;
import org.bukkit.event.entity.EntityCombustEvent;

public class NPCCombustByBlockEvent
extends NPCCombustEvent {
    private final EntityCombustByBlockEvent ayL;
    private static final HandlerList ayM = new HandlerList();

    public NPCCombustByBlockEvent(EntityCombustByBlockEvent entityCombustByBlockEvent, NPC nPC) {
        super((EntityCombustEvent)entityCombustByBlockEvent, nPC);
        this.ayL = entityCombustByBlockEvent;
    }

    public Block lb() {
        return this.ayL.getCombuster();
    }

    @Override
    public HandlerList getHandlers() {
        return ayM;
    }

    public static HandlerList getHandlerList() {
        return ayM;
    }
}

