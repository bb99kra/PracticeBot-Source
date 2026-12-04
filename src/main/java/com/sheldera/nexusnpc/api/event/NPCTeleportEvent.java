/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCTeleportEvent
extends NPCEvent
implements Cancellable {
    private boolean aqm;
    private final Location aAa;
    private static final HandlerList aAb = new HandlerList();

    public NPCTeleportEvent(NPC nPC, Location location) {
        super(nPC);
        this.aAa = location;
    }

    public Location lt() {
        return this.azg.nr();
    }

    public HandlerList getHandlers() {
        return aAb;
    }

    public Location lu() {
        return this.aAa;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public static HandlerList getHandlerList() {
        return aAb;
    }
}

