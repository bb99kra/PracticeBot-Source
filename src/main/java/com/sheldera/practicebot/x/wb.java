package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;

record wb(Block dJN, BlockFace dJO, Location dJP) {
   public Block Gm() {
      return this.dJN;
   }

   public BlockFace Gn() {
      return this.dJO;
   }

   public Location Gs() {
      return this.dJP;
   }
}
