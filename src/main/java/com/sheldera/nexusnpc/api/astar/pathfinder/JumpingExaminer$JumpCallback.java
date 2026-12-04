package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

class JumpingExaminer$JumpCallback implements PathPoint$PathCallback {
   private final Vector avb;
   private boolean avc;

   public JumpingExaminer$JumpCallback(Vector var1) {
      this.avb = var1;
   }

   @Override
   public void b(NPC var1, Block var2) {
      this.avc = true;
   }

   @Override
   public void a(NPC var1, Block var2, List<Block> var3, int var4) {
      if (this.avc && !(var1.jw().getLocation().toVector().distance(this.avb) > 0.2)) {
         this.avc = false;
         var1.jw().setVelocity(var1.jw().getVelocity().setY(0.42));
      }
   }
}
