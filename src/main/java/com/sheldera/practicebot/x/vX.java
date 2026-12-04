package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;

record vX(vZ dJx, Block dJy, wb dJz, Location dJA, Material dJB, BlockData dJC) {
   vX(vZ dJx, Block dJy, wb dJz, Location dJA, Material dJB, BlockData dJC) {
      dJA = dJA == null ? null : dJA.clone();
      this.dJx = dJx;
      this.dJy = dJy;
      this.dJz = dJz;
      this.dJA = dJA;
      this.dJB = dJB;
      this.dJC = dJC;
   }

   public Location Ge() {
      return this.dJA == null ? null : this.dJA.clone();
   }

   public vZ Ru() {
      return this.dJx;
   }

   public Block Gl() {
      return this.dJy;
   }

   public wb Rv() {
      return this.dJz;
   }

   public Material Go() {
      return this.dJB;
   }

   public BlockData Gg() {
      return this.dJC;
   }
}
