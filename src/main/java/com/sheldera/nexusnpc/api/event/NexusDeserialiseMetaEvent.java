/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.Event
 *  org.bukkit.event.HandlerList
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.util.DataKey;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

public class NexusDeserialiseMetaEvent
extends Event {
    private final ItemStack aAo;
    private final DataKey aAp;
    private static final HandlerList aAq = new HandlerList();

    public NexusDeserialiseMetaEvent(DataKey dataKey, ItemStack itemStack) {
        this.aAp = dataKey;
        this.aAo = itemStack;
    }

    public HandlerList getHandlers() {
        return aAq;
    }

    public ItemStack getItemStack() {
        return this.aAo;
    }

    public DataKey lJ() {
        return this.aAp;
    }

    public static HandlerList getHandlerList() {
        return aAq;
    }
}

