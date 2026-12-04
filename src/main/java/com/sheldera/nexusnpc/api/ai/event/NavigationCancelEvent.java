/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.ai.event;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.ai.event.NavigationCompleteEvent;
import org.bukkit.event.HandlerList;

public class NavigationCancelEvent
extends NavigationCompleteEvent {
    private final CancelReason aps;
    private static final HandlerList apt = new HandlerList();

    public NavigationCancelEvent(Navigator navigator, CancelReason cancelReason) {
        super(navigator);
        this.aps = cancelReason;
    }

    public CancelReason getCancelReason() {
        return this.aps;
    }

    @Override
    public HandlerList getHandlers() {
        return apt;
    }

    public static HandlerList getHandlerList() {
        return apt;
    }
}

