/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.template;

public record BotTemplateView$CpvpView(boolean enabled, String skillLevel, double aggressionWeight, double riskWeight, boolean usePearls, boolean useMace, boolean useGoldenApples, boolean placeObsidian, boolean breakBlocks, boolean strafingEnabled, boolean anchoringMode, double healThreshold, double lowHpCrystalLethalReserve, long pearlCooldownMs) {
    public BotTemplateView$CpvpView(boolean bl2, String string, double d2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, double d3, double d4, long l2) {
        this(bl2, string, d2, 1.5, bl3, bl4, bl5, bl6, bl7, bl8, bl9, d3, d4, l2);
    }

    public BotTemplateView$CpvpView(boolean bl2, String string, double d2, double d3, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, double d4, long l2) {
        this(bl2, string, d2, d3, bl3, bl4, bl5, bl6, false, bl7, false, d4, 0.05, l2);
    }
}

