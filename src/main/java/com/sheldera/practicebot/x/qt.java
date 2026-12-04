package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.Location;

record qt(
   String cIQ,
   String cIR,
   String cIS,
   String cIT,
   boolean cIU,
   boolean cIV,
   boolean cIW,
   UUID cIX,
   Location cIY,
   boolean cIZ,
   boolean cJa,
   boolean cJb,
   boolean cJc,
   double cJd,
   boolean cJe,
   boolean cJf,
   boolean cJg,
   boolean cJh,
   int cJi,
   long cJj,
   long cJk
) {
   public String GD() {
      return this.cIQ;
   }

   public String GE() {
      return this.cIR;
   }

   public String fX() {
      return this.cIS;
   }

   public String GF() {
      return this.cIT;
   }

   public boolean GG() {
      return this.cIU;
   }

   public boolean GH() {
      return this.cIV;
   }

   public boolean frozen() {
      return this.cIW;
   }

   public UUID GI() {
      return this.cIX;
   }

   public Location DY() {
      return this.cIY;
   }

   public boolean Ga() {
      return this.cIZ;
   }

   public boolean GJ() {
      return this.cJa;
   }

   public boolean GK() {
      return this.cJb;
   }

   public boolean GL() {
      return this.cJc;
   }

   public double GM() {
      return this.cJd;
   }

   public boolean GN() {
      return this.cJe;
   }

   public boolean GO() {
      return this.cJf;
   }

   public boolean GP() {
      return this.cJg;
   }

   public boolean GQ() {
      return this.cJh;
   }

   public int GR() {
      return this.cJi;
   }

   public long GS() {
      return this.cJj;
   }

   public long warmupTicks() {
      return this.cJk;
   }
}
