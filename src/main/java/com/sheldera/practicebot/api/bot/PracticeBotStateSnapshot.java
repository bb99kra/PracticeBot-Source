/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.bot;

import com.sheldera.practicebot.api.PracticeBotType;
import com.sheldera.practicebot.api.bot.PracticeBotLocationSnapshot;
import com.sheldera.practicebot.api.bot.PracticeBotTargetSnapshot;
import java.util.Optional;
import java.util.UUID;

public record PracticeBotStateSnapshot(UUID npcUuid, UUID entityUuid, String name, PracticeBotType botType, boolean spawned, boolean alive, boolean inCombat, boolean pvpEnabled, boolean cpvpEnabled, boolean anchoringMode, boolean blockBreaking, boolean frozen, boolean templateControlled, boolean autoTargetingEnabled, boolean autoTargetBotsOnly, UUID ownerUuid, String templateKey, PracticeBotLocationSnapshot location, PracticeBotTargetSnapshot target) {
    public PracticeBotStateSnapshot(UUID uUID, UUID uUID2, String string, PracticeBotType practiceBotType, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, UUID uUID3, String string2, PracticeBotLocationSnapshot practiceBotLocationSnapshot, PracticeBotTargetSnapshot practiceBotTargetSnapshot) {
        this(uUID, uUID2, string, practiceBotType, bl2, bl3, bl4, bl5, bl6, false, false, bl7, bl8, bl9, bl10, uUID3, string2, practiceBotLocationSnapshot, practiceBotTargetSnapshot);
    }

    public Optional<UUID> entityUuidOptional() {
        return Optional.ofNullable(this.entityUuid);
    }

    public Optional<UUID> ownerUuidOptional() {
        return Optional.ofNullable(this.ownerUuid);
    }

    public Optional<String> templateKeyOptional() {
        return Optional.ofNullable(this.templateKey);
    }

    public Optional<PracticeBotLocationSnapshot> locationOptional() {
        return Optional.ofNullable(this.location);
    }

    public Optional<PracticeBotTargetSnapshot> targetOptional() {
        return Optional.ofNullable(this.target);
    }
}

