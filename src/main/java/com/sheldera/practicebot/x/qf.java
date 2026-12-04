package com.sheldera.practicebot.x;

public record qf(double cHk, double cHl, double cHm) {
   public qf(double cHk, double cHl, double cHm) {
      if (Double.isFinite(cHk)
         && !(cHk < -1.0)
         && !(cHk > 1.0)
         && Double.isFinite(cHl)
         && !(cHl < 0.0)
         && !(cHl > 1.0)
         && Double.isFinite(cHm)
         && !(cHm < -1.0)
         && !(cHm > 1.0)) {
         this.cHk = cHk;
         this.cHl = cHl;
         this.cHm = cHm;
      } else {
         throw new IllegalArgumentException("combat gaze anchor is out of bounds");
      }
   }

   public double Gw() {
      return this.cHk;
   }

   public double Gx() {
      return this.cHl;
   }

   public double Gy() {
      return this.cHm;
   }
}
