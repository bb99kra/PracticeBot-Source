package com.sheldera.practicebot.api.cart;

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

   CartSettingsUpdateRequest(CartSettingsUpdateRequest$Builder var1) {
      this.enabled = var1.enabled;
      this.skillLevel = range("skillLevel", var1.skillLevel, 0, 3);
      this.aggression = range("aggression", var1.aggression, 0, 3);
      this.placeSuccessChancePercent = percent("placeSuccessChancePercent", var1.placeSuccessChancePercent);
      this.igniteTimingSuccessChancePercent = percent("igniteTimingSuccessChancePercent", var1.igniteTimingSuccessChancePercent);
      this.useChainCart = var1.useChainCart;
      this.usePearls = var1.usePearls;
      this.useGapples = var1.useGapples;
      this.useMeleePressure = var1.useMeleePressure;
      this.useObsidianPlatform = var1.useObsidianPlatform;
      this.defensiveAwareness = var1.defensiveAwareness;
      this.usePreCart = var1.usePreCart;
      this.usePreRail = var1.usePreRail;
      this.useInstaCart = var1.useInstaCart;
      this.useCrossbow = var1.useCrossbow;
      this.usePearlCart = var1.usePearlCart;
      this.useBlockCart = var1.useBlockCart;
      this.useLedgeCart = var1.useLedgeCart;
      this.preCartFrequencyPercent = percent("preCartFrequencyPercent", var1.preCartFrequencyPercent);
      this.preRailFrequencyPercent = percent("preRailFrequencyPercent", var1.preRailFrequencyPercent);
      this.instaCartFrequencyPercent = percent("instaCartFrequencyPercent", var1.instaCartFrequencyPercent);
      this.crossbowFrequencyPercent = percent("crossbowFrequencyPercent", var1.crossbowFrequencyPercent);
      this.pearlCartFrequencyPercent = percent("pearlCartFrequencyPercent", var1.pearlCartFrequencyPercent);
      this.blockCartFrequencyPercent = percent("blockCartFrequencyPercent", var1.blockCartFrequencyPercent);
      this.ledgeCartFrequencyPercent = percent("ledgeCartFrequencyPercent", var1.ledgeCartFrequencyPercent);
      this.chainCartFrequencyPercent = percent("chainCartFrequencyPercent", var1.chainCartFrequencyPercent);
      this.defensiveAwarenessPercent = percent("defensiveAwarenessPercent", var1.defensiveAwarenessPercent);
      this.infiniteInventory = var1.infiniteInventory;
      this.adaptiveMindGames = var1.adaptiveMindGames;
      this.humanizationPercent = percent("humanizationPercent", var1.humanizationPercent);
   }

   public static CartSettingsUpdateRequest$Builder builder() {
      return new CartSettingsUpdateRequest$Builder();
   }

   public Optional<Boolean> enabledOptional() {
      return Optional.ofNullable(this.enabled);
   }

   public OptionalInt skillLevelOptional() {
      return optionalInt(this.skillLevel);
   }

   public OptionalInt aggressionOptional() {
      return optionalInt(this.aggression);
   }

   public OptionalInt placeSuccessChancePercentOptional() {
      return optionalInt(this.placeSuccessChancePercent);
   }

   public OptionalInt igniteTimingSuccessChancePercentOptional() {
      return optionalInt(this.igniteTimingSuccessChancePercent);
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
      return optionalInt(this.preCartFrequencyPercent);
   }

   public OptionalInt preRailFrequencyPercentOptional() {
      return optionalInt(this.preRailFrequencyPercent);
   }

   public OptionalInt instaCartFrequencyPercentOptional() {
      return optionalInt(this.instaCartFrequencyPercent);
   }

   public OptionalInt crossbowFrequencyPercentOptional() {
      return optionalInt(this.crossbowFrequencyPercent);
   }

   public OptionalInt pearlCartFrequencyPercentOptional() {
      return optionalInt(this.pearlCartFrequencyPercent);
   }

   public OptionalInt blockCartFrequencyPercentOptional() {
      return optionalInt(this.blockCartFrequencyPercent);
   }

   public OptionalInt ledgeCartFrequencyPercentOptional() {
      return optionalInt(this.ledgeCartFrequencyPercent);
   }

   public OptionalInt chainCartFrequencyPercentOptional() {
      return optionalInt(this.chainCartFrequencyPercent);
   }

   public OptionalInt defensiveAwarenessPercentOptional() {
      return optionalInt(this.defensiveAwarenessPercent);
   }

   public Optional<Boolean> infiniteInventoryOptional() {
      return Optional.ofNullable(this.infiniteInventory);
   }

   public Optional<Boolean> adaptiveMindGamesOptional() {
      return Optional.ofNullable(this.adaptiveMindGames);
   }

   public OptionalInt humanizationPercentOptional() {
      return optionalInt(this.humanizationPercent);
   }

   public boolean hasChanges() {
      return this.enabled != null
         || this.skillLevel != null
         || this.aggression != null
         || this.placeSuccessChancePercent != null
         || this.igniteTimingSuccessChancePercent != null
         || this.useChainCart != null
         || this.usePearls != null
         || this.useGapples != null
         || this.useMeleePressure != null
         || this.useObsidianPlatform != null
         || this.defensiveAwareness != null
         || this.usePreCart != null
         || this.usePreRail != null
         || this.useInstaCart != null
         || this.useCrossbow != null
         || this.usePearlCart != null
         || this.useBlockCart != null
         || this.useLedgeCart != null
         || this.preCartFrequencyPercent != null
         || this.preRailFrequencyPercent != null
         || this.instaCartFrequencyPercent != null
         || this.crossbowFrequencyPercent != null
         || this.pearlCartFrequencyPercent != null
         || this.blockCartFrequencyPercent != null
         || this.ledgeCartFrequencyPercent != null
         || this.chainCartFrequencyPercent != null
         || this.defensiveAwarenessPercent != null
         || this.infiniteInventory != null
         || this.adaptiveMindGames != null
         || this.humanizationPercent != null;
   }

   private static Integer percent(String var0, Integer var1) {
      return range(var0, var1, 0, 100);
   }

   private static Integer range(String var0, Integer var1, int var2, int var3) {
      if (var1 == null || var1 >= var2 && var1 <= var3) {
         return var1;
      } else {
         throw new IllegalArgumentException(var0 + " must be between " + var2 + " and " + var3 + ".");
      }
   }

   private static OptionalInt optionalInt(Integer var0) {
      return var0 == null ? OptionalInt.empty() : OptionalInt.of(var0);
   }
}
