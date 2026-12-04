package com.sheldera.practicebot.api.template;

public record BotTemplateView$CpvpView(
   boolean enabled,
   String skillLevel,
   double aggressionWeight,
   double riskWeight,
   boolean usePearls,
   boolean useMace,
   boolean useGoldenApples,
   boolean placeObsidian,
   boolean breakBlocks,
   boolean strafingEnabled,
   boolean anchoringMode,
   double healThreshold,
   double lowHpCrystalLethalReserve,
   long pearlCooldownMs
) {
   public BotTemplateView$CpvpView(
      boolean var1,
      String var2,
      double var3,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      double var12,
      double var14,
      long var16
   ) {
      this(var1, var2, var3, 1.5, var5, var6, var7, var8, var9, var10, var11, var12, var14, var16);
   }

   public BotTemplateView$CpvpView(
      boolean var1, String var2, double var3, double var5, boolean var7, boolean var8, boolean var9, boolean var10, boolean var11, double var12, long var14
   ) {
      this(var1, var2, var3, var5, var7, var8, var9, var10, false, var11, false, var12, 0.05, var14);
   }
}
