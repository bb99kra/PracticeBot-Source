package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$PassableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import org.bukkit.Material;
import org.bukkit.util.Vector;

class hn implements BlockExaminer {
   hn(hm var1, NavigatorParameters var2) {
      this.bic = var2;
   }

   @Override
   public float b(BlockSource var1, PathPoint var2) {
      Vector var3 = var2.ke();
      Material var4 = var1.q(var3.getBlockX(), var3.getBlockY() + 1, var3.getBlockZ());
      return !this.bic.iP() || !MinecraftBlockExaminer.b(var4) && !MinecraftBlockExaminer.c(var1.c(var3), var1.a(var3)) ? 0.0F : 2.0F;
   }

   @Override
   public BlockExaminer$PassableState c(BlockSource var1, PathPoint var2) {
      return BlockExaminer$PassableState.IGNORE;
   }
}
