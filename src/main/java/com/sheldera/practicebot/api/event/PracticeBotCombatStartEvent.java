/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.practicebot.api.event;

import com.sheldera.practicebot.api.bot.PracticeBotHandle;
import com.sheldera.practicebot.api.bot.PracticeBotTargetSnapshot;
import com.sheldera.practicebot.api.event.PracticeBotEvent;
import org.bukkit.event.HandlerList;

public final class PracticeBotCombatStartEvent
extends PracticeBotEvent {
    private static final HandlerList HANDLERS = new HandlerList();
    private final PracticeBotTargetSnapshot target;

    public PracticeBotCombatStartEvent(PracticeBotHandle practiceBotHandle, PracticeBotTargetSnapshot practiceBotTargetSnapshot) {
        super(practiceBotHandle);
        this.target = practiceBotTargetSnapshot;
    }

    public PracticeBotTargetSnapshot getTarget() {
        return this.target;
    }

    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}

