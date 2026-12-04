package com.sheldera.practicebot.x;

record rn(int cPg, rm cPh, rm cPi) {

   public int IO() {
      return this.cPg;
   }

   public rm IP() {
      return this.cPh;
   }

   public rm IQ() {
      return this.cPi;
   }
}
