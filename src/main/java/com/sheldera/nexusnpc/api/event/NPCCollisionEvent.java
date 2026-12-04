/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.HandlerList;

public class NPCCollisionEvent
extends NPCEvent {
    private final Entity ayJ;
    private static final HandlerList ayK = new HandlerList();

    public NPCCollisionEvent(NPC nPC, Entity entity) {
        super(nPC);
        this.ayJ = entity;
    }

    public Entity la() {
        return this.ayJ;
    }

    public HandlerList getHandlers() {
        return ayK;
    }

    public static HandlerList getHandlerList() {
        return ayK;
    }
}

