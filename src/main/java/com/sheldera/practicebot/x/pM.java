package com.sheldera.practicebot.x;

record pM(double cFl, double cFm, double cFn, double cFo, double cFp, double cFq) {
   public double x() {
      return this.cFl;
   }

   public double y() {
      return this.cFm;
   }

   public double z() {
      return this.cFn;
   }

   public double FT() {
      return this.cFo;
   }

   public double FU() {
      return this.cFp;
   }

   public double FV() {
      return this.cFq;
   }
}
