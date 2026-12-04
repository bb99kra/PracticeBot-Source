/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class NPCUnlinkFromPlayerEvent
extends NPCEvent {
    private final Player aAj;
    private static final HandlerList aAk = new HandlerList();

    public NPCUnlinkFromPlayerEvent(NPC nPC, Player player) {
        super(nPC);
        this.aAj = player;
    }

    public HandlerList getHandlers() {
        return aAk;
    }

    public Player le() {
        return this.aAj;
    }

    public static HandlerList getHandlerList() {
        return aAk;
    }
}

