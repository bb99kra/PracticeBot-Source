/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCCommandDispatchEvent
extends NPCEvent
implements Cancellable {
    private boolean aqm;
    private final Player ayR;
    private static final HandlerList ayS = new HandlerList();

    public NPCCommandDispatchEvent(NPC nPC, Player player) {
        super(nPC);
        this.ayR = player;
    }

    public HandlerList getHandlers() {
        return ayS;
    }

    public Player le() {
        return this.ayR;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public static HandlerList getHandlerList() {
        return ayS;
    }
}

