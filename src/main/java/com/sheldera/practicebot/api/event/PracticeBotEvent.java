/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.Event
 */
package com.sheldera.practicebot.api.event;

import com.sheldera.practicebot.api.bot.PracticeBotHandle;
import java.util.Objects;
import org.bukkit.event.Event;

public abstract class PracticeBotEvent
extends Event {
    private final PracticeBotHandle bot;

    protected PracticeBotEvent(PracticeBotHandle practiceBotHandle) {
        super(false);
        this.bot = Objects.requireNonNull(practiceBotHandle, "bot");
    }

    public PracticeBotHandle getBot() {
        return this.bot;
    }
}

