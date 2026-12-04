package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.util.BoundingBox;

record tD(Block dlf, Location dlg) {

   double No() {
      BoundingBox var1 = this.dlf == null ? null : this.dlf.getBoundingBox();
      return var1 == null ? Double.POSITIVE_INFINITY : var1.getMinY() - 1.8 - 0.04;
   }

   public Block JI() {
      return this.dlf;
   }

   public Location Np() {
      return this.dlg;
   }
}
