package com.sheldera.practicebot.x;

record vG(double dDs, double dDt, boolean dDu) {
   public double GA() {
      return this.dDs;
   }

   public double Gw() {
      return this.dDt;
   }

   public boolean GB() {
      return this.dDu;
   }
}
