/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.vehicle.VehicleDamageEvent
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.vehicle.VehicleDamageEvent;

public class NPCVehicleDamageEvent
extends NPCEvent
implements Cancellable {
    private final Entity aAl;
    private final VehicleDamageEvent aAm;
    private static final HandlerList aAn = new HandlerList();

    public NPCVehicleDamageEvent(NPC nPC, VehicleDamageEvent vehicleDamageEvent) {
        super(nPC);
        this.aAm = vehicleDamageEvent;
        this.aAl = vehicleDamageEvent.getAttacker();
    }

    public Entity lg() {
        return this.aAl;
    }

    public VehicleDamageEvent lI() {
        return this.aAm;
    }

    public HandlerList getHandlers() {
        return aAn;
    }

    public boolean isCancelled() {
        return this.aAm.isCancelled();
    }

    public void setCancelled(boolean bl2) {
        this.aAm.setCancelled(bl2);
    }

    public static HandlerList getHandlerList() {
        return aAn;
    }
}

