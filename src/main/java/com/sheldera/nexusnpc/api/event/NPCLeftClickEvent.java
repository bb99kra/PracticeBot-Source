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

public class NPCLeftClickEvent
extends NPCClickEvent {
    private static final HandlerList azl = new HandlerList();

    public NPCLeftClickEvent(NPC nPC, Player player) {
        super(nPC, player);
    }

    @Override
    public HandlerList getHandlers() {
        return azl;
    }

    public static HandlerList getHandlerList() {
        return azl;
    }
}

