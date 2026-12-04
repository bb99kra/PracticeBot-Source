/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.practicebot.api.event;

import com.sheldera.practicebot.api.bot.PracticeBotHandle;
import com.sheldera.practicebot.api.event.PracticeBotEvent;
import org.bukkit.event.HandlerList;

public final class PracticeBotSpawnEvent
extends PracticeBotEvent {
    private static final HandlerList HANDLERS = new HandlerList();

    public PracticeBotSpawnEvent(PracticeBotHandle practiceBotHandle) {
        super(practiceBotHandle);
    }

    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}

