package com.sheldera.practicebot.api.mace;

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

   public MaceSettingsUpdateRequest$Builder enabled(boolean var1) {
      this.enabled = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder skillLevel(int var1) {
      this.skillLevel = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder aggression(int var1) {
      this.aggression = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder aimSuccessChancePercent(int var1) {
      this.aimSuccessChancePercent = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder stunSlamSuccessChancePercent(int var1) {
      this.stunSlamSuccessChancePercent = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder breachSwapSuccessChancePercent(int var1) {
      this.breachSwapSuccessChancePercent = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder pearlWindSuccessChancePercent(int var1) {
      this.pearlWindSuccessChancePercent = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder useGroundPop(boolean var1) {
      this.useGroundPop = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder usePearls(boolean var1) {
      this.usePearls = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder useElytra(boolean var1) {
      this.useElytra = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder useShieldDefense(boolean var1) {
      this.useShieldDefense = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder useCounterSlam(boolean var1) {
      this.useCounterSlam = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder useGapples(boolean var1) {
      this.useGapples = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder usePotions(boolean var1) {
      this.usePotions = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder useAxeDisable(boolean var1) {
      this.useAxeDisable = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder useBreachSwap(boolean var1) {
      this.useBreachSwap = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder useWindBurstChain(boolean var1) {
      this.useWindBurstChain = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder aerialLandingChancePercent(int var1) {
      this.aerialLandingChancePercent = var1;
      return this;
   }

   public MaceSettingsUpdateRequest$Builder elytraUnbreakingThree(boolean var1) {
      this.elytraUnbreakingThree = var1;
      return this;
   }

   public MaceSettingsUpdateRequest build() {
      return new MaceSettingsUpdateRequest(this);
   }
}
