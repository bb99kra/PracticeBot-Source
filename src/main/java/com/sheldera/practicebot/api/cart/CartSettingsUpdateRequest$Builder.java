package com.sheldera.practicebot.api.cart;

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

   public CartSettingsUpdateRequest$Builder enabled(boolean var1) {
      this.enabled = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder skillLevel(int var1) {
      this.skillLevel = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder aggression(int var1) {
      this.aggression = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder placeSuccessChancePercent(int var1) {
      this.placeSuccessChancePercent = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder igniteTimingSuccessChancePercent(int var1) {
      this.igniteTimingSuccessChancePercent = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder useChainCart(boolean var1) {
      this.useChainCart = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder useStacking(boolean var1) {
      return this.useChainCart(var1);
   }

   public CartSettingsUpdateRequest$Builder usePearls(boolean var1) {
      this.usePearls = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder useGapples(boolean var1) {
      this.useGapples = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder useMeleePressure(boolean var1) {
      this.useMeleePressure = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder useObsidianPlatform(boolean var1) {
      this.useObsidianPlatform = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder defensiveAwareness(boolean var1) {
      this.defensiveAwareness = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder avoidEnemyCarts(boolean var1) {
      return this.defensiveAwareness(var1);
   }

   public CartSettingsUpdateRequest$Builder usePreCart(boolean var1) {
      this.usePreCart = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder usePreRail(boolean var1) {
      this.usePreRail = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder useInstaCart(boolean var1) {
      this.useInstaCart = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder useCrossbow(boolean var1) {
      this.useCrossbow = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder usePearlCart(boolean var1) {
      this.usePearlCart = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder useBlockCart(boolean var1) {
      this.useBlockCart = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder useLedgeCart(boolean var1) {
      this.useLedgeCart = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder preCartFrequencyPercent(int var1) {
      this.preCartFrequencyPercent = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder preRailFrequencyPercent(int var1) {
      this.preRailFrequencyPercent = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder instaCartFrequencyPercent(int var1) {
      this.instaCartFrequencyPercent = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder crossbowFrequencyPercent(int var1) {
      this.crossbowFrequencyPercent = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder pearlCartFrequencyPercent(int var1) {
      this.pearlCartFrequencyPercent = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder blockCartFrequencyPercent(int var1) {
      this.blockCartFrequencyPercent = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder ledgeCartFrequencyPercent(int var1) {
      this.ledgeCartFrequencyPercent = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder chainCartFrequencyPercent(int var1) {
      this.chainCartFrequencyPercent = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder defensiveAwarenessPercent(int var1) {
      this.defensiveAwarenessPercent = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder infiniteInventory(boolean var1) {
      this.infiniteInventory = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder adaptiveMindGames(boolean var1) {
      this.adaptiveMindGames = var1;
      return this;
   }

   public CartSettingsUpdateRequest$Builder humanizationPercent(int var1) {
      this.humanizationPercent = var1;
      return this;
   }

   public CartSettingsUpdateRequest build() {
      return new CartSettingsUpdateRequest(this);
   }
}
