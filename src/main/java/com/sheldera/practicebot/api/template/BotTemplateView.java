/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.template;

import com.sheldera.practicebot.api.PracticeBotType;
import com.sheldera.practicebot.api.template.BotTemplateView$BehaviorView;
import com.sheldera.practicebot.api.template.BotTemplateView$CombatView;
import com.sheldera.practicebot.api.template.BotTemplateView$CpvpView;
import com.sheldera.practicebot.api.template.BotTemplateView$DeathMode;
import com.sheldera.practicebot.api.template.BotTemplateView$InventoryView;
import com.sheldera.practicebot.api.template.BotTemplateView$KillMode;
import com.sheldera.practicebot.api.template.BotTemplateView$SkinView;
import com.sheldera.practicebot.api.template.BotTemplateView$TargetBindingMode;

public record BotTemplateView(String key, String name, String displayName, PracticeBotType botType, BotTemplateView$TargetBindingMode targetBindingMode, BotTemplateView$DeathMode deathMode, BotTemplateView$KillMode killMode, long respawnDelayTicks, long warmupTicks, BotTemplateView$BehaviorView behavior, BotTemplateView$CombatView combat, BotTemplateView$InventoryView inventory, BotTemplateView$CpvpView cpvp, BotTemplateView$SkinView skin) {
}

