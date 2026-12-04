/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCRemoveEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class NPCRemoveByCommandSenderEvent
extends NPCRemoveEvent {
    private final CommandSender azJ;
    private static final HandlerList azK = new HandlerList();

    public NPCRemoveByCommandSenderEvent(NPC nPC, CommandSender commandSender) {
        super(nPC);
        this.azJ = commandSender;
    }

    @Override
    public HandlerList getHandlers() {
        return azK;
    }

    public CommandSender lz() {
        return this.azJ;
    }

    public static HandlerList getHandlerList() {
        return azK;
    }
}

