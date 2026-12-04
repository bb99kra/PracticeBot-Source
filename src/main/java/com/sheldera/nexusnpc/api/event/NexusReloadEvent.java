/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NexusEvent;
import org.bukkit.event.HandlerList;

public class NexusReloadEvent
extends NexusEvent {
    private static final HandlerList aAw = new HandlerList();

    public HandlerList getHandlers() {
        return aAw;
    }

    public static HandlerList getHandlerList() {
        return aAw;
    }
}

