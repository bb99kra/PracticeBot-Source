/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.block.Block;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCOpenGateEvent
extends NPCEvent
implements Cancellable {
    private final Block azD;
    private boolean aqm;
    private static final HandlerList azE = new HandlerList();

    public NPCOpenGateEvent(NPC nPC, Block block) {
        super(nPC);
        this.azD = block;
    }

    public Block lw() {
        return this.azD;
    }

    public HandlerList getHandlers() {
        return azE;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public static HandlerList getHandlerList() {
        return azE;
    }
}

