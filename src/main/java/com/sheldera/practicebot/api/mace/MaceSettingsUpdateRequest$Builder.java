/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.mace;

import com.sheldera.practicebot.api.mace.MaceSettingsUpdateRequest;

public final class MaceSettingsUpdateRequest$Builder {
    Boolean enabled;
    Integer skillLevel;
    Integer aggression;
    Integer aimSuccessChancePercent;
    Integer stunSlamSuccessChancePercent;
    Integer breachSwapSuccessChancePercent;
    Integer pearlWindSuccessChancePercent;
    Boolean useGroundPop;
    Boolean usePearls;
    Boolean useElytra;
    Boolean useShieldDefense;
    Boolean useCounterSlam;
    Boolean useGapples;
    Boolean usePotions;
    Boolean useAxeDisable;
    Boolean useBreachSwap;
    Boolean useWindBurstChain;
    Integer aerialLandingChancePercent;
    Boolean elytraUnbreakingThree;

    MaceSettingsUpdateRequest$Builder() {
    }

    public MaceSettingsUpdateRequest$Builder enabled(boolean bl2) {
        this.enabled = bl2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder skillLevel(int n2) {
        this.skillLevel = n2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder aggression(int n2) {
        this.aggression = n2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder aimSuccessChancePercent(int n2) {
        this.aimSuccessChancePercent = n2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder stunSlamSuccessChancePercent(int n2) {
        this.stunSlamSuccessChancePercent = n2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder breachSwapSuccessChancePercent(int n2) {
        this.breachSwapSuccessChancePercent = n2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder pearlWindSuccessChancePercent(int n2) {
        this.pearlWindSuccessChancePercent = n2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder useGroundPop(boolean bl2) {
        this.useGroundPop = bl2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder usePearls(boolean bl2) {
        this.usePearls = bl2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder useElytra(boolean bl2) {
        this.useElytra = bl2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder useShieldDefense(boolean bl2) {
        this.useShieldDefense = bl2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder useCounterSlam(boolean bl2) {
        this.useCounterSlam = bl2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder useGapples(boolean bl2) {
        this.useGapples = bl2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder usePotions(boolean bl2) {
        this.usePotions = bl2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder useAxeDisable(boolean bl2) {
        this.useAxeDisable = bl2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder useBreachSwap(boolean bl2) {
        this.useBreachSwap = bl2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder useWindBurstChain(boolean bl2) {
        this.useWindBurstChain = bl2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder aerialLandingChancePercent(int n2) {
        this.aerialLandingChancePercent = n2;
        return this;
    }

    public MaceSettingsUpdateRequest$Builder elytraUnbreakingThree(boolean bl2) {
        this.elytraUnbreakingThree = bl2;
        return this;
    }

    public MaceSettingsUpdateRequest build() {
        return new MaceSettingsUpdateRequest(this);
    }
}

