package com.sheldera.practicebot.x;

import org.bukkit.util.Vector;

record sz(Vector cXR, double cXS, double cXT) {
   public Vector Ls() {
      return this.cXR;
   }

   public double Lt() {
      return this.cXS;
   }

   public double Lu() {
      return this.cXT;
   }
}
