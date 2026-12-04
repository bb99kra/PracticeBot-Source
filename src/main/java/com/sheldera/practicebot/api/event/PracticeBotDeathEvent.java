/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.HandlerList
 */
package com.sheldera.practicebot.api.event;

import com.sheldera.practicebot.api.bot.PracticeBotHandle;
import com.sheldera.practicebot.api.event.PracticeBotEvent;
import java.util.UUID;
import org.bukkit.event.HandlerList;

public final class PracticeBotDeathEvent
extends PracticeBotEvent {
    private static final HandlerList HANDLERS = new HandlerList();
    private final UUID killerEntityUuid;

    public PracticeBotDeathEvent(PracticeBotHandle practiceBotHandle, UUID uUID) {
        super(practiceBotHandle);
        this.killerEntityUuid = uUID;
    }

    public UUID getKillerEntityUuid() {
        return this.killerEntityUuid;
    }

    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}

