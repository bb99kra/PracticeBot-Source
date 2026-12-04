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

public class NPCTraitCommandAttachEvent
extends NPCEvent {
    private final CommandSender aAc;
    private final Class<? extends Trait> aAd;
    private static final HandlerList aAe = new HandlerList();

    public NPCTraitCommandAttachEvent(NPC nPC, Class<? extends Trait> clazz, CommandSender commandSender) {
        super(nPC);
        this.aAd = clazz;
        this.aAc = commandSender;
    }

    public CommandSender lF() {
        return this.aAc;
    }

    public HandlerList getHandlers() {
        return aAe;
    }

    public Class<? extends Trait> lG() {
        return this.aAd;
    }

    public static HandlerList getHandlerList() {
        return aAe;
    }
}

