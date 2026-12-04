package com.sheldera.practicebot.x;

import org.bukkit.util.Vector;

record oH(Vector cyD, double cyE) {
   oH(Vector cyD, double cyE) {
      cyD = cyD.clone().setY(0.0).normalize();
      cyE = oE.d(cyE, 0.8, 2.25);
      this.cyD = cyD;
      this.cyE = cyE;
   }

   public Vector Dp() {
      return this.cyD.clone();
   }

   public double Dq() {
      return this.cyE;
   }
}
