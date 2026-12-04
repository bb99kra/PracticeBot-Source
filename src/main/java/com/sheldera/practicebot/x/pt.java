package com.sheldera.practicebot.x;

public record pt(boolean cEk, int cEl, int cEm, double cEn, long cEo) {
   public pt(boolean cEk, int cEl, int cEm, double cEn, long cEo) {
      if (cEl < 0 || cEm < 0 || cEm > cEl) {
         throw new IllegalArgumentException("invalid cart counts");
      } else if (!Double.isFinite(cEn) || cEn < 0.0) {
         throw new IllegalArgumentException("damage must be finite and non-negative");
      } else if (cEo < 0L) {
         throw new IllegalArgumentException("expiresAt cannot be negative");
      } else {
         this.cEk = cEk;
         this.cEl = cEl;
         this.cEm = cEm;
         this.cEn = cEn;
         this.cEo = cEo;
      }
   }

   public boolean Fl() {
      return this.cEk;
   }

   public int Fm() {
      return this.cEl;
   }

   public int Fn() {
      return this.cEm;
   }

   public double Fo() {
      return this.cEn;
   }

   public long Fp() {
      return this.cEo;
   }
}
