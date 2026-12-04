/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.cart;

import com.sheldera.practicebot.api.cart.CartSettingsUpdateRequest$Builder;
import java.util.Optional;
import java.util.OptionalInt;

public final class CartSettingsUpdateRequest {
    private final Boolean enabled;
    private final Integer skillLevel;
    private final Integer aggression;
    private final Integer placeSuccessChancePercent;
    private final Integer igniteTimingSuccessChancePercent;
    private final Boolean useChainCart;
    private final Boolean usePearls;
    private final Boolean useGapples;
    private final Boolean useMeleePressure;
    private final Boolean useObsidianPlatform;
    private final Boolean defensiveAwareness;
    private final Boolean usePreCart;
    private final Boolean usePreRail;
    private final Boolean useInstaCart;
    private final Boolean useCrossbow;
    private final Boolean usePearlCart;
    private final Boolean useBlockCart;
    private final Boolean useLedgeCart;
    private final Integer preCartFrequencyPercent;
    private final Integer preRailFrequencyPercent;
    private final Integer instaCartFrequencyPercent;
    private final Integer crossbowFrequencyPercent;
    private final Integer pearlCartFrequencyPercent;
    private final Integer blockCartFrequencyPercent;
    private final Integer ledgeCartFrequencyPercent;
    private final Integer chainCartFrequencyPercent;
    private final Integer defensiveAwarenessPercent;
    private final Boolean infiniteInventory;
    private final Boolean adaptiveMindGames;
    private final Integer humanizationPercent;

    CartSettingsUpdateRequest(CartSettingsUpdateRequest$Builder cartSettingsUpdateRequest$Builder) {
        this.enabled = cartSettingsUpdateRequest$Builder.enabled;
        this.skillLevel = CartSettingsUpdateRequest.range("skillLevel", cartSettingsUpdateRequest$Builder.skillLevel, 0, 3);
        this.aggression = CartSettingsUpdateRequest.range("aggression", cartSettingsUpdateRequest$Builder.aggression, 0, 3);
        this.placeSuccessChancePercent = CartSettingsUpdateRequest.percent("placeSuccessChancePercent", cartSettingsUpdateRequest$Builder.placeSuccessChancePercent);
        this.igniteTimingSuccessChancePercent = CartSettingsUpdateRequest.percent("igniteTimingSuccessChancePercent", cartSettingsUpdateRequest$Builder.igniteTimingSuccessChancePercent);
        this.useChainCart = cartSettingsUpdateRequest$Builder.useChainCart;
        this.usePearls = cartSettingsUpdateRequest$Builder.usePearls;
        this.useGapples = cartSettingsUpdateRequest$Builder.useGapples;
        this.useMeleePressure = cartSettingsUpdateRequest$Builder.useMeleePressure;
        this.useObsidianPlatform = cartSettingsUpdateRequest$Builder.useObsidianPlatform;
        this.defensiveAwareness = cartSettingsUpdateRequest$Builder.defensiveAwareness;
        this.usePreCart = cartSettingsUpdateRequest$Builder.usePreCart;
        this.usePreRail = cartSettingsUpdateRequest$Builder.usePreRail;
        this.useInstaCart = cartSettingsUpdateRequest$Builder.useInstaCart;
        this.useCrossbow = cartSettingsUpdateRequest$Builder.useCrossbow;
        this.usePearlCart = cartSettingsUpdateRequest$Builder.usePearlCart;
        this.useBlockCart = cartSettingsUpdateRequest$Builder.useBlockCart;
        this.useLedgeCart = cartSettingsUpdateRequest$Builder.useLedgeCart;
        this.preCartFrequencyPercent = CartSettingsUpdateRequest.percent("preCartFrequencyPercent", cartSettingsUpdateRequest$Builder.preCartFrequencyPercent);
        this.preRailFrequencyPercent = CartSettingsUpdateRequest.percent("preRailFrequencyPercent", cartSettingsUpdateRequest$Builder.preRailFrequencyPercent);
        this.instaCartFrequencyPercent = CartSettingsUpdateRequest.percent("instaCartFrequencyPercent", cartSettingsUpdateRequest$Builder.instaCartFrequencyPercent);
        this.crossbowFrequencyPercent = CartSettingsUpdateRequest.percent("crossbowFrequencyPercent", cartSettingsUpdateRequest$Builder.crossbowFrequencyPercent);
        this.pearlCartFrequencyPercent = CartSettingsUpdateRequest.percent("pearlCartFrequencyPercent", cartSettingsUpdateRequest$Builder.pearlCartFrequencyPercent);
        this.blockCartFrequencyPercent = CartSettingsUpdateRequest.percent("blockCartFrequencyPercent", cartSettingsUpdateRequest$Builder.blockCartFrequencyPercent);
        this.ledgeCartFrequencyPercent = CartSettingsUpdateRequest.percent("ledgeCartFrequencyPercent", cartSettingsUpdateRequest$Builder.ledgeCartFrequencyPercent);
        this.chainCartFrequencyPercent = CartSettingsUpdateRequest.percent("chainCartFrequencyPercent", cartSettingsUpdateRequest$Builder.chainCartFrequencyPercent);
        this.defensiveAwarenessPercent = CartSettingsUpdateRequest.percent("defensiveAwarenessPercent", cartSettingsUpdateRequest$Builder.defensiveAwarenessPercent);
        this.infiniteInventory = cartSettingsUpdateRequest$Builder.infiniteInventory;
        this.adaptiveMindGames = cartSettingsUpdateRequest$Builder.adaptiveMindGames;
        this.humanizationPercent = CartSettingsUpdateRequest.percent("humanizationPercent", cartSettingsUpdateRequest$Builder.humanizationPercent);
    }

    public static CartSettingsUpdateRequest$Builder builder() {
        return new CartSettingsUpdateRequest$Builder();
    }

    public Optional<Boolean> enabledOptional() {
        return Optional.ofNullable(this.enabled);
    }

    public OptionalInt skillLevelOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.skillLevel);
    }

    public OptionalInt aggressionOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.aggression);
    }

    public OptionalInt placeSuccessChancePercentOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.placeSuccessChancePercent);
    }

    public OptionalInt igniteTimingSuccessChancePercentOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.igniteTimingSuccessChancePercent);
    }

    public Optional<Boolean> useChainCartOptional() {
        return Optional.ofNullable(this.useChainCart);
    }

    public Optional<Boolean> useStackingOptional() {
        return this.useChainCartOptional();
    }

    public Optional<Boolean> usePearlsOptional() {
        return Optional.ofNullable(this.usePearls);
    }

    public Optional<Boolean> useGapplesOptional() {
        return Optional.ofNullable(this.useGapples);
    }

    public Optional<Boolean> useMeleePressureOptional() {
        return Optional.ofNullable(this.useMeleePressure);
    }

    public Optional<Boolean> useObsidianPlatformOptional() {
        return Optional.ofNullable(this.useObsidianPlatform);
    }

    public Optional<Boolean> defensiveAwarenessOptional() {
        return Optional.ofNullable(this.defensiveAwareness);
    }

    public Optional<Boolean> avoidEnemyCartsOptional() {
        return this.defensiveAwarenessOptional();
    }

    public Optional<Boolean> usePreCartOptional() {
        return Optional.ofNullable(this.usePreCart);
    }

    public Optional<Boolean> usePreRailOptional() {
        return Optional.ofNullable(this.usePreRail);
    }

    public Optional<Boolean> useInstaCartOptional() {
        return Optional.ofNullable(this.useInstaCart);
    }

    public Optional<Boolean> useCrossbowOptional() {
        return Optional.ofNullable(this.useCrossbow);
    }

    public Optional<Boolean> usePearlCartOptional() {
        return Optional.ofNullable(this.usePearlCart);
    }

    public Optional<Boolean> useBlockCartOptional() {
        return Optional.ofNullable(this.useBlockCart);
    }

    public Optional<Boolean> useLedgeCartOptional() {
        return Optional.ofNullable(this.useLedgeCart);
    }

    public OptionalInt preCartFrequencyPercentOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.preCartFrequencyPercent);
    }

    public OptionalInt preRailFrequencyPercentOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.preRailFrequencyPercent);
    }

    public OptionalInt instaCartFrequencyPercentOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.instaCartFrequencyPercent);
    }

    public OptionalInt crossbowFrequencyPercentOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.crossbowFrequencyPercent);
    }

    public OptionalInt pearlCartFrequencyPercentOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.pearlCartFrequencyPercent);
    }

    public OptionalInt blockCartFrequencyPercentOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.blockCartFrequencyPercent);
    }

    public OptionalInt ledgeCartFrequencyPercentOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.ledgeCartFrequencyPercent);
    }

    public OptionalInt chainCartFrequencyPercentOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.chainCartFrequencyPercent);
    }

    public OptionalInt defensiveAwarenessPercentOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.defensiveAwarenessPercent);
    }

    public Optional<Boolean> infiniteInventoryOptional() {
        return Optional.ofNullable(this.infiniteInventory);
    }

    public Optional<Boolean> adaptiveMindGamesOptional() {
        return Optional.ofNullable(this.adaptiveMindGames);
    }

    public OptionalInt humanizationPercentOptional() {
        return CartSettingsUpdateRequest.optionalInt(this.humanizationPercent);
    }

    public boolean hasChanges() {
        return this.enabled != null || this.skillLevel != null || this.aggression != null || this.placeSuccessChancePercent != null || this.igniteTimingSuccessChancePercent != null || this.useChainCart != null || this.usePearls != null || this.useGapples != null || this.useMeleePressure != null || this.useObsidianPlatform != null || this.defensiveAwareness != null || this.usePreCart != null || this.usePreRail != null || this.useInstaCart != null || this.useCrossbow != null || this.usePearlCart != null || this.useBlockCart != null || this.useLedgeCart != null || this.preCartFrequencyPercent != null || this.preRailFrequencyPercent != null || this.instaCartFrequencyPercent != null || this.crossbowFrequencyPercent != null || this.pearlCartFrequencyPercent != null || this.blockCartFrequencyPercent != null || this.ledgeCartFrequencyPercent != null || this.chainCartFrequencyPercent != null || this.defensiveAwarenessPercent != null || this.infiniteInventory != null || this.adaptiveMindGames != null || this.humanizationPercent != null;
    }

    private static Integer percent(String string, Integer n2) {
        return CartSettingsUpdateRequest.range(string, n2, 0, 100);
    }

    private static Integer range(String string, Integer n2, int n3, int n4) {
        if (n2 != null && (n2 < n3 || n2 > n4)) {
            throw new IllegalArgumentException(string + " must be between " + n3 + " and " + n4 + ".");
        }
        return n2;
    }

    private static OptionalInt optionalInt(Integer n2) {
        return n2 == null ? OptionalInt.empty() : OptionalInt.of(n2);
    }
}

