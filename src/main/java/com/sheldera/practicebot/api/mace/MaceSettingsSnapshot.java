package com.sheldera.practicebot.api.mace;

public record MaceSettingsSnapshot(
   boolean enabled,
   int skillLevel,
   int aggression,
   int aimSuccessChancePercent,
   int stunSlamSuccessChancePercent,
   int breachSwapSuccessChancePercent,
   int pearlWindSuccessChancePercent,
   boolean useGroundPop,
   boolean usePearls,
   boolean useElytra,
   boolean useShieldDefense,
   boolean useCounterSlam,
   boolean useGapples,
   boolean usePotions,
   boolean useAxeDisable,
   boolean useBreachSwap,
   boolean useWindBurstChain,
   int aerialLandingChancePercent,
   boolean elytraUnbreakingThree
) {
}
