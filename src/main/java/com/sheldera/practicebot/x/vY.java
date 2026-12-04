package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.block.Block;

record vY(UUID dJD, int dJE, int dJF, int dJG) {
   static vY ba(Block var0) {
      return new vY(var0.getWorld().getUID(), var0.getX(), var0.getY(), var0.getZ());
   }

   public UUID Da() {
      return this.dJD;
   }

   public int Gp() {
      return this.dJE;
   }

   public int Gq() {
      return this.dJF;
   }

   public int Gr() {
      return this.dJG;
   }
}
