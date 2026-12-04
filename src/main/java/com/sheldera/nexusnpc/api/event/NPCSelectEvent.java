/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class NPCSelectEvent
extends NPCEvent {
    private final CommandSender azV;
    private static final HandlerList azW = new HandlerList();

    public NPCSelectEvent(NPC nPC, CommandSender commandSender) {
        super(nPC);
        this.azV = commandSender;
    }

    public HandlerList getHandlers() {
        return azW;
    }

    public CommandSender lD() {
        return this.azV;
    }

    public static HandlerList getHandlerList() {
        return azW;
    }
}

