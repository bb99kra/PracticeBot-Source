/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.practicebot.api.event;

import com.sheldera.practicebot.api.bot.PracticeBotHandle;
import com.sheldera.practicebot.api.event.PracticeBotEvent;
import com.sheldera.practicebot.api.event.PracticeBotTemplateApplyCause;
import com.sheldera.practicebot.api.template.BotTemplateView;
import org.bukkit.event.HandlerList;

public final class PracticeBotTemplateApplyEvent
extends PracticeBotEvent {
    private static final HandlerList HANDLERS = new HandlerList();
    private final BotTemplateView previousTemplate;
    private final BotTemplateView newTemplate;
    private final PracticeBotTemplateApplyCause cause;

    public PracticeBotTemplateApplyEvent(PracticeBotHandle practiceBotHandle, BotTemplateView botTemplateView, BotTemplateView botTemplateView2, PracticeBotTemplateApplyCause practiceBotTemplateApplyCause) {
        super(practiceBotHandle);
        this.previousTemplate = botTemplateView;
        this.newTemplate = botTemplateView2;
        this.cause = practiceBotTemplateApplyCause;
    }

    public BotTemplateView getPreviousTemplate() {
        return this.previousTemplate;
    }

    public BotTemplateView getNewTemplate() {
        return this.newTemplate;
    }

    public PracticeBotTemplateApplyCause getCause() {
        return this.cause;
    }

    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}

