package com.sheldera.practicebot.api.mace;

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

   MaceSettingsUpdateRequest(MaceSettingsUpdateRequest$Builder var1) {
      this.enabled = var1.enabled;
      this.skillLevel = validateRange("skillLevel", var1.skillLevel, 0, 3);
      this.aggression = validateRange("aggression", var1.aggression, 0, 3);
      this.aimSuccessChancePercent = validatePercent("aimSuccessChancePercent", var1.aimSuccessChancePercent);
      this.stunSlamSuccessChancePercent = validatePercent("stunSlamSuccessChancePercent", var1.stunSlamSuccessChancePercent);
      this.breachSwapSuccessChancePercent = validatePercent("breachSwapSuccessChancePercent", var1.breachSwapSuccessChancePercent);
      this.pearlWindSuccessChancePercent = validatePercent("pearlWindSuccessChancePercent", var1.pearlWindSuccessChancePercent);
      this.useGroundPop = var1.useGroundPop;
      this.usePearls = var1.usePearls;
      this.useElytra = var1.useElytra;
      this.useShieldDefense = var1.useShieldDefense;
      this.useCounterSlam = var1.useCounterSlam;
      this.useGapples = var1.useGapples;
      this.usePotions = var1.usePotions;
      this.useAxeDisable = var1.useAxeDisable;
      this.useBreachSwap = var1.useBreachSwap;
      this.useWindBurstChain = var1.useWindBurstChain;
      this.aerialLandingChancePercent = validatePercent("aerialLandingChancePercent", var1.aerialLandingChancePercent);
      this.elytraUnbreakingThree = var1.elytraUnbreakingThree;
   }

   public static MaceSettingsUpdateRequest$Builder builder() {
      return new MaceSettingsUpdateRequest$Builder();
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

   public OptionalInt aimSuccessChancePercentOptional() {
      return optionalInt(this.aimSuccessChancePercent);
   }

   public OptionalInt stunSlamSuccessChancePercentOptional() {
      return optionalInt(this.stunSlamSuccessChancePercent);
   }

   public OptionalInt breachSwapSuccessChancePercentOptional() {
      return optionalInt(this.breachSwapSuccessChancePercent);
   }

   public OptionalInt pearlWindSuccessChancePercentOptional() {
      return optionalInt(this.pearlWindSuccessChancePercent);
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
      return optionalInt(this.aerialLandingChancePercent);
   }

   public Optional<Boolean> elytraUnbreakingThreeOptional() {
      return Optional.ofNullable(this.elytraUnbreakingThree);
   }

   public boolean hasChanges() {
      return this.enabled != null
         || this.skillLevel != null
         || this.aggression != null
         || this.aimSuccessChancePercent != null
         || this.stunSlamSuccessChancePercent != null
         || this.breachSwapSuccessChancePercent != null
         || this.pearlWindSuccessChancePercent != null
         || this.useGroundPop != null
         || this.usePearls != null
         || this.useElytra != null
         || this.useShieldDefense != null
         || this.useCounterSlam != null
         || this.useGapples != null
         || this.usePotions != null
         || this.useAxeDisable != null
         || this.useBreachSwap != null
         || this.useWindBurstChain != null
         || this.aerialLandingChancePercent != null
         || this.elytraUnbreakingThree != null;
   }

   private static Integer validatePercent(String var0, Integer var1) {
      return validateRange(var0, var1, 0, 100);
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
