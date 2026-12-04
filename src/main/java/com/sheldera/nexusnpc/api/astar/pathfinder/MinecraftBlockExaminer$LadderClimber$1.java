package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;

class MinecraftBlockExaminer$LadderClimber$1 implements Runnable {
   Location avF;
   boolean avG;

   MinecraftBlockExaminer$LadderClimber$1(MinecraftBlockExaminer$LadderClimber var1, int var2, List var3, NPC var4) {
      this.avH = var2;
      this.avI = var3;
      this.avJ = var4;
      this.avK = var1;
      this.avF = new Location(null, 0.0, 0.0, 0.0);
   }

   private boolean h(Material var1) {
      return var1.name().contains(avL);
   }

   @Override
   public void run() {
      if (this.avH + 1 < this.avI.size()) {
         Location var1 = this.avJ.jw().getLocation(this.avF);
         Material var2 = var1.getBlock().getType();
         Block var3 = (Block)this.avI.get(this.avH + 1);
         Block var4 = (Block)this.avI.get(this.avH);
         if (!this.avK.avD.c(var2) && !this.avK.avD.c(var1.getBlock().getRelative(BlockFace.DOWN).getType()) && !this.h(var3.getType())) {
            if (this.avG) {
               this.avJ.setSneaking(this.avG = false);
            }
         } else if (var3.getY() > var4.getY()) {
            this.avJ.jw().setVelocity(this.avJ.jw().getVelocity().setY(0.3));
            if (this.avG) {
               this.avJ.setSneaking(this.avG = false);
            }
         } else if (!this.h(var2) && !this.h(var3.getType())) {
            if (var3.getY() < var4.getY()) {
               this.avJ.jw().setVelocity(this.avJ.jw().getVelocity().setY(-0.2));
            }
         } else if (var1.distance(var3.getLocation().add(0.5, 1.0, 0.5)) < 0.4) {
            this.avJ.setSneaking(this.avG = true);
         }
      }
   }
}
