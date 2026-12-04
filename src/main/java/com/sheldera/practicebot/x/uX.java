package com.sheldera.practicebot.x;

final class uX {
   private boolean enabled;
   int skillLevel;
   int aggression;
   int placeSuccessChancePercent;
   int igniteTimingSuccessChancePercent;
   boolean dro;
   boolean usePearls;
   boolean useGapples;
   boolean useMeleePressure;
   boolean useObsidianPlatform;
   boolean drt;
   boolean usePreCart;
   boolean usePreRail;
   boolean useInstaCart;
   boolean useCrossbow;
   boolean usePearlCart;
   boolean useBlockCart;
   boolean useLedgeCart;
   int preCartFrequencyPercent;
   int preRailFrequencyPercent;
   int instaCartFrequencyPercent;
   int crossbowFrequencyPercent;
   int pearlCartFrequencyPercent;
   int blockCartFrequencyPercent;
   int ledgeCartFrequencyPercent;
   int chainCartFrequencyPercent;
   int defensiveAwarenessPercent;
   boolean infiniteInventory;
   boolean adaptiveMindGames;
   int humanizationPercent;

   private uX() {
   }

   static uX c(uH var0) {
      uX var1 = new uX();
      uK var2 = var0.OS();
      var1.enabled = true;
      var1.skillLevel = var2.Pc();
      var1.aggression = var2.Pd();
      var1.placeSuccessChancePercent = var2.Pe();
      var1.igniteTimingSuccessChancePercent = var2.Pf();
      var1.dro = var2.Pg();
      var1.usePearls = var2.Hx();
      var1.useGapples = var2.Ph();
      var1.useMeleePressure = var2.Pi();
      var1.useObsidianPlatform = var2.Pj();
      var1.drt = var2.Pk();
      var1.usePreCart = var2.Pl();
      var1.usePreRail = var2.Pm();
      var1.useInstaCart = var2.Pn();
      var1.useCrossbow = var2.Po();
      var1.usePearlCart = var2.Pp();
      var1.useBlockCart = var2.Pq();
      var1.useLedgeCart = var2.Pr();
      var1.preCartFrequencyPercent = var2.Pt();
      var1.preRailFrequencyPercent = var2.Pu();
      var1.instaCartFrequencyPercent = var2.Pv();
      var1.crossbowFrequencyPercent = var2.Pw();
      var1.pearlCartFrequencyPercent = var2.Px();
      var1.blockCartFrequencyPercent = var2.Py();
      var1.ledgeCartFrequencyPercent = var2.Pz();
      var1.chainCartFrequencyPercent = var2.PA();
      var1.defensiveAwarenessPercent = var2.PB();
      var1.infiniteInventory = var2.PC();
      var1.adaptiveMindGames = var2.PD();
      var1.humanizationPercent = var2.PE();
      return var1;
   }

   void bc(nM var1) {
      this.enabled = true;
      this.skillLevel = var1.uR();
      this.aggression = var1.uS();
      this.placeSuccessChancePercent = var1.uT();
      this.igniteTimingSuccessChancePercent = var1.uU();
      this.dro = var1.uW();
      this.usePearls = var1.uX();
      this.useGapples = var1.uY();
      this.useMeleePressure = var1.uZ();
      this.useObsidianPlatform = var1.va();
      this.drt = var1.vb();
      this.usePreCart = var1.vc();
      this.usePreRail = var1.vd();
      this.useInstaCart = var1.ve();
      this.useCrossbow = var1.vf();
      this.usePearlCart = var1.vg();
      this.useBlockCart = var1.vh();
      this.useLedgeCart = var1.vi();
      this.preCartFrequencyPercent = var1.vk();
      this.preRailFrequencyPercent = var1.vl();
      this.instaCartFrequencyPercent = var1.vm();
      this.crossbowFrequencyPercent = var1.vn();
      this.pearlCartFrequencyPercent = var1.vo();
      this.blockCartFrequencyPercent = var1.vp();
      this.ledgeCartFrequencyPercent = var1.vq();
      this.chainCartFrequencyPercent = var1.vr();
      this.defensiveAwarenessPercent = var1.vs();
      this.infiniteInventory = var1.vt();
      this.adaptiveMindGames = var1.vv();
      this.humanizationPercent = var1.vw();
   }
}
