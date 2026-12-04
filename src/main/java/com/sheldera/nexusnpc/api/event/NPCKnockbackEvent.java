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

public class NPCKnockbackEvent
extends NPCEvent
implements Cancellable {
    private boolean aqm;
    private final Entity azh;
    private final double azi;
    private final Vector azj;
    private static final HandlerList azk = new HandlerList();

    public NPCKnockbackEvent(NPC nPC, double d2, Vector vector, Entity entity) {
        super(nPC);
        this.azh = entity;
        this.azi = d2;
        this.azj = vector;
    }

    public HandlerList getHandlers() {
        return azk;
    }

    public Vector lp() {
        return this.azj;
    }

    public Entity lq() {
        return this.azh;
    }

    public double getStrength() {
        return this.azi;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public static HandlerList getHandlerList() {
        return azk;
    }
}

