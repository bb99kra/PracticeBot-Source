package com.sheldera.practicebot.api.template;

public record BotTemplateView$CombatView(
   boolean strafe,
   boolean wTap,
   boolean sTap,
   boolean crits,
   boolean shieldBreaker,
   boolean retreat,
   int reachMode,
   int aggression,
   int critChance,
   int critSpeed,
   boolean gappleEnabled,
   double gappleHealthHearts,
   int potionMode
) {
   public BotTemplateView$CombatView(
      boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, int var7, int var8, int var9, int var10
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, true, 4.5, 2);
   }
}
