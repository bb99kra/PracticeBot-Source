package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;

record pW(Block cGd, BlockFace cGe, Location cGf) {
   public Block Gm() {
      return this.cGd;
   }

   public BlockFace Gn() {
      return this.cGe;
   }

   public Location Gs() {
      return this.cGf;
   }
}
