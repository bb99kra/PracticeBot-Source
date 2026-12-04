package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Bisected;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Bisected.Half;
import org.bukkit.material.Door;

public class DoorExaminer implements BlockExaminer {
   @Override
   public float b(BlockSource var1, PathPoint var2) {
      return 0.0F;
   }

   @Override
   public BlockExaminer$PassableState c(BlockSource var1, PathPoint var2) {
      Material var3 = var1.c(var2.ke());
      if ((!MinecraftBlockExaminer.f(var3) || !a(var1.a(var2.ke()))) && !MinecraftBlockExaminer.g(var3)) {
         return BlockExaminer$PassableState.IGNORE;
      } else {
         var2.a(new DoorExaminer$DoorOpener());
         return BlockExaminer$PassableState.PASSABLE;
      }
   }

   static Block a(Block var0) {
      if (SpigotUtil.oG()) {
         BlockData var4 = var0.getBlockData();
         if (!(var4 instanceof Bisected)) {
            return var0;
         } else {
            return ((Bisected)var4).getHalf() == Half.BOTTOM ? var0 : var0.getRelative(BlockFace.DOWN);
         }
      } else if (!(var0.getState().getData() instanceof Door var2)) {
         return var0;
      } else {
         boolean var3 = !var2.isTopHalf();
         return var3 ? var0 : var0.getRelative(BlockFace.DOWN);
      }
   }

   private static boolean a(BlockData var0) {
      return !(var0 instanceof Bisected) ? false : ((Bisected)var0).getHalf() == Half.BOTTOM;
   }
}
