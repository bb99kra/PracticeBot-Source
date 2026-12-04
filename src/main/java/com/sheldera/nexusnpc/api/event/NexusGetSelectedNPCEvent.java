/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NexusEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class NexusGetSelectedNPCEvent
extends NexusEvent {
    private NPC aAs;
    private final CommandSender aAt;
    private static final HandlerList aAu = new HandlerList();

    public NexusGetSelectedNPCEvent(CommandSender commandSender) {
        this.aAt = commandSender;
    }

    public HandlerList getHandlers() {
        return aAu;
    }

    public NPC lK() {
        return this.aAs;
    }

    public CommandSender lL() {
        return this.aAt;
    }

    public void af(NPC nPC) {
        this.aAs = nPC;
    }

    public static HandlerList getHandlerList() {
        return aAu;
    }
}

