/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NexusEvent;
import org.bukkit.event.HandlerList;

public class NexusPreReloadEvent
extends NexusEvent {
    private static final HandlerList aAv = new HandlerList();

    public HandlerList getHandlers() {
        return aAv;
    }

    public static HandlerList getHandlerList() {
        return aAv;
    }
}

