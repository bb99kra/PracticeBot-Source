package com.sheldera.practicebot.x;

record tP(float dnC, float dnD, int dnE, double dnF) {
   public float yaw() {
      return this.dnC;
   }

   public float pitch() {
      return this.dnD;
   }

   public int NE() {
      return this.dnE;
   }

   public double NF() {
      return this.dnF;
   }
}
