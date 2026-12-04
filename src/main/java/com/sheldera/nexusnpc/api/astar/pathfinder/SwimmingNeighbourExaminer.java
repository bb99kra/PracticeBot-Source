package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;
import org.bukkit.util.Vector;

public class SwimmingNeighbourExaminer implements BlockExaminer$ReplacementNeighbourGenerator {
   private boolean avS;

   private void a(BlockSource var1, PathPoint var2, List<PathPoint> var3, int var4, int var5, int var6, int var7, int var8) {
      if (var1.B(var5)) {
         if (this.b(var1, var4 + var7, var5, var6)) {
            if (this.b(var1, var4, var5, var6 + var8)) {
               if (this.b(var1, var4 + var7, var5, var6 + var8)) {
                  var3.add(var2.r(var4 + var7, var5, var6 + var8));
               }
            }
         }
      }
   }

   private void a(BlockSource var1, PathPoint var2, List<PathPoint> var3, int var4, int var5, int var6) {
      if (var1.B(var5)) {
         if (this.b(var1, var4, var5, var6)) {
            var3.add(var2.r(var4, var5, var6));
         }
      }
   }

   @Override
   public BlockExaminer$StandableState a(BlockSource var1, PathPoint var2) {
      return BlockExaminer$StandableState.STANDABLE;
   }

   @Override
   public float b(BlockSource var1, PathPoint var2) {
      return 0.0F;
   }

   @Override
   public List<PathPoint> d(BlockSource var1, PathPoint var2) {
      if (this.c(var1, var2) != BlockExaminer$PassableState.PASSABLE) {
         return Collections.emptyList();
      } else {
         Vector var3 = var2.ke();
         int var4 = var3.getBlockX();
         int var5 = var3.getBlockY();
         int var6 = var3.getBlockZ();
         ArrayList var7 = new ArrayList(10);
         this.a(var1, var2, var7, var4 + 1, var5, var6);
         this.a(var1, var2, var7, var4 - 1, var5, var6);
         this.a(var1, var2, var7, var4, var5, var6 + 1);
         this.a(var1, var2, var7, var4, var5, var6 - 1);
         this.a(var1, var2, var7, var4, var5 + 1, var6);
         this.a(var1, var2, var7, var4, var5 - 1, var6);
         this.a(var1, var2, var7, var4, var5, var6, 1, 1);
         this.a(var1, var2, var7, var4, var5, var6, 1, -1);
         this.a(var1, var2, var7, var4, var5, var6, -1, 1);
         this.a(var1, var2, var7, var4, var5, var6, -1, -1);
         return var7;
      }
   }

   @Override
   public BlockExaminer$PassableState c(BlockSource var1, PathPoint var2) {
      Vector var3 = var2.ke();
      if (!var1.B(var3.getBlockY())) {
         return BlockExaminer$PassableState.IMPASSABLE;
      } else {
         return this.b(var1, var3.getBlockX(), var3.getBlockY(), var3.getBlockZ())
            ? BlockExaminer$PassableState.PASSABLE
            : BlockExaminer$PassableState.IMPASSABLE;
      }
   }

   private boolean b(BlockSource var1, int var2, int var3, int var4) {
      Material var5 = var1.q(var2, var3, var4);
      BlockData var6 = var1.o(var2, var3, var4);
      if (!MinecraftBlockExaminer.c(var5, var6)) {
         return false;
      } else {
         return MinecraftBlockExaminer.b(var5) ? this.i(var5) : true;
      }
   }

   private boolean i(Material var1) {
      return var1 != Material.LAVA && (SpigotUtil.oG() || var1 != Material.valueOf(avW))
         ? var1 == Material.WATER || !SpigotUtil.oG() && var1 == Material.valueOf(avX)
         : this.avS;
   }

   public void x(boolean var1) {
      this.avS = var1;
   }
}
