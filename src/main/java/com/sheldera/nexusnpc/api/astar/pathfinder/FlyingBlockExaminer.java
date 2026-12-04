package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.util.Vector;

public class FlyingBlockExaminer implements BlockExaminer$ReplacementNeighbourGenerator {
   private static final Vector auQ = new Vector(0, 1, 0);
   private static final Material auR = SpigotUtil.oG() ? Material.COBWEB : Material.valueOf(FlyingBlockExaminer.auS);

   @Override
   public BlockExaminer$StandableState a(BlockSource var1, PathPoint var2) {
      return BlockExaminer$StandableState.STANDABLE;
   }

   @Override
   public float b(BlockSource var1, PathPoint var2) {
      Vector var3 = var2.ke();
      Material var4 = var1.c(var3.clone().add(auQ));
      Material var5 = var1.c(var3);
      return var4 != auR && var5 != auR ? 0.0F : 2.0F;
   }

   @Override
   public List<PathPoint> d(BlockSource var1, PathPoint var2) {
      ArrayList var3 = new ArrayList(26);
      Vector var4 = var2.ke();

      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            if (var1.B(var4.getBlockY() + var6)) {
               for (int var7 = -1; var7 <= 1; var7++) {
                  if (var5 != 0 || var6 != 0 || var7 != 0) {
                     var3.add(var2.r(var4.getBlockX() + var5, var4.getBlockY() + var6, var4.getBlockZ() + var7));
                  }
               }
            }
         }
      }

      return var3;
   }

   @Override
   public BlockExaminer$PassableState c(BlockSource var1, PathPoint var2) {
      Vector var3 = var2.ke();
      Material var4 = var1.c(var3.clone().add(auQ));
      Material var5 = var1.c(var3);
      if (MinecraftBlockExaminer.b(var4, var5)) {
         return BlockExaminer$PassableState.IMPASSABLE;
      } else {
         return MinecraftBlockExaminer.a(var4, var5) ? BlockExaminer$PassableState.PASSABLE : BlockExaminer$PassableState.IMPASSABLE;
      }
   }
}
