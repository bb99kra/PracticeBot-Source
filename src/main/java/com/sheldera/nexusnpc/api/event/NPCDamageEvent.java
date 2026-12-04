/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.entity.EntityDamageEvent
 *  org.bukkit.event.entity.EntityDamageEvent$DamageCause
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityDamageEvent;

public class NPCDamageEvent
extends NPCEvent
implements Cancellable {
    private final EntityDamageEvent aza;
    private static final HandlerList azb = new HandlerList();

    public NPCDamageEvent(NPC nPC, EntityDamageEvent entityDamageEvent) {
        super(nPC);
        this.aza = entityDamageEvent;
    }

    public EntityDamageEvent.DamageCause li() {
        return this.aza.getCause();
    }

    public double lj() {
        return this.aza.getDamage();
    }

    public EntityDamageEvent lk() {
        return this.aza;
    }

    public HandlerList getHandlers() {
        return azb;
    }

    public boolean isCancelled() {
        return this.aza.isCancelled();
    }

    public void setCancelled(boolean bl2) {
        this.aza.setCancelled(bl2);
    }

    public void n(double d2) {
        this.aza.setDamage(d2);
    }

    public void I(int n2) {
        this.aza.setDamage((double)n2);
    }

    public static HandlerList getHandlerList() {
        return azb;
    }
}

