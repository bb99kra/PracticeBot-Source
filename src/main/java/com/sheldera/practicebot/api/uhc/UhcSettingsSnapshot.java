/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.uhc;

public record UhcSettingsSnapshot(boolean enabled, int skillLevel, int aggression, int bowAccuracyPercent, boolean useBow, boolean useCrossbow, boolean useLava, boolean useWater, boolean useWebs, boolean useGapples, boolean useAxeDisable, boolean useShieldStun, int webTrapFrequencyPercent, int webLavaComboFrequencyPercent, int fullBoxFrequencyPercent, int meleeAccuracyPercent, int rangedFrequencyPercent, boolean adaptiveMindGames, boolean useShieldDefense, boolean infiniteInventory, boolean rageEnabled) {
    public UhcSettingsSnapshot {
        n7 = 0;
    }

    public UhcSettingsSnapshot(boolean bl2, int n2, int n3, int n4, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10) {
        this(bl2, n2, n3, n4, bl3, bl4, bl5, bl6, bl7, bl8, bl9, bl10, 85, 90, 0, 94, 60, true, true, true, true);
    }

    public UhcSettingsSnapshot(boolean bl2, int n2, int n3, int n4, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, int n5, int n6, int n7, int n8, boolean bl11, boolean bl12) {
        this(bl2, n2, n3, n4, bl3, bl4, bl5, bl6, bl7, bl8, bl9, bl10, n5, n6, n7, 94, n8, bl11, bl12, true, true);
    }

    public UhcSettingsSnapshot(boolean bl2, int n2, int n3, int n4, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, int n5, int n6, int n7, int n8, int n9, boolean bl11, boolean bl12) {
        this(bl2, n2, n3, n4, bl3, bl4, bl5, bl6, bl7, bl8, bl9, bl10, n5, n6, n7, n8, n9, bl11, bl12, true, true);
    }

    public UhcSettingsSnapshot(boolean bl2, int n2, int n3, int n4, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, int n5, int n6, int n7, int n8, int n9, boolean bl11, boolean bl12, boolean bl13) {
        this(bl2, n2, n3, n4, bl3, bl4, bl5, bl6, bl7, bl8, bl9, bl10, n5, n6, n7, n8, n9, bl11, bl12, bl13, true);
    }

    public int rangedAccuracyPercent() {
        return this.bowAccuracyPercent;
    }
}

