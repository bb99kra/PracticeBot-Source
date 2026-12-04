/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.Event
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.nexusnpc.api.ai.speech.event;

import com.sheldera.nexusnpc.api.ai.speech.SpeechContext;
import com.sheldera.nexusnpc.api.ai.speech.Talkable;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class SpeechEvent
extends Event
implements Cancellable {
    private boolean aqm = false;
    SpeechContext aqn;
    String message;
    Talkable aqp;
    private static final HandlerList aqq = new HandlerList();

    public SpeechEvent(Talkable talkable, SpeechContext speechContext, String string) {
        this.aqp = talkable;
        this.aqn = speechContext;
        this.message = string;
    }

    public SpeechContext jy() {
        return this.aqn;
    }

    public HandlerList getHandlers() {
        return aqq;
    }

    public String getMessage() {
        return this.message;
    }

    public boolean isCancelled() {
        return this.aqm;
    }

    public void setCancelled(boolean bl2) {
        this.aqm = bl2;
    }

    public void br(String string) {
        this.message = string;
    }

    public static HandlerList getHandlerList() {
        return aqq;
    }
}

