package com.sheldera.practicebot.x;

record sm(boolean cVU, double cVV, double cVW, double cVX) {
   static sm KN() {
      return new sm(false, Double.NaN, 0.0, 0.0);
   }

   public boolean KO() {
      return this.cVU;
   }

   public double KP() {
      return this.cVV;
   }

   public double KQ() {
      return this.cVW;
   }

   public double KR() {
      return this.cVX;
   }
}
