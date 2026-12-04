package com.sheldera.practicebot.x;

import java.util.UUID;

record qu(
   String cJl, String cJm, String cJn, UUID cJo, UUID cJp, double cJq, double cJr, String cJs, double cJt, double cJu, double cJv, String cJw, boolean cJx
) {
   public String GD() {
      return this.cJl;
   }

   public String fX() {
      return this.cJm;
   }

   public String GF() {
      return this.cJn;
   }

   public UUID GT() {
      return this.cJo;
   }

   public UUID GI() {
      return this.cJp;
   }

   public double En() {
      return this.cJq;
   }

   public double GU() {
      return this.cJr;
   }

   public String GV() {
      return this.cJs;
   }

   public double x() {
      return this.cJt;
   }

   public double y() {
      return this.cJu;
   }

   public double z() {
      return this.cJv;
   }

   public String GE() {
      return this.cJw;
   }

   public boolean frozen() {
      return this.cJx;
   }
}
