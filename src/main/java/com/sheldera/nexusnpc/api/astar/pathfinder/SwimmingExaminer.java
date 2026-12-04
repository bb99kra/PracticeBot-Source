package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.Material;
import org.bukkit.util.Vector;

public class SwimmingExaminer implements BlockExaminer {
   private boolean avS;
   private static final Vector avT = new Vector(0, 1, 0);

   @Override
   public BlockExaminer$StandableState a(BlockSource var1, PathPoint var2) {
      Vector var3 = var2.ke();
      Material var4 = var1.c(var3);
      return MinecraftBlockExaminer.c(var4, var1.a(var3)) ? BlockExaminer$StandableState.STANDABLE : BlockExaminer$StandableState.IGNORE;
   }

   public boolean kf() {
      return this.avS;
   }

   @Override
   public float b(BlockSource var1, PathPoint var2) {
      return 0.0F;
   }

   @Override
   public BlockExaminer$PassableState c(BlockSource var1, PathPoint var2) {
      Vector var3 = var2.ke();
      if (!MinecraftBlockExaminer.c(var1.c(var3), var1.a(var3))) {
         return BlockExaminer$PassableState.IGNORE;
      } else {
         Vector var4 = var3.clone().add(avT);
         Material var5 = var1.c(var4);
         return !this.i(var5) && !MinecraftBlockExaminer.a(var5, var1.a(var4)) ? BlockExaminer$PassableState.IMPASSABLE : BlockExaminer$PassableState.PASSABLE;
      }
   }

   private boolean i(Material var1) {
      return var1 != Material.LAVA && (SpigotUtil.oG() || var1 != Material.valueOf(avU))
         ? var1 == Material.WATER || !SpigotUtil.oG() && var1 == Material.valueOf(avV)
         : this.kf();
   }

   public void x(boolean var1) {
      this.avS = var1;
   }
}
