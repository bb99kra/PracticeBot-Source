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

public class NPCLinkToPlayerEvent
extends NPCEvent {
    private final Player azm;
    private static final HandlerList azn = new HandlerList();

    public NPCLinkToPlayerEvent(NPC nPC, Player player, boolean bl2) {
        super(nPC, bl2);
        this.azm = player;
    }

    public HandlerList getHandlers() {
        return azn;
    }

    public Player le() {
        return this.azm;
    }

    public static HandlerList getHandlerList() {
        return azn;
    }
}

