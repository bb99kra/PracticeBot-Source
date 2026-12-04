package com.sheldera.practicebot.api.cart;

public record CartSettingsSnapshot(
   boolean enabled,
   int skillLevel,
   int aggression,
   int placeSuccessChancePercent,
   int igniteTimingSuccessChancePercent,
   boolean useChainCart,
   boolean usePearls,
   boolean useGapples,
   boolean useMeleePressure,
   boolean useObsidianPlatform,
   boolean defensiveAwareness,
   boolean usePreCart,
   boolean usePreRail,
   boolean useInstaCart,
   boolean useCrossbow,
   boolean usePearlCart,
   boolean useBlockCart,
   boolean useLedgeCart,
   int preCartFrequencyPercent,
   int preRailFrequencyPercent,
   int instaCartFrequencyPercent,
   int crossbowFrequencyPercent,
   int pearlCartFrequencyPercent,
   int blockCartFrequencyPercent,
   int ledgeCartFrequencyPercent,
   int chainCartFrequencyPercent,
   int defensiveAwarenessPercent,
   boolean infiniteInventory,
   boolean adaptiveMindGames,
   int humanizationPercent
) {
   public CartSettingsSnapshot(
      boolean var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7, boolean var8, boolean var9, boolean var10, boolean var11
   ) {
      this(
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         true,
         true,
         true,
         true,
         var7,
         true,
         true,
         55,
         62,
         82,
         45,
         30,
         45,
         35,
         40,
         94,
         true,
         true,
         80
      );
   }

   public boolean useStacking() {
      return this.useChainCart;
   }

   public boolean avoidEnemyCarts() {
      return this.defensiveAwareness;
   }
}
