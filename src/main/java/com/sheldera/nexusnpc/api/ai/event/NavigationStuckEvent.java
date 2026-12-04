/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.ai.event;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.StuckAction;
import com.sheldera.nexusnpc.api.ai.event.NavigationEvent;
import org.bukkit.event.HandlerList;

public class NavigationStuckEvent
extends NavigationEvent {
    private StuckAction apx;
    private static final HandlerList apy = new HandlerList();

    public NavigationStuckEvent(Navigator navigator, StuckAction stuckAction) {
        super(navigator);
        this.apx = stuckAction;
    }

    public StuckAction jo() {
        return this.apx;
    }

    public HandlerList getHandlers() {
        return apy;
    }

    public void b(StuckAction stuckAction) {
        this.apx = stuckAction;
    }

    public static HandlerList getHandlerList() {
        return apy;
    }
}

