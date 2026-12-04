/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.practicebot.api.event;

import com.sheldera.practicebot.api.bot.PracticeBotHandle;
import com.sheldera.practicebot.api.event.PracticeBotEvent;
import com.sheldera.practicebot.api.event.PracticeBotRemovalReason;
import org.bukkit.event.HandlerList;

public final class PracticeBotDespawnEvent
extends PracticeBotEvent {
    private static final HandlerList HANDLERS = new HandlerList();
    private final PracticeBotRemovalReason reason;

    public PracticeBotDespawnEvent(PracticeBotHandle practiceBotHandle, PracticeBotRemovalReason practiceBotRemovalReason) {
        super(practiceBotHandle);
        this.reason = practiceBotRemovalReason == null ? PracticeBotRemovalReason.UNKNOWN : practiceBotRemovalReason;
    }

    public PracticeBotRemovalReason getReason() {
        return this.reason;
    }

    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}

