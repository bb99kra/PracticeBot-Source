package com.sheldera.practicebot.x;

public record os(String cwz, String cwA, String suffix, String cwB, boolean cwC) {
   public os(String var1, String var2, String var3) {
      this(var1, var2, var3, (var2 == null ? "" : var2) + var1 + (var3 == null ? "" : var3), false);
   }

   public os(String cwz, String cwA, String suffix, String cwB, boolean cwC) {
      if (cwz != null && !cwz.isBlank() && cwz.length() <= 16) {
         cwA = cwA == null ? "" : cwA;
         suffix = suffix == null ? "" : suffix;
         cwB = cwB == null ? cwA + cwz + suffix : cwB;
         this.cwz = cwz;
         this.cwA = cwA;
         this.suffix = suffix;
         this.cwB = cwB;
         this.cwC = cwC;
      } else {
         throw new IllegalArgumentException("Profile name must contain 1-16 visible characters");
      }
   }

   public boolean CW() {
      return this.cwC || !this.cwA.isEmpty() || !this.suffix.isEmpty();
   }

   public String displayName() {
      return this.cwA + this.cwz + this.suffix;
   }

   os dh(String var1) {
      return new os(this.cwz, this.cwA, this.suffix, var1, true);
   }

   os di(String var1) {
      return new os(this.cwz, this.cwA, this.suffix, var1, this.cwC);
   }

   public String CX() {
      return this.cwz;
   }

   public String prefix() {
      return this.cwA;
   }

   public String CY() {
      return this.cwB;
   }

   public boolean CZ() {
      return this.cwC;
   }
}
