package com.sheldera.practicebot.x;

public record pa(double cDd, double cDe, double cDf, double cDg, boolean cDh, boolean cDi, boolean cDj, boolean cDk, boolean cDl, boolean cDm, boolean cDn) {
   public pa(double cDd, double cDe, double cDf, double cDg, boolean cDh, boolean cDi, boolean cDj, boolean cDk, boolean cDl, boolean cDm, boolean cDn) {
      oY.b(cDd, "health");
      oY.b(cDe, "absorption");
      oY.b(cDf, "predictedIncomingDamage");
      oY.b(cDg, "distance");
      this.cDd = cDd;
      this.cDe = cDe;
      this.cDf = cDf;
      this.cDg = cDg;
      this.cDh = cDh;
      this.cDi = cDi;
      this.cDj = cDj;
      this.cDk = cDk;
      this.cDl = cDl;
      this.cDm = cDm;
      this.cDn = cDn;
   }

   public double En() {
      return this.cDd;
   }

   public double Eo() {
      return this.cDe;
   }

   public double Ep() {
      return this.cDf;
   }

   public double cZ() {
      return this.cDg;
   }

   public boolean Eq() {
      return this.cDh;
   }

   public boolean Er() {
      return this.cDi;
   }

   public boolean Es() {
      return this.cDj;
   }

   public boolean Et() {
      return this.cDk;
   }

   public boolean Eu() {
      return this.cDl;
   }

   public boolean Ev() {
      return this.cDm;
   }

   public boolean Ew() {
      return this.cDn;
   }
}
