package com.sheldera.practicebot.api.uhc;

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

   UhcSettingsUpdateRequest(UhcSettingsUpdateRequest$Builder var1) {
      this.enabled = var1.enabled;
      this.skillLevel = validateRange("skillLevel", var1.skillLevel, 0, 3);
      this.aggression = validateRange("aggression", var1.aggression, 0, 3);
      this.bowAccuracyPercent = validateRange("bowAccuracyPercent", var1.bowAccuracyPercent, 0, 100);
      this.useBow = var1.useBow;
      this.useCrossbow = var1.useCrossbow;
      this.useLava = var1.useLava;
      this.useWater = var1.useWater;
      this.useWebs = var1.useWebs;
      this.useGapples = var1.useGapples;
      this.useAxeDisable = var1.useAxeDisable;
      this.useShieldStun = var1.useShieldStun;
      this.webTrapFrequencyPercent = validateRange("webTrapFrequencyPercent", var1.webTrapFrequencyPercent, 0, 100);
      this.webLavaComboFrequencyPercent = validateRange("webLavaComboFrequencyPercent", var1.webLavaComboFrequencyPercent, 0, 100);
      Integer var2 = validateRange("fullBoxFrequencyPercent", var1.fullBoxFrequencyPercent, 0, 100);
      this.fullBoxFrequencyPercent = var2 == null ? null : 0;
      this.meleeAccuracyPercent = validateRange("meleeAccuracyPercent", var1.meleeAccuracyPercent, 0, 100);
      this.rangedFrequencyPercent = validateRange("rangedFrequencyPercent", var1.rangedFrequencyPercent, 0, 100);
      this.adaptiveMindGames = var1.adaptiveMindGames;
      this.useShieldDefense = var1.useShieldDefense;
      this.infiniteInventory = var1.infiniteInventory;
      this.rageEnabled = var1.rageEnabled;
   }

   public static UhcSettingsUpdateRequest$Builder builder() {
      return new UhcSettingsUpdateRequest$Builder();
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

   public OptionalInt bowAccuracyPercentOptional() {
      return optionalInt(this.bowAccuracyPercent);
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
      return optionalInt(this.webTrapFrequencyPercent);
   }

   public OptionalInt webLavaComboFrequencyPercentOptional() {
      return optionalInt(this.webLavaComboFrequencyPercent);
   }

   @Deprecated
   public OptionalInt fullBoxFrequencyPercentOptional() {
      return optionalInt(this.fullBoxFrequencyPercent);
   }

   public OptionalInt rangedFrequencyPercentOptional() {
      return optionalInt(this.rangedFrequencyPercent);
   }

   public OptionalInt meleeAccuracyPercentOptional() {
      return optionalInt(this.meleeAccuracyPercent);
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
      return this.enabled != null
         || this.skillLevel != null
         || this.aggression != null
         || this.bowAccuracyPercent != null
         || this.useBow != null
         || this.useCrossbow != null
         || this.useLava != null
         || this.useWater != null
         || this.useWebs != null
         || this.useGapples != null
         || this.useAxeDisable != null
         || this.useShieldStun != null
         || this.webTrapFrequencyPercent != null
         || this.webLavaComboFrequencyPercent != null
         || this.fullBoxFrequencyPercent != null
         || this.meleeAccuracyPercent != null
         || this.rangedFrequencyPercent != null
         || this.adaptiveMindGames != null
         || this.useShieldDefense != null
         || this.infiniteInventory != null
         || this.rageEnabled != null;
   }

   private static Integer validateRange(String var0, Integer var1, int var2, int var3) {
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
