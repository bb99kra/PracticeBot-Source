package com.sheldera.practicebot.x;

record tX(tT doi, tX doj, double dok, double dol, int dom) {
   public tT NP() {
      return this.doi;
   }

   public tX NQ() {
      return this.doj;
   }

   public double NR() {
      return this.dok;
   }

   public double NS() {
      return this.dol;
   }

   public int NT() {
      return this.dom;
   }
}
