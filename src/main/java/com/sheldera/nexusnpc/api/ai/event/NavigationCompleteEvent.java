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

public class NavigationCompleteEvent
extends NavigationEvent {
    private static final HandlerList apu = new HandlerList();

    public NavigationCompleteEvent(Navigator navigator) {
        super(navigator);
    }

    public HandlerList getHandlers() {
        return apu;
    }

    public static HandlerList getHandlerList() {
        return apu;
    }
}

