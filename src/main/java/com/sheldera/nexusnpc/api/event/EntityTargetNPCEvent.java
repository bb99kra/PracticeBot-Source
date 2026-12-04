/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.entity.EntityTargetEvent
 *  org.bukkit.event.entity.EntityTargetEvent$TargetReason
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityTargetEvent;

public class EntityTargetNPCEvent
extends NPCEvent
implements Cancellable {
    private final EntityTargetEvent ayC;
    private static final HandlerList ayD = new HandlerList();

    public EntityTargetNPCEvent(EntityTargetEvent entityTargetEvent, NPC nPC) {
        super(nPC);
        this.ayC = entityTargetEvent;
    }

    public Entity jw() {
        return this.ayC.getEntity();
    }

    public HandlerList getHandlers() {
        return ayD;
    }

    public EntityTargetEvent.TargetReason kX() {
        return this.ayC.getReason();
    }

    public boolean isCancelled() {
        return this.ayC.isCancelled();
    }

    public void setCancelled(boolean bl2) {
        this.ayC.setCancelled(bl2);
    }

    public static HandlerList getHandlerList() {
        return ayD;
    }
}

