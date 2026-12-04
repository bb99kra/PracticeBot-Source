package com.sheldera.practicebot.x;

final class vc {
   boolean enabled;
   int skillLevel;
   int aggression;
   int aimSuccessChancePercent;
   int stunSlamSuccessChancePercent;
   int breachSwapSuccessChancePercent;
   int pearlWindSuccessChancePercent;
   boolean useGroundPop;
   boolean usePearls;
   boolean useElytra;
   boolean useShieldDefense;
   boolean useCounterSlam;
   boolean useGapples;
   boolean usePotions;
   boolean useAxeDisable;
   boolean useBreachSwap;
   boolean useWindBurstChain;
   int aerialLandingChancePercent;
   boolean elytraUnbreakingThree;

   private vc() {
   }

   static vc f(uH var0) {
      vc var1 = new vc();
      uQ var2 = var0.OR();
      var1.enabled = var2.isEnabled();
      var1.skillLevel = var2.Pc();
      var1.aggression = var2.Pd();
      var1.aimSuccessChancePercent = var2.PX();
      var1.stunSlamSuccessChancePercent = var2.PY();
      var1.breachSwapSuccessChancePercent = var2.PZ();
      var1.pearlWindSuccessChancePercent = var2.Qa();
      var1.useGroundPop = var2.Qb();
      var1.usePearls = var2.Hx();
      var1.useElytra = var2.Qc();
      var1.useShieldDefense = var2.Qd();
      var1.useCounterSlam = var2.Qe();
      var1.useGapples = var2.Ph();
      var1.usePotions = var2.Qf();
      var1.useAxeDisable = var2.Qg();
      var1.useBreachSwap = var2.Qh();
      var1.useWindBurstChain = var2.Qi();
      var1.aerialLandingChancePercent = var2.Qj();
      var1.elytraUnbreakingThree = var2.Qk();
      return var1;
   }

   void bc(nM var1) {
      this.enabled = var1.uv();
      this.skillLevel = var1.ux();
      this.aggression = var1.uy();
      this.aimSuccessChancePercent = var1.uz();
      this.stunSlamSuccessChancePercent = var1.uA();
      this.breachSwapSuccessChancePercent = var1.uB();
      this.pearlWindSuccessChancePercent = var1.uC();
      this.useGroundPop = var1.uE();
      this.usePearls = var1.uF();
      this.useElytra = var1.uG();
      this.useShieldDefense = var1.uH();
      this.useCounterSlam = var1.uI();
      this.useGapples = var1.uJ();
      this.usePotions = var1.uK();
      this.useAxeDisable = var1.uL();
      this.useBreachSwap = var1.uM();
      this.useWindBurstChain = var1.uN();
      this.aerialLandingChancePercent = var1.uO();
      this.elytraUnbreakingThree = var1.uw();
   }
}
