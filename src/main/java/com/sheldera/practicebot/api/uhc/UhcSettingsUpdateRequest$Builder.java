package com.sheldera.practicebot.api.uhc;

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

   public UhcSettingsUpdateRequest$Builder enabled(boolean var1) {
      this.enabled = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder skillLevel(int var1) {
      this.skillLevel = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder aggression(int var1) {
      this.aggression = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder bowAccuracyPercent(int var1) {
      this.bowAccuracyPercent = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder rangedAccuracyPercent(int var1) {
      return this.bowAccuracyPercent(var1);
   }

   public UhcSettingsUpdateRequest$Builder useBow(boolean var1) {
      this.useBow = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder useCrossbow(boolean var1) {
      this.useCrossbow = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder useLava(boolean var1) {
      this.useLava = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder useWater(boolean var1) {
      this.useWater = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder useWebs(boolean var1) {
      this.useWebs = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder useGapples(boolean var1) {
      this.useGapples = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder useAxeDisable(boolean var1) {
      this.useAxeDisable = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder useShieldStun(boolean var1) {
      this.useShieldStun = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder webTrapFrequencyPercent(int var1) {
      this.webTrapFrequencyPercent = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder webLavaComboFrequencyPercent(int var1) {
      this.webLavaComboFrequencyPercent = var1;
      return this;
   }

   @Deprecated
   public UhcSettingsUpdateRequest$Builder fullBoxFrequencyPercent(int var1) {
      this.fullBoxFrequencyPercent = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder rangedFrequencyPercent(int var1) {
      this.rangedFrequencyPercent = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder meleeAccuracyPercent(int var1) {
      this.meleeAccuracyPercent = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder adaptiveMindGames(boolean var1) {
      this.adaptiveMindGames = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder useShieldDefense(boolean var1) {
      this.useShieldDefense = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder infiniteInventory(boolean var1) {
      this.infiniteInventory = var1;
      return this;
   }

   public UhcSettingsUpdateRequest$Builder rageEnabled(boolean var1) {
      this.rageEnabled = var1;
      return this;
   }

   public UhcSettingsUpdateRequest build() {
      return new UhcSettingsUpdateRequest(this);
   }
}
