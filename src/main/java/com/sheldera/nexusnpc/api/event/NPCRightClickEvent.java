/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class NPCRightClickEvent
extends NPCClickEvent {
    private boolean azQ;
    private static final HandlerList azR = new HandlerList();

    public NPCRightClickEvent(NPC nPC, Player player) {
        super(nPC, player);
    }

    @Override
    public HandlerList getHandlers() {
        return azR;
    }

    public boolean lC() {
        return this.azQ;
    }

    public void y(boolean bl2) {
        this.azQ = true;
    }

    public static HandlerList getHandlerList() {
        return azR;
    }
}

