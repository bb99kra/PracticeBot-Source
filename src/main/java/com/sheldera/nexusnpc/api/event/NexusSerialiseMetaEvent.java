/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NexusEvent;
import com.sheldera.nexusnpc.api.util.DataKey;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.meta.ItemMeta;

public class NexusSerialiseMetaEvent
extends NexusEvent {
    private final DataKey aAx;
    private final ItemMeta aAy;
    private static final HandlerList aAz = new HandlerList();

    public NexusSerialiseMetaEvent(DataKey dataKey, ItemMeta itemMeta) {
        this.aAx = dataKey;
        this.aAy = itemMeta;
    }

    public HandlerList getHandlers() {
        return aAz;
    }

    public DataKey lJ() {
        return this.aAx;
    }

    public ItemMeta lM() {
        return this.aAy;
    }

    public static HandlerList getHandlerList() {
        return aAz;
    }
}

