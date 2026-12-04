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

public class NPCLookCloseChangeTargetEvent
extends NPCEvent {
    private Player azo;
    private final Player azp;
    private static final HandlerList azq = new HandlerList();

    public NPCLookCloseChangeTargetEvent(NPC nPC, Player player, Player player2) {
        super(nPC);
        this.azp = player;
        this.azo = player2;
    }

    public HandlerList getHandlers() {
        return azq;
    }

    public Player lr() {
        return this.azo;
    }

    public Player ls() {
        return this.azp;
    }

    public void n(Player player) {
        this.azo = player;
    }

    public static HandlerList getHandlerList() {
        return azq;
    }
}

