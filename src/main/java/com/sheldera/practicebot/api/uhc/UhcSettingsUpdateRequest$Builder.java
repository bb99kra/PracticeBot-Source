/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.uhc;

import com.sheldera.practicebot.api.uhc.UhcSettingsUpdateRequest;

public final class UhcSettingsUpdateRequest$Builder {
    Boolean enabled;
    Integer skillLevel;
    Integer aggression;
    Integer bowAccuracyPercent;
    Boolean useBow;
    Boolean useCrossbow;
    Boolean useLava;
    Boolean useWater;
    Boolean useWebs;
    Boolean useGapples;
    Boolean useAxeDisable;
    Boolean useShieldStun;
    Integer webTrapFrequencyPercent;
    Integer webLavaComboFrequencyPercent;
    Integer fullBoxFrequencyPercent;
    Integer meleeAccuracyPercent;
    Integer rangedFrequencyPercent;
    Boolean adaptiveMindGames;
    Boolean useShieldDefense;
    Boolean infiniteInventory;
    Boolean rageEnabled;

    UhcSettingsUpdateRequest$Builder() {
    }

    public UhcSettingsUpdateRequest$Builder enabled(boolean bl2) {
        this.enabled = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder skillLevel(int n2) {
        this.skillLevel = n2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder aggression(int n2) {
        this.aggression = n2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder bowAccuracyPercent(int n2) {
        this.bowAccuracyPercent = n2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder rangedAccuracyPercent(int n2) {
        return this.bowAccuracyPercent(n2);
    }

    public UhcSettingsUpdateRequest$Builder useBow(boolean bl2) {
        this.useBow = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder useCrossbow(boolean bl2) {
        this.useCrossbow = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder useLava(boolean bl2) {
        this.useLava = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder useWater(boolean bl2) {
        this.useWater = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder useWebs(boolean bl2) {
        this.useWebs = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder useGapples(boolean bl2) {
        this.useGapples = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder useAxeDisable(boolean bl2) {
        this.useAxeDisable = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder useShieldStun(boolean bl2) {
        this.useShieldStun = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder webTrapFrequencyPercent(int n2) {
        this.webTrapFrequencyPercent = n2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder webLavaComboFrequencyPercent(int n2) {
        this.webLavaComboFrequencyPercent = n2;
        return this;
    }

    @Deprecated
    public UhcSettingsUpdateRequest$Builder fullBoxFrequencyPercent(int n2) {
        this.fullBoxFrequencyPercent = n2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder rangedFrequencyPercent(int n2) {
        this.rangedFrequencyPercent = n2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder meleeAccuracyPercent(int n2) {
        this.meleeAccuracyPercent = n2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder adaptiveMindGames(boolean bl2) {
        this.adaptiveMindGames = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder useShieldDefense(boolean bl2) {
        this.useShieldDefense = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder infiniteInventory(boolean bl2) {
        this.infiniteInventory = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest$Builder rageEnabled(boolean bl2) {
        this.rageEnabled = bl2;
        return this;
    }

    public UhcSettingsUpdateRequest build() {
        return new UhcSettingsUpdateRequest(this);
    }
}

