package com.sheldera.practicebot.x;

public class lm {
   private final String bMs;
   private final float bMt;
   private final float bMu;

   public lm(String var1, float var2, float var3) {
      this.bMu = var3;
      this.bMt = var2;
      this.bMs = var1;
   }

   public String jx() {
      return this.bMs;
   }

   public float qA() {
      return this.bMt;
   }

   public float sV() {
      return this.bMu;
   }

   public String sB() {
      return this.bMs + ';' + this.bMt + ';' + this.bMu;
   }

   @Override
   public String toString() {
      return bMv + this.bMs + bMw + this.bMt + bMx + this.bMu + bMy;
   }
}
