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

public abstract class NPCClickEvent
extends NPCEvent
implements Cancellable {
    private boolean aqm = false;
    private final Player ayF;
    private static final HandlerList ayG = new HandlerList();

    protected NPCClickEvent(NPC nPC, Player player) {
        super(nPC);
        this.ayF = player;
    }

    public Player kY() {
        return this.ayF;
    }

    public HandlerList getHandlers() {
        return ayG;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public static HandlerList getHandlerList() {
        return ayG;
    }
}

