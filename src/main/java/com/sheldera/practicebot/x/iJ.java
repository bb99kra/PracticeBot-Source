/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.iI;
import java.util.Objects;
import org.bukkit.event.HandlerList;

public class iJ
extends NPCEvent {
    private final boolean boJ;
    private iI boH;
    public static final HandlerList boK = new HandlerList();

    public iJ(NPC nPC, iI iI2, boolean bl2) {
        super(nPC);
        this.boH = iI2;
        this.boJ = bl2;
    }

    public HandlerList getHandlers() {
        return boK;
    }

    public iI qv() {
        return this.boH;
    }

    public boolean qw() {
        return this.boJ;
    }

    public void a(iI iI2) {
        Objects.requireNonNull(iI2);
        this.boH = iI2;
    }

    public static HandlerList getHandlerList() {
        return boK;
    }
}

