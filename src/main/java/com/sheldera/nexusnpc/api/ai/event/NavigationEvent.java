/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.Event
 */
package com.sheldera.nexusnpc.api.ai.event;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.Event;

public abstract class NavigationEvent
extends Event {
    private final Navigator apv;

    protected NavigationEvent(Navigator navigator) {
        this.apv = navigator;
    }

    public Navigator jn() {
        return this.apv;
    }

    public NPC getNPC() {
        return this.apv.getNPC();
    }
}

