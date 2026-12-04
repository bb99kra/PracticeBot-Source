package com.sheldera.practicebot.x;

final class va {
   boolean lookAtTarget;
   boolean followTarget;
   boolean caH;
   boolean caI;
   boolean caJ;
   boolean caK;
   boolean caL;
   boolean caN;
   boolean drd;
   long dre;
   long caQ;
   boolean caR;
   boolean caS;

   private va() {
   }

   static va e(uH var0) {
      va var1 = new va();
      uJ var2 = var0.ON();
      var1.lookAtTarget = var2.OX();
      var1.followTarget = var2.OY();
      var1.caH = var2.tY();
      var1.caI = var2.tZ();
      var1.caJ = var2.ua();
      var1.caK = var2.ub();
      var1.caL = var2.uc();
      var1.caN = var2.ue();
      var1.drd = var2.OZ();
      var1.dre = var2.Pa();
      var1.caQ = var2.uh();
      var1.caR = var2.ui();
      var1.caS = var2.uj();
      return var1;
   }

   void bc(nM var1) {
      this.lookAtTarget = var1.tN();
      this.followTarget = var1.tX();
      this.caH = var1.tY();
      this.caI = var1.tZ();
      this.caJ = var1.ua();
      this.caK = var1.ub();
      this.caL = var1.uc();
      this.caN = var1.ue();
      this.drd = var1.uf();
      this.dre = var1.ug();
      this.caQ = var1.uh();
      this.caR = var1.ui();
      this.caS = var1.uj();
   }
}
