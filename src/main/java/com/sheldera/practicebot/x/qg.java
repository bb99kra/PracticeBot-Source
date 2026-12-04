package com.sheldera.practicebot.x;

public record qg(double cHn, double cHo, double cHp) {
   public qg(double cHn, double cHo, double cHp) {
      if (Double.isFinite(cHn) && Double.isFinite(cHo) && Double.isFinite(cHp)) {
         this.cHn = cHn;
         this.cHo = cHo;
         this.cHp = cHp;
      } else {
         throw new IllegalArgumentException("combat gaze point must be finite");
      }
   }

   public double x() {
      return this.cHn;
   }

   public double y() {
      return this.cHo;
   }

   public double z() {
      return this.cHp;
   }
}
