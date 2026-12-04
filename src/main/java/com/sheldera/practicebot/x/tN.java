package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.util.BoundingBox;

record tN(Block dnx, BoundingBox dny, Location dnz) {

   public Block JI() {
      return this.dnx;
   }

   public BoundingBox NC() {
      return this.dny;
   }

   public Location Np() {
      return this.dnz;
   }
}
