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

import com.sheldera.nexusnpc.api.event.CommandSenderCreateNPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class PlayerCreateNPCEvent
extends CommandSenderCreateNPCEvent
implements Cancellable {
    private static final HandlerList aAC = new HandlerList();

    public PlayerCreateNPCEvent(Player player, NPC nPC) {
        super((CommandSender)player, nPC);
    }

    public Player lN() {
        return (Player)super.kW();
    }

    @Override
    public HandlerList getHandlers() {
        return aAC;
    }

    public static HandlerList getHandlerList() {
        return aAC;
    }

    @Override
    public /* synthetic */ CommandSender kW() {
        return this.lN();
    }
}

