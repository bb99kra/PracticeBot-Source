package com.sheldera.practicebot.x;

final class vd {
   boolean lookAtTarget;
   boolean followTarget;
   boolean caH;
   boolean caI;
   boolean caJ;
   boolean caK;
   boolean caN;
   boolean drd;
   long dre;
   long caQ;
   boolean caR;
   boolean caS;
   boolean caF;
   boolean strafe;
   boolean wTap;
   boolean sTap;
   boolean crits;
   boolean shieldBreaker;
   boolean retreat;
   int reachMode;
   int aggression;
   int critChance;
   int critSpeed;
   boolean gappleEnabled;
   double gappleHealthHearts;
   int potionMode;

   private vd() {
   }

   static vd g(uH var0) {
      vd var1 = new vd();
      uJ var2 = var0.ON();
      uL var3 = var0.OO();
      var1.lookAtTarget = var2.OX();
      var1.followTarget = var2.OY();
      var1.caH = var2.tY();
      var1.caI = var2.tZ();
      var1.caJ = var2.ua();
      var1.caK = var2.ub();
      var1.caN = var2.ue();
      var1.drd = var2.OZ();
      var1.dre = var2.Pa();
      var1.caQ = var2.uh();
      var1.caR = var2.ui();
      var1.caS = var2.uj();
      var1.caF = var2.tO();
      var1.strafe = var3.PF();
      var1.wTap = var3.PG();
      var1.sTap = var3.PH();
      var1.crits = var3.PI();
      var1.shieldBreaker = var3.PJ();
      var1.retreat = var3.PK();
      var1.reachMode = var3.PL();
      var1.aggression = var3.Pd();
      var1.critChance = var3.PM();
      var1.critSpeed = var3.PN();
      var1.gappleEnabled = var3.PO();
      var1.gappleHealthHearts = var3.PP();
      var1.potionMode = var3.PQ();
      return var1;
   }

   void bc(nM var1) {
      this.lookAtTarget = var1.tN();
      this.followTarget = var1.tX();
      this.caH = var1.tY();
      this.caI = var1.tZ();
      this.caJ = var1.ua();
      this.caK = var1.ub();
      this.caN = var1.ue();
      this.drd = var1.uf();
      this.dre = var1.ug();
      this.caQ = var1.uh();
      this.caR = var1.ui();
      this.caS = var1.uj();
      this.caF = var1.tO();
      this.strafe = var1.wu();
      this.wTap = var1.wv();
      this.sTap = var1.ww();
      this.crits = var1.wx();
      this.shieldBreaker = var1.wy();
      this.retreat = var1.wz();
      this.reachMode = var1.wL();
      this.aggression = var1.wM();
      this.critChance = var1.wN();
      this.critSpeed = var1.wO();
      this.gappleEnabled = var1.wA();
      this.gappleHealthHearts = var1.wC();
      this.potionMode = var1.wD();
   }
}
