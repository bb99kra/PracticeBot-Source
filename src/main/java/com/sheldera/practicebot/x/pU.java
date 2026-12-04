package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.block.Block;

record pU(UUID cFW, int cFX, int cFY, int cFZ) {
   static pU o(Block var0) {
      return new pU(var0.getWorld().getUID(), var0.getX(), var0.getY(), var0.getZ());
   }

   public UUID Da() {
      return this.cFW;
   }

   public int Gp() {
      return this.cFX;
   }

   public int Gq() {
      return this.cFY;
   }

   public int Gr() {
      return this.cFZ;
   }
}
