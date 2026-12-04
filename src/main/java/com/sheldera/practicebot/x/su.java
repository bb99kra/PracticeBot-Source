package com.sheldera.practicebot.x;

import org.bukkit.Location;

record su(Location cXb, double cXc, double cXd) {
   su au(double var1) {
      return new su(this.cXb, this.cXc, var1);
   }

   public Location Lh() {
      return this.cXb;
   }

   public double Li() {
      return this.cXc;
   }

   public double Dk() {
      return this.cXd;
   }
}
