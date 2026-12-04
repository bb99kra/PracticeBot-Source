package com.sheldera.practicebot.api.uhc;

public record UhcSettingsSnapshot(
   boolean enabled,
   int skillLevel,
   int aggression,
   int bowAccuracyPercent,
   boolean useBow,
   boolean useCrossbow,
   boolean useLava,
   boolean useWater,
   boolean useWebs,
   boolean useGapples,
   boolean useAxeDisable,
   boolean useShieldStun,
   int webTrapFrequencyPercent,
   int webLavaComboFrequencyPercent,
   int fullBoxFrequencyPercent,
   int meleeAccuracyPercent,
   int rangedFrequencyPercent,
   boolean adaptiveMindGames,
   boolean useShieldDefense,
   boolean infiniteInventory,
   boolean rageEnabled
) {
   public UhcSettingsSnapshot(
      boolean enabled,
      int skillLevel,
      int aggression,
      int bowAccuracyPercent,
      boolean useBow,
      boolean useCrossbow,
      boolean useLava,
      boolean useWater,
      boolean useWebs,
      boolean useGapples,
      boolean useAxeDisable,
      boolean useShieldStun,
      int webTrapFrequencyPercent,
      int webLavaComboFrequencyPercent,
      int fullBoxFrequencyPercent,
      int meleeAccuracyPercent,
      int rangedFrequencyPercent,
      boolean adaptiveMindGames,
      boolean useShieldDefense,
      boolean infiniteInventory,
      boolean rageEnabled
   ) {
      byte var22 = 0;
      this.enabled = enabled;
      this.skillLevel = skillLevel;
      this.aggression = aggression;
      this.bowAccuracyPercent = bowAccuracyPercent;
      this.useBow = useBow;
      this.useCrossbow = useCrossbow;
      this.useLava = useLava;
      this.useWater = useWater;
      this.useWebs = useWebs;
      this.useGapples = useGapples;
      this.useAxeDisable = useAxeDisable;
      this.useShieldStun = useShieldStun;
      this.webTrapFrequencyPercent = webTrapFrequencyPercent;
      this.webLavaComboFrequencyPercent = webLavaComboFrequencyPercent;
      this.fullBoxFrequencyPercent = var22;
      this.meleeAccuracyPercent = meleeAccuracyPercent;
      this.rangedFrequencyPercent = rangedFrequencyPercent;
      this.adaptiveMindGames = adaptiveMindGames;
      this.useShieldDefense = useShieldDefense;
      this.infiniteInventory = infiniteInventory;
      this.rageEnabled = rageEnabled;
   }

   public UhcSettingsSnapshot(
      boolean var1,
      int var2,
      int var3,
      int var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, 85, 90, 0, 94, 60, true, true, true, true);
   }

   public UhcSettingsSnapshot(
      boolean var1,
      int var2,
      int var3,
      int var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      int var13,
      int var14,
      int var15,
      int var16,
      boolean var17,
      boolean var18
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, 94, var16, var17, var18, true, true);
   }

   public UhcSettingsSnapshot(
      boolean var1,
      int var2,
      int var3,
      int var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      int var13,
      int var14,
      int var15,
      int var16,
      int var17,
      boolean var18,
      boolean var19
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, true, true);
   }

   public UhcSettingsSnapshot(
      boolean var1,
      int var2,
      int var3,
      int var4,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      int var13,
      int var14,
      int var15,
      int var16,
      int var17,
      boolean var18,
      boolean var19,
      boolean var20
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, true);
   }

   public int rangedAccuracyPercent() {
      return this.bowAccuracyPercent;
   }
}
