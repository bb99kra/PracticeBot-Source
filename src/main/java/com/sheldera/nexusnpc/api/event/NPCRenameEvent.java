/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.HandlerList;

public class NPCRenameEvent
extends NPCEvent {
    private String azN;
    private final String azO;
    private static final HandlerList azP = new HandlerList();

    public NPCRenameEvent(NPC nPC, String string, String string2) {
        super(nPC);
        this.azO = string;
        this.i0(string2);
    }

    public HandlerList getHandlers() {
        return azP;
    }

    public String lA() {
        return this.azN;
    }

    public String lB() {
        return this.azO;
    }

    public void i0(String string) {
        this.azN = string;
    }

    public static HandlerList getHandlerList() {
        return azP;
    }
}

