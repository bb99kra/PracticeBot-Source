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
import com.sheldera.nexusnpc.api.trait.Trait;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;

public class NPCTraitCommandDetachEvent
extends NPCEvent {
    private final CommandSender aAf;
    private final Class<? extends Trait> aAg;
    private static final HandlerList aAh = new HandlerList();

    public NPCTraitCommandDetachEvent(NPC nPC, Class<? extends Trait> clazz, CommandSender commandSender) {
        super(nPC);
        this.aAg = clazz;
        this.aAf = commandSender;
    }

    public CommandSender lF() {
        return this.aAf;
    }

    public HandlerList getHandlers() {
        return aAh;
    }

    public Class<? extends Trait> lG() {
        return this.aAg;
    }

    public static HandlerList getHandlerList() {
        return aAh;
    }
}

