package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.bukkit.util.Vector;

public class FallingExaminer implements BlockExaminer$AdditionalNeighbourGenerator {
   private final int auP;

   public FallingExaminer(int var1) {
      this.auP = var1;
   }

   @Override
   public void a(BlockSource var1, PathPoint var2, List<PathPoint> var3) {
      Vector var4 = var2.ke();
      if (var1.B(var4.getBlockY() - 1)) {
         for (int var5 = -1; var5 <= 1; var5++) {
            for (int var6 = -1; var6 <= 1; var6++) {
               int var7 = var4.getBlockX() + var5;
               int var8 = var4.getBlockZ() + var6;
               if (MinecraftBlockExaminer.a(var1.q(var7, var4.getBlockY(), var8), var1.o(var7, var4.getBlockY(), var8))
                  && !MinecraftBlockExaminer.b(var1.q(var7, var4.getBlockY() - 1, var8), var1.o(var7, var4.getBlockY() - 1, var8))) {
                  for (int var9 = 2; var9 <= this.auP && var1.B(var4.getBlockY() - var9); var9++) {
                     if (MinecraftBlockExaminer.a(var1.q(var7, var4.getBlockY() - var9 + 1, var8), var1.o(var7, var4.getBlockY() - var9 + 1, var8))
                        && MinecraftBlockExaminer.b(var1.q(var7, var4.getBlockY() - var9, var8), var1.o(var7, var4.getBlockY() - var9, var8))) {
                        Vector var10 = new Vector(var7 + 0.5, (double)(var4.getBlockY() - var9), var8 + 0.5);
                        PathPoint var11 = var2.a(var10, (var9 + 1) * 2.5F);
                        var11.g(ImmutableList.of(new Vector(var7 + 0.5, (double)var4.getBlockY(), var8 + 0.5), var10));
                        var3.add(var11);
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public BlockExaminer$StandableState a(BlockSource var1, PathPoint var2) {
      return BlockExaminer$StandableState.IGNORE;
   }

   @Override
   public float b(BlockSource var1, PathPoint var2) {
      return 0.0F;
   }

   @Override
   public BlockExaminer$PassableState c(BlockSource var1, PathPoint var2) {
      return BlockExaminer$PassableState.IGNORE;
   }
}
