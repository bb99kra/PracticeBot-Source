/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.cart;

public record CartSettingsSnapshot(boolean enabled, int skillLevel, int aggression, int placeSuccessChancePercent, int igniteTimingSuccessChancePercent, boolean useChainCart, boolean usePearls, boolean useGapples, boolean useMeleePressure, boolean useObsidianPlatform, boolean defensiveAwareness, boolean usePreCart, boolean usePreRail, boolean useInstaCart, boolean useCrossbow, boolean usePearlCart, boolean useBlockCart, boolean useLedgeCart, int preCartFrequencyPercent, int preRailFrequencyPercent, int instaCartFrequencyPercent, int crossbowFrequencyPercent, int pearlCartFrequencyPercent, int blockCartFrequencyPercent, int ledgeCartFrequencyPercent, int chainCartFrequencyPercent, int defensiveAwarenessPercent, boolean infiniteInventory, boolean adaptiveMindGames, int humanizationPercent) {
    public CartSettingsSnapshot(boolean bl2, int n2, int n3, int n4, int n5, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8) {
        this(bl2, n2, n3, n4, n5, bl3, bl4, bl5, bl6, bl7, bl8, true, true, true, true, bl4, true, true, 55, 62, 82, 45, 30, 45, 35, 40, 94, true, true, 80);
    }

    public boolean useStacking() {
        return this.useChainCart;
    }

    public boolean avoidEnemyCarts() {
        return this.defensiveAwareness;
    }
}

