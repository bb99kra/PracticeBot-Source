/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.CommandSenderCreateNPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class CommandSenderCloneNPCEvent
extends CommandSenderCreateNPCEvent {
    private final NPC ayy;
    private static final HandlerList ayz = new HandlerList();

    public CommandSenderCloneNPCEvent(CommandSender commandSender, NPC nPC, NPC nPC2) {
        super(commandSender, nPC2);
        this.ayy = nPC;
    }

    @Override
    public HandlerList getHandlers() {
        return ayz;
    }

    public NPC kU() {
        return this.ayy;
    }

    public static HandlerList getHandlerList() {
        return ayz;
    }
}

