package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;

record tF(Location dlj, Block dlk, BlockFace dll, long dlm) {

   public Location Np() {
      return this.dlj;
   }

   public Block Ns() {
      return this.dlk;
   }

   public BlockFace Nt() {
      return this.dll;
   }

   public long CB() {
      return this.dlm;
   }
}
