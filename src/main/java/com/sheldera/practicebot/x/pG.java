package com.sheldera.practicebot.x;

public record pG(pO cEL, boolean cEM, boolean cEN, boolean cEO, boolean cEP, boolean cEQ, boolean cER, long cES) {
   public pG(pO cEL, boolean cEM, boolean cEN, boolean cEO, boolean cEP, boolean cEQ, boolean cER, long cES) {
      if (cES < 0L) {
         throw new IllegalArgumentException("nowTick cannot be negative");
      } else {
         this.cEL = cEL;
         this.cEM = cEM;
         this.cEN = cEN;
         this.cEO = cEO;
         this.cEP = cEP;
         this.cEQ = cEQ;
         this.cER = cER;
         this.cES = cES;
      }
   }

   public pO Fu() {
      return this.cEL;
   }

   public boolean Fv() {
      return this.cEM;
   }

   public boolean Fw() {
      return this.cEN;
   }

   public boolean Fx() {
      return this.cEO;
   }

   public boolean Fy() {
      return this.cEP;
   }

   public boolean Fz() {
      return this.cEQ;
   }

   public boolean FA() {
      return this.cER;
   }

   public long FB() {
      return this.cES;
   }
}
