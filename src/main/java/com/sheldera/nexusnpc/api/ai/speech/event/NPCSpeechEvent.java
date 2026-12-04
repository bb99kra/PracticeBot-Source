/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.ai.speech.event;

import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCSpeechEvent
extends NPCEvent
implements Cancellable {
    private boolean aqm = false;
    private final SpeechContext aqn;
    private static final HandlerList aqo = new HandlerList();

    public NPCSpeechEvent(NPC nPC, SpeechContext speechContext) {
        super(nPC);
        this.aqn = speechContext;
    }

    public SpeechContext jy() {
        return this.aqn;
    }

    public HandlerList getHandlers() {
        return aqo;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public static HandlerList getHandlerList() {
        return aqo;
    }
}

