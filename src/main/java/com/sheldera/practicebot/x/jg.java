/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.jc;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class jg
extends Event {
    private final jc bri;
    private final Player brj;
    private final ja brk;
    static final HandlerList brl = new HandlerList();

    public jg(Player player, ja ja2, jc jc2) {
        this.brj = player;
        this.brk = ja2;
        this.bri = jc2;
    }

    public HandlerList getHandlers() {
        return brl;
    }

    public jc qY() {
        return this.bri;
    }

    public Player le() {
        return this.brj;
    }

    public ja qZ() {
        return this.brk;
    }

    public static HandlerList getHandlerList() {
        return brl;
    }
}

