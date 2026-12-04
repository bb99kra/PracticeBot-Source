/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.uhc;

import com.sheldera.practicebot.api.uhc.UhcSettingsUpdateRequest$Builder;
import java.util.Optional;
import java.util.OptionalInt;

public final class UhcSettingsUpdateRequest {
    private final Boolean enabled;
    private final Integer skillLevel;
    private final Integer aggression;
    private final Integer bowAccuracyPercent;
    private final Boolean useBow;
    private final Boolean useCrossbow;
    private final Boolean useLava;
    private final Boolean useWater;
    private final Boolean useWebs;
    private final Boolean useGapples;
    private final Boolean useAxeDisable;
    private final Boolean useShieldStun;
    private final Integer webTrapFrequencyPercent;
    private final Integer webLavaComboFrequencyPercent;
    private final Integer fullBoxFrequencyPercent;
    private final Integer meleeAccuracyPercent;
    private final Integer rangedFrequencyPercent;
    private final Boolean adaptiveMindGames;
    private final Boolean useShieldDefense;
    private final Boolean infiniteInventory;
    private final Boolean rageEnabled;

    UhcSettingsUpdateRequest(UhcSettingsUpdateRequest$Builder uhcSettingsUpdateRequest$Builder) {
        this.enabled = uhcSettingsUpdateRequest$Builder.enabled;
        this.skillLevel = UhcSettingsUpdateRequest.validateRange("skillLevel", uhcSettingsUpdateRequest$Builder.skillLevel, 0, 3);
        this.aggression = UhcSettingsUpdateRequest.validateRange("aggression", uhcSettingsUpdateRequest$Builder.aggression, 0, 3);
        this.bowAccuracyPercent = UhcSettingsUpdateRequest.validateRange("bowAccuracyPercent", uhcSettingsUpdateRequest$Builder.bowAccuracyPercent, 0, 100);
        this.useBow = uhcSettingsUpdateRequest$Builder.useBow;
        this.useCrossbow = uhcSettingsUpdateRequest$Builder.useCrossbow;
        this.useLava = uhcSettingsUpdateRequest$Builder.useLava;
        this.useWater = uhcSettingsUpdateRequest$Builder.useWater;
        this.useWebs = uhcSettingsUpdateRequest$Builder.useWebs;
        this.useGapples = uhcSettingsUpdateRequest$Builder.useGapples;
        this.useAxeDisable = uhcSettingsUpdateRequest$Builder.useAxeDisable;
        this.useShieldStun = uhcSettingsUpdateRequest$Builder.useShieldStun;
        this.webTrapFrequencyPercent = UhcSettingsUpdateRequest.validateRange("webTrapFrequencyPercent", uhcSettingsUpdateRequest$Builder.webTrapFrequencyPercent, 0, 100);
        this.webLavaComboFrequencyPercent = UhcSettingsUpdateRequest.validateRange("webLavaComboFrequencyPercent", uhcSettingsUpdateRequest$Builder.webLavaComboFrequencyPercent, 0, 100);
        Integer n2 = UhcSettingsUpdateRequest.validateRange("fullBoxFrequencyPercent", uhcSettingsUpdateRequest$Builder.fullBoxFrequencyPercent, 0, 100);
        this.fullBoxFrequencyPercent = n2 == null ? null : Integer.valueOf(0);
        this.meleeAccuracyPercent = UhcSettingsUpdateRequest.validateRange("meleeAccuracyPercent", uhcSettingsUpdateRequest$Builder.meleeAccuracyPercent, 0, 100);
        this.rangedFrequencyPercent = UhcSettingsUpdateRequest.validateRange("rangedFrequencyPercent", uhcSettingsUpdateRequest$Builder.rangedFrequencyPercent, 0, 100);
        this.adaptiveMindGames = uhcSettingsUpdateRequest$Builder.adaptiveMindGames;
        this.useShieldDefense = uhcSettingsUpdateRequest$Builder.useShieldDefense;
        this.infiniteInventory = uhcSettingsUpdateRequest$Builder.infiniteInventory;
        this.rageEnabled = uhcSettingsUpdateRequest$Builder.rageEnabled;
    }

    public static UhcSettingsUpdateRequest$Builder builder() {
        return new UhcSettingsUpdateRequest$Builder();
    }

    public Optional<Boolean> enabledOptional() {
        return Optional.ofNullable(this.enabled);
    }

    public OptionalInt skillLevelOptional() {
        return UhcSettingsUpdateRequest.optionalInt(this.skillLevel);
    }

    public OptionalInt aggressionOptional() {
        return UhcSettingsUpdateRequest.optionalInt(this.aggression);
    }

    public OptionalInt bowAccuracyPercentOptional() {
        return UhcSettingsUpdateRequest.optionalInt(this.bowAccuracyPercent);
    }

    public OptionalInt rangedAccuracyPercentOptional() {
        return this.bowAccuracyPercentOptional();
    }

    public Optional<Boolean> useBowOptional() {
        return Optional.ofNullable(this.useBow);
    }

    public Optional<Boolean> useCrossbowOptional() {
        return Optional.ofNullable(this.useCrossbow);
    }

    public Optional<Boolean> useLavaOptional() {
        return Optional.ofNullable(this.useLava);
    }

    public Optional<Boolean> useWaterOptional() {
        return Optional.ofNullable(this.useWater);
    }

    public Optional<Boolean> useWebsOptional() {
        return Optional.ofNullable(this.useWebs);
    }

    public Optional<Boolean> useGapplesOptional() {
        return Optional.ofNullable(this.useGapples);
    }

    public Optional<Boolean> useAxeDisableOptional() {
        return Optional.ofNullable(this.useAxeDisable);
    }

    public Optional<Boolean> useShieldStunOptional() {
        return Optional.ofNullable(this.useShieldStun);
    }

    public OptionalInt webTrapFrequencyPercentOptional() {
        return UhcSettingsUpdateRequest.optionalInt(this.webTrapFrequencyPercent);
    }

    public OptionalInt webLavaComboFrequencyPercentOptional() {
        return UhcSettingsUpdateRequest.optionalInt(this.webLavaComboFrequencyPercent);
    }

    @Deprecated
    public OptionalInt fullBoxFrequencyPercentOptional() {
        return UhcSettingsUpdateRequest.optionalInt(this.fullBoxFrequencyPercent);
    }

    public OptionalInt rangedFrequencyPercentOptional() {
        return UhcSettingsUpdateRequest.optionalInt(this.rangedFrequencyPercent);
    }

    public OptionalInt meleeAccuracyPercentOptional() {
        return UhcSettingsUpdateRequest.optionalInt(this.meleeAccuracyPercent);
    }

    public Optional<Boolean> adaptiveMindGamesOptional() {
        return Optional.ofNullable(this.adaptiveMindGames);
    }

    public Optional<Boolean> useShieldDefenseOptional() {
        return Optional.ofNullable(this.useShieldDefense);
    }

    public Optional<Boolean> infiniteInventoryOptional() {
        return Optional.ofNullable(this.infiniteInventory);
    }

    public Optional<Boolean> rageEnabledOptional() {
        return Optional.ofNullable(this.rageEnabled);
    }

    public boolean hasChanges() {
        return this.enabled != null || this.skillLevel != null || this.aggression != null || this.bowAccuracyPercent != null || this.useBow != null || this.useCrossbow != null || this.useLava != null || this.useWater != null || this.useWebs != null || this.useGapples != null || this.useAxeDisable != null || this.useShieldStun != null || this.webTrapFrequencyPercent != null || this.webLavaComboFrequencyPercent != null || this.fullBoxFrequencyPercent != null || this.meleeAccuracyPercent != null || this.rangedFrequencyPercent != null || this.adaptiveMindGames != null || this.useShieldDefense != null || this.infiniteInventory != null || this.rageEnabled != null;
    }

    private static Integer validateRange(String string, Integer n2, int n3, int n4) {
        if (n2 != null && (n2 < n3 || n2 > n4)) {
            throw new IllegalArgumentException(string + " must be between " + n3 + " and " + n4 + ".");
        }
        return n2;
    }

    private static OptionalInt optionalInt(Integer n2) {
        return n2 == null ? OptionalInt.empty() : OptionalInt.of(n2);
    }
}

