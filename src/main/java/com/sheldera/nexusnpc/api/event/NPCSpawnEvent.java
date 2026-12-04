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
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCSpawnEvent
extends NPCEvent
implements Cancellable {
    private boolean aqm = false;
    private final Location azX;
    private final SpawnReason azY;
    private static final HandlerList azZ = new HandlerList();

    public NPCSpawnEvent(NPC nPC, Location location, SpawnReason spawnReason) {
        super(nPC);
        this.azX = location;
        this.azY = spawnReason;
    }

    public HandlerList getHandlers() {
        return azZ;
    }

    public Location getLocation() {
        return this.azX.clone();
    }

    public SpawnReason lE() {
        return this.azY;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public static HandlerList getHandlerList() {
        return azZ;
    }
}

