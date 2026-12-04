package com.sheldera.practicebot.x;

final class vh {
   private boolean enabled;
   int skillLevel;
   int aggression;
   int bowAccuracyPercent;
   boolean useBow;
   boolean useCrossbow;
   boolean useLava;
   boolean useWater;
   boolean useWebs;
   boolean useGapples;
   boolean useAxeDisable;
   boolean useShieldStun;
   int webTrapFrequencyPercent;
   int webLavaComboFrequencyPercent;
   private int fullBoxFrequencyPercent;
   int meleeAccuracyPercent;
   int rangedFrequencyPercent;
   boolean adaptiveMindGames;
   boolean useShieldDefense;
   boolean infiniteInventory;
   boolean rageEnabled;

   private vh() {
   }

   static vh h(uH var0) {
      vh var1 = new vh();
      uS var2 = var0.OT();
      var1.enabled = true;
      var1.skillLevel = var2.Pc();
      var1.aggression = var2.Pd();
      var1.bowAccuracyPercent = var2.Qm();
      var1.useBow = var2.Qn();
      var1.useCrossbow = var2.Po();
      var1.useLava = var2.Qo();
      var1.useWater = var2.Qp();
      var1.useWebs = var2.Qq();
      var1.useGapples = var2.Ph();
      var1.useAxeDisable = var2.Qg();
      var1.useShieldStun = var2.Qr();
      var1.webTrapFrequencyPercent = var2.Qs();
      var1.webLavaComboFrequencyPercent = var2.Qt();
      var1.fullBoxFrequencyPercent = 0;
      var1.meleeAccuracyPercent = var2.Qv();
      var1.rangedFrequencyPercent = var2.Qw();
      var1.adaptiveMindGames = var2.PD();
      var1.useShieldDefense = var2.Qd();
      var1.infiniteInventory = var2.PC();
      var1.rageEnabled = var2.Qx();
      return var1;
   }

   void bc(nM var1) {
      this.enabled = true;
      this.skillLevel = var1.vz();
      this.aggression = var1.vA();
      this.bowAccuracyPercent = var1.vB();
      this.useBow = var1.vD();
      this.useCrossbow = var1.vE();
      this.useLava = var1.vF();
      this.useWater = var1.vG();
      this.useWebs = var1.vH();
      this.useGapples = var1.vI();
      this.useAxeDisable = var1.vJ();
      this.useShieldStun = var1.vK();
      this.webTrapFrequencyPercent = var1.vL();
      this.webLavaComboFrequencyPercent = var1.vM();
      this.fullBoxFrequencyPercent = 0;
      this.meleeAccuracyPercent = var1.vO();
      this.rangedFrequencyPercent = var1.vP();
      this.adaptiveMindGames = var1.vQ();
      this.useShieldDefense = var1.vR();
      this.infiniteInventory = var1.vS();
      this.rageEnabled = var1.vT();
   }
}
