/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCCreateEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class CommandSenderCreateNPCEvent
extends NPCCreateEvent
implements Cancellable {
    private boolean aqm;
    private final CommandSender ayA;
    private String aeY;
    private static final HandlerList ayB = new HandlerList();

    public CommandSenderCreateNPCEvent(CommandSender commandSender, NPC nPC) {
        super(nPC);
        this.ayA = commandSender;
    }

    public String kV() {
        return this.aeY;
    }

    public CommandSender kW() {
        return this.ayA;
    }

    @Override
    public HandlerList getHandlers() {
        return ayB;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public void h1(String string) {
        this.aeY = string;
    }

    public static HandlerList getHandlerList() {
        return ayB;
    }
}

