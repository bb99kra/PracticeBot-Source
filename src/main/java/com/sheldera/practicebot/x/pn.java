package com.sheldera.practicebot.x;

import java.util.Objects;

public record pn(int cDR, int cDS, int cDT, int cDU, int cDV, int cDW, int cDX, int cDY, int cDZ, int cEa, double cEb) {
   public pn(int cDR, int cDS, int cDT, int cDU, int cDV, int cDW, int cDX, int cDY, int cDZ, int cEa, double cEb) {
      cDR = pk.cx(cDR);
      cDS = pk.cx(cDS);
      pk.c(cDT, cDU, "reaction");
      pk.c(cDV, cDW, "aim");
      pk.c(cDX, cDY, "cadence");
      pk.c(cDZ, cEa, "recovery");
      if (Double.isFinite(cEb) && !(cEb < 0.0) && !(cEb > 1.0)) {
         this.cDR = cDR;
         this.cDS = cDS;
         this.cDT = cDT;
         this.cDU = cDU;
         this.cDV = cDV;
         this.cDW = cDW;
         this.cDX = cDX;
         this.cDY = cDY;
         this.cDZ = cDZ;
         this.cEa = cEa;
         this.cEb = cEb;
      } else {
         throw new IllegalArgumentException("baseSuccessRate must be in [0, 1]");
      }
   }

   public double e(pO var1) {
      Objects.requireNonNull(var1, "technique");

      double var2 = switch (var1) {
         case PRE_CART -> 0.0;
         case PRE_RAIL -> 0.015;
         case INSTA -> 0.035;
         case XBOW -> 0.02;
         case PEARL_CART -> 0.05;
         case BLOCK_CART -> 0.025;
         case LEDGE -> 0.03;
         case CHAIN -> 0.055;
      };
      return Math.max(0.0, Math.min(1.0, this.cEb - var2));
   }

   public int skillLevel() {
      return this.cDR;
   }

   public int aggression() {
      return this.cDS;
   }

   public int EV() {
      return this.cDT;
   }

   public int EW() {
      return this.cDU;
   }

   public int EX() {
      return this.cDV;
   }

   public int EY() {
      return this.cDW;
   }

   public int EZ() {
      return this.cDX;
   }

   public int Fa() {
      return this.cDY;
   }

   public int Fb() {
      return this.cDZ;
   }

   public int Fc() {
      return this.cEa;
   }

   public double Fd() {
      return this.cEb;
   }
}
