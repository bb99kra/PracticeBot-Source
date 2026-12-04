package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.util.BoundingBox;

record oO(Location czs, Location czt, BoundingBox czu, Location czv, BoundingBox czw, pM czx) {

   public Location DD() {
      return this.czs;
   }

   public Location DE() {
      return this.czt;
   }

   public BoundingBox DF() {
      return this.czu;
   }

   public Location DG() {
      return this.czv;
   }

   public BoundingBox DH() {
      return this.czw;
   }

   public pM DI() {
      return this.czx;
   }
}
