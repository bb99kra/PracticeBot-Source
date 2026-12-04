/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.ai.event;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.ai.event.NavigationCancelEvent;
import org.bukkit.event.HandlerList;

public class NavigationReplaceEvent
extends NavigationCancelEvent {
    private static final HandlerList apw = new HandlerList();

    public NavigationReplaceEvent(Navigator navigator) {
        super(navigator, CancelReason.REPLACE);
    }

    @Override
    public HandlerList getHandlers() {
        return apw;
    }

    public static HandlerList getHandlerList() {
        return apw;
    }
}

