package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

record vD(Block dDl, Location dDm, Vector dDn, int dDo, boolean dDp) {
   public Block QW() {
      return this.dDl;
   }

   public Location QX() {
      return this.dDm;
   }

   public Vector QY() {
      return this.dDn;
   }

   public int QZ() {
      return this.dDo;
   }

   public boolean NL() {
      return this.dDp;
   }
}
