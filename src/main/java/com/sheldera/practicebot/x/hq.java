package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$PassableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class hq implements BlockExaminer {
   private double big;
   private double bih;

   public hq(Entity var1) {
      if (var1 != null) {
         this.big = lc.p(var1);
         this.bih = lc.getWidth(var1);
      }
   }

   @Override
   public float b(BlockSource var1, PathPoint var2) {
      return 0.0F;
   }

   @Override
   public BlockExaminer$PassableState c(BlockSource var1, PathPoint var2) {
      Vector var3 = var2.ke();
      Material var4 = var1.q(var3.getBlockX(), var3.getBlockY() + 1, var3.getBlockZ());
      Material var5 = var1.q(var3.getBlockX(), var3.getBlockY() - 1, var3.getBlockZ());
      if (!MinecraftBlockExaminer.a(var4) && MinecraftBlockExaminer.e(var5)) {
         BoundingBox var6 = var1.p(var3.getBlockX(), var3.getBlockY() + 1, var3.getBlockZ());
         BoundingBox var7 = var1.p(var3.getBlockX(), var3.getBlockY() - 1, var3.getBlockZ());
         if (var6 == null || var7 == null) {
            return BlockExaminer$PassableState.IGNORE;
         }

         float var8 = (float)(var6.aIs - var7.aIp);
         if (var8 < this.big) {
            return BlockExaminer$PassableState.IMPASSABLE;
         }
      }

      return BlockExaminer$PassableState.IGNORE;
   }
}
