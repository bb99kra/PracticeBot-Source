/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.util.Vector;

public class NPCPushEvent
extends NPCEvent
implements Cancellable {
    private boolean aqm;
    private final Vector azG;
    private final Entity azH;
    private static final HandlerList azI = new HandlerList();

    public NPCPushEvent(NPC nPC, Vector vector, Entity entity) {
        super(nPC);
        this.azG = vector;
        this.azH = entity;
    }

    public Vector lx() {
        return this.azG;
    }

    public HandlerList getHandlers() {
        return azI;
    }

    public Entity ly() {
        return this.azH;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public static HandlerList getHandlerList() {
        return azI;
    }
}

