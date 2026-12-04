/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.PlayerCreateNPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class PlayerCloneNPCEvent
extends PlayerCreateNPCEvent
implements Cancellable {
    private final NPC aAA;
    private static final HandlerList aAB = new HandlerList();

    public PlayerCloneNPCEvent(Player player, NPC nPC, NPC nPC2) {
        super(player, nPC2);
        this.aAA = nPC;
    }

    @Override
    public Player lN() {
        return super.lN();
    }

    @Override
    public HandlerList getHandlers() {
        return aAB;
    }

    public NPC kU() {
        return this.aAA;
    }

    public static HandlerList getHandlerList() {
        return aAB;
    }

    @Override
    public /* synthetic */ CommandSender kW() {
        return this.lN();
    }
}

