/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.mace;

import com.sheldera.practicebot.api.mace.MaceSettingsUpdateRequest$Builder;
import java.util.Optional;
import java.util.OptionalInt;

public final class MaceSettingsUpdateRequest {
    private final Boolean enabled;
    private final Integer skillLevel;
    private final Integer aggression;
    private final Integer aimSuccessChancePercent;
    private final Integer stunSlamSuccessChancePercent;
    private final Integer breachSwapSuccessChancePercent;
    private final Integer pearlWindSuccessChancePercent;
    private final Boolean useGroundPop;
    private final Boolean usePearls;
    private final Boolean useElytra;
    private final Boolean useShieldDefense;
    private final Boolean useCounterSlam;
    private final Boolean useGapples;
    private final Boolean usePotions;
    private final Boolean useAxeDisable;
    private final Boolean useBreachSwap;
    private final Boolean useWindBurstChain;
    private final Integer aerialLandingChancePercent;
    private final Boolean elytraUnbreakingThree;

    MaceSettingsUpdateRequest(MaceSettingsUpdateRequest$Builder maceSettingsUpdateRequest$Builder) {
        this.enabled = maceSettingsUpdateRequest$Builder.enabled;
        this.skillLevel = MaceSettingsUpdateRequest.validateRange("skillLevel", maceSettingsUpdateRequest$Builder.skillLevel, 0, 3);
        this.aggression = MaceSettingsUpdateRequest.validateRange("aggression", maceSettingsUpdateRequest$Builder.aggression, 0, 3);
        this.aimSuccessChancePercent = MaceSettingsUpdateRequest.validatePercent("aimSuccessChancePercent", maceSettingsUpdateRequest$Builder.aimSuccessChancePercent);
        this.stunSlamSuccessChancePercent = MaceSettingsUpdateRequest.validatePercent("stunSlamSuccessChancePercent", maceSettingsUpdateRequest$Builder.stunSlamSuccessChancePercent);
        this.breachSwapSuccessChancePercent = MaceSettingsUpdateRequest.validatePercent("breachSwapSuccessChancePercent", maceSettingsUpdateRequest$Builder.breachSwapSuccessChancePercent);
        this.pearlWindSuccessChancePercent = MaceSettingsUpdateRequest.validatePercent("pearlWindSuccessChancePercent", maceSettingsUpdateRequest$Builder.pearlWindSuccessChancePercent);
        this.useGroundPop = maceSettingsUpdateRequest$Builder.useGroundPop;
        this.usePearls = maceSettingsUpdateRequest$Builder.usePearls;
        this.useElytra = maceSettingsUpdateRequest$Builder.useElytra;
        this.useShieldDefense = maceSettingsUpdateRequest$Builder.useShieldDefense;
        this.useCounterSlam = maceSettingsUpdateRequest$Builder.useCounterSlam;
        this.useGapples = maceSettingsUpdateRequest$Builder.useGapples;
        this.usePotions = maceSettingsUpdateRequest$Builder.usePotions;
        this.useAxeDisable = maceSettingsUpdateRequest$Builder.useAxeDisable;
        this.useBreachSwap = maceSettingsUpdateRequest$Builder.useBreachSwap;
        this.useWindBurstChain = maceSettingsUpdateRequest$Builder.useWindBurstChain;
        this.aerialLandingChancePercent = MaceSettingsUpdateRequest.validatePercent("aerialLandingChancePercent", maceSettingsUpdateRequest$Builder.aerialLandingChancePercent);
        this.elytraUnbreakingThree = maceSettingsUpdateRequest$Builder.elytraUnbreakingThree;
    }

    public static MaceSettingsUpdateRequest$Builder builder() {
        return new MaceSettingsUpdateRequest$Builder();
    }

    public Optional<Boolean> enabledOptional() {
        return Optional.ofNullable(this.enabled);
    }

    public OptionalInt skillLevelOptional() {
        return MaceSettingsUpdateRequest.optionalInt(this.skillLevel);
    }

    public OptionalInt aggressionOptional() {
        return MaceSettingsUpdateRequest.optionalInt(this.aggression);
    }

    public OptionalInt aimSuccessChancePercentOptional() {
        return MaceSettingsUpdateRequest.optionalInt(this.aimSuccessChancePercent);
    }

    public OptionalInt stunSlamSuccessChancePercentOptional() {
        return MaceSettingsUpdateRequest.optionalInt(this.stunSlamSuccessChancePercent);
    }

    public OptionalInt breachSwapSuccessChancePercentOptional() {
        return MaceSettingsUpdateRequest.optionalInt(this.breachSwapSuccessChancePercent);
    }

    public OptionalInt pearlWindSuccessChancePercentOptional() {
        return MaceSettingsUpdateRequest.optionalInt(this.pearlWindSuccessChancePercent);
    }

    public Optional<Boolean> useGroundPopOptional() {
        return Optional.ofNullable(this.useGroundPop);
    }

    public Optional<Boolean> usePearlsOptional() {
        return Optional.ofNullable(this.usePearls);
    }

    public Optional<Boolean> useElytraOptional() {
        return Optional.ofNullable(this.useElytra);
    }

    public Optional<Boolean> useShieldDefenseOptional() {
        return Optional.ofNullable(this.useShieldDefense);
    }

    public Optional<Boolean> useCounterSlamOptional() {
        return Optional.ofNullable(this.useCounterSlam);
    }

    public Optional<Boolean> useGapplesOptional() {
        return Optional.ofNullable(this.useGapples);
    }

    public Optional<Boolean> usePotionsOptional() {
        return Optional.ofNullable(this.usePotions);
    }

    public Optional<Boolean> useAxeDisableOptional() {
        return Optional.ofNullable(this.useAxeDisable);
    }

    public Optional<Boolean> useBreachSwapOptional() {
        return Optional.ofNullable(this.useBreachSwap);
    }

    public Optional<Boolean> useWindBurstChainOptional() {
        return Optional.ofNullable(this.useWindBurstChain);
    }

    public OptionalInt aerialLandingChancePercentOptional() {
        return MaceSettingsUpdateRequest.optionalInt(this.aerialLandingChancePercent);
    }

    public Optional<Boolean> elytraUnbreakingThreeOptional() {
        return Optional.ofNullable(this.elytraUnbreakingThree);
    }

    public boolean hasChanges() {
        return this.enabled != null || this.skillLevel != null || this.aggression != null || this.aimSuccessChancePercent != null || this.stunSlamSuccessChancePercent != null || this.breachSwapSuccessChancePercent != null || this.pearlWindSuccessChancePercent != null || this.useGroundPop != null || this.usePearls != null || this.useElytra != null || this.useShieldDefense != null || this.useCounterSlam != null || this.useGapples != null || this.usePotions != null || this.useAxeDisable != null || this.useBreachSwap != null || this.useWindBurstChain != null || this.aerialLandingChancePercent != null || this.elytraUnbreakingThree != null;
    }

    private static Integer validatePercent(String string, Integer n2) {
        return MaceSettingsUpdateRequest.validateRange(string, n2, 0, 100);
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

