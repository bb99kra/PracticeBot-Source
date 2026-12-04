/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.bot;

import com.sheldera.practicebot.api.bot.PracticeBotTargetSnapshot$Kind;
import java.util.UUID;

public record PracticeBotTargetSnapshot(UUID entityUuid, UUID npcUuid, String name, PracticeBotTargetSnapshot$Kind kind) {
}

