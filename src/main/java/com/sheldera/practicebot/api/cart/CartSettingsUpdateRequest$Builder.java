/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.cart;

import com.sheldera.practicebot.api.cart.CartSettingsUpdateRequest;

public final class CartSettingsUpdateRequest$Builder {
    Boolean enabled;
    Integer skillLevel;
    Integer aggression;
    Integer placeSuccessChancePercent;
    Integer igniteTimingSuccessChancePercent;
    Boolean useChainCart;
    Boolean usePearls;
    Boolean useGapples;
    Boolean useMeleePressure;
    Boolean useObsidianPlatform;
    Boolean defensiveAwareness;
    Boolean usePreCart;
    Boolean usePreRail;
    Boolean useInstaCart;
    Boolean useCrossbow;
    Boolean usePearlCart;
    Boolean useBlockCart;
    Boolean useLedgeCart;
    Integer preCartFrequencyPercent;
    Integer preRailFrequencyPercent;
    Integer instaCartFrequencyPercent;
    Integer crossbowFrequencyPercent;
    Integer pearlCartFrequencyPercent;
    Integer blockCartFrequencyPercent;
    Integer ledgeCartFrequencyPercent;
    Integer chainCartFrequencyPercent;
    Integer defensiveAwarenessPercent;
    Boolean infiniteInventory;
    Boolean adaptiveMindGames;
    Integer humanizationPercent;

    CartSettingsUpdateRequest$Builder() {
    }

    public CartSettingsUpdateRequest$Builder enabled(boolean bl2) {
        this.enabled = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder skillLevel(int n2) {
        this.skillLevel = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder aggression(int n2) {
        this.aggression = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder placeSuccessChancePercent(int n2) {
        this.placeSuccessChancePercent = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder igniteTimingSuccessChancePercent(int n2) {
        this.igniteTimingSuccessChancePercent = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder useChainCart(boolean bl2) {
        this.useChainCart = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder useStacking(boolean bl2) {
        return this.useChainCart(bl2);
    }

    public CartSettingsUpdateRequest$Builder usePearls(boolean bl2) {
        this.usePearls = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder useGapples(boolean bl2) {
        this.useGapples = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder useMeleePressure(boolean bl2) {
        this.useMeleePressure = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder useObsidianPlatform(boolean bl2) {
        this.useObsidianPlatform = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder defensiveAwareness(boolean bl2) {
        this.defensiveAwareness = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder avoidEnemyCarts(boolean bl2) {
        return this.defensiveAwareness(bl2);
    }

    public CartSettingsUpdateRequest$Builder usePreCart(boolean bl2) {
        this.usePreCart = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder usePreRail(boolean bl2) {
        this.usePreRail = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder useInstaCart(boolean bl2) {
        this.useInstaCart = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder useCrossbow(boolean bl2) {
        this.useCrossbow = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder usePearlCart(boolean bl2) {
        this.usePearlCart = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder useBlockCart(boolean bl2) {
        this.useBlockCart = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder useLedgeCart(boolean bl2) {
        this.useLedgeCart = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder preCartFrequencyPercent(int n2) {
        this.preCartFrequencyPercent = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder preRailFrequencyPercent(int n2) {
        this.preRailFrequencyPercent = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder instaCartFrequencyPercent(int n2) {
        this.instaCartFrequencyPercent = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder crossbowFrequencyPercent(int n2) {
        this.crossbowFrequencyPercent = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder pearlCartFrequencyPercent(int n2) {
        this.pearlCartFrequencyPercent = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder blockCartFrequencyPercent(int n2) {
        this.blockCartFrequencyPercent = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder ledgeCartFrequencyPercent(int n2) {
        this.ledgeCartFrequencyPercent = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder chainCartFrequencyPercent(int n2) {
        this.chainCartFrequencyPercent = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder defensiveAwarenessPercent(int n2) {
        this.defensiveAwarenessPercent = n2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder infiniteInventory(boolean bl2) {
        this.infiniteInventory = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder adaptiveMindGames(boolean bl2) {
        this.adaptiveMindGames = bl2;
        return this;
    }

    public CartSettingsUpdateRequest$Builder humanizationPercent(int n2) {
        this.humanizationPercent = n2;
        return this;
    }

    public CartSettingsUpdateRequest build() {
        return new CartSettingsUpdateRequest(this);
    }
}

