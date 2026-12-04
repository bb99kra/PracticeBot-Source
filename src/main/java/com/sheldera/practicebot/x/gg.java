/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.kS;
import org.bukkit.Location;
import org.bukkit.event.HandlerList;

public class gg
extends NPCEvent {
    private final kS aRr;
    private static HandlerList apr = new HandlerList();

    public gg(NPC nPC, kS kS2) {
        super(nPC);
        this.aRr = kS2;
    }

    public gg(NPC nPC, Location location) {
        this(nPC, new kS(location));
    }

    public HandlerList getHandlers() {
        return apr;
    }

    public kS oX() {
        return this.aRr;
    }

    public static HandlerList getHandlerList() {
        return apr;
    }
}

