package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import org.bukkit.block.Block;

class MinecraftBlockExaminer$LadderClimber implements PathPoint$PathCallback {
   boolean avC;

   MinecraftBlockExaminer$LadderClimber(MinecraftBlockExaminer var1) {
      this.avD = var1;
      this.avC = false;
   }

   @Override
   public void a(NPC var1, Block var2, List<Block> var3, int var4) {
      if (!this.avC && !var1.mU().b(avE, false)) {
         var1.jn().iK().a(new MinecraftBlockExaminer$LadderClimber$1(this, var4, var3, var1));
         var1.jn().iK().a(var1x -> {
            var1.mU().a(avE, false);
            var1.setSneaking(false);
         });
         this.avC = true;
      } else {
         this.avC = true;
      }
   }
}
