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
import com.sheldera.practicebot.api.event.PracticeBotTargetChangeCause;
import org.bukkit.event.HandlerList;

public final class PracticeBotTargetChangeEvent
extends PracticeBotEvent {
    private static final HandlerList HANDLERS = new HandlerList();
    private final PracticeBotTargetSnapshot previousTarget;
    private final PracticeBotTargetSnapshot newTarget;
    private final PracticeBotTargetChangeCause cause;

    public PracticeBotTargetChangeEvent(PracticeBotHandle practiceBotHandle, PracticeBotTargetSnapshot practiceBotTargetSnapshot, PracticeBotTargetSnapshot practiceBotTargetSnapshot2, PracticeBotTargetChangeCause practiceBotTargetChangeCause) {
        super(practiceBotHandle);
        this.previousTarget = practiceBotTargetSnapshot;
        this.newTarget = practiceBotTargetSnapshot2;
        this.cause = practiceBotTargetChangeCause == null ? PracticeBotTargetChangeCause.UNKNOWN : practiceBotTargetChangeCause;
    }

    public PracticeBotTargetSnapshot getPreviousTarget() {
        return this.previousTarget;
    }

    public PracticeBotTargetSnapshot getNewTarget() {
        return this.newTarget;
    }

    public PracticeBotTargetChangeCause getCause() {
        return this.cause;
    }

    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}

