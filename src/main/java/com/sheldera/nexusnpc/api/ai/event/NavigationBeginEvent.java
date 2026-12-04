/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.ai.event;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.event.NavigationEvent;
import org.bukkit.event.HandlerList;

public class NavigationBeginEvent
extends NavigationEvent {
    private static final HandlerList apr = new HandlerList();

    public NavigationBeginEvent(Navigator navigator) {
        super(navigator);
    }

    public HandlerList getHandlers() {
        return apr;
    }

    public static HandlerList getHandlerList() {
        return apr;
    }
}

