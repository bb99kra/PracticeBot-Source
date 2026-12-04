/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NexusEvent;
import com.sheldera.practicebot.x.kv;
import com.sheldera.practicebot.x.kx;
import java.util.ListIterator;
import org.bukkit.event.HandlerList;

public class kr
extends NexusEvent {
    private ListIterator<kv> bwo;
    private final kx provider;
    private static HandlerList apr = new HandlerList();

    public kr(kx kx2, ListIterator<kv> listIterator) {
        this.bwo = listIterator;
        this.provider = kx2;
    }

    public HandlerList getHandlers() {
        return apr;
    }

    public ListIterator<kv> si() {
        return this.bwo;
    }

    public kx sj() {
        return this.provider;
    }

    public void a(ListIterator<kv> listIterator) {
        this.bwo = listIterator;
    }

    public static HandlerList getHandlerList() {
        return apr;
    }
}

