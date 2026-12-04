package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.data.BlockData;

class AsyncChunkCache$1 extends BlockSource {
   AsyncChunkCache$1(AsyncChunkCache var1, AsyncChunkCache$SnapshotProvider var2, World var3) {
      this.atO = var2;
      this.atP = var3;
   }

   @Override
   public BlockData o(int var1, int var2, int var3) {
      return this.atO.t(var1 >> 4, var3 >> 4).getBlockData(var1 & 15, var2, var3 & 15);
   }

   @Override
   public BoundingBox p(int var1, int var2, int var3) {
      return null;
   }

   @Override
   public Material q(int var1, int var2, int var3) {
      return this.atO.t(var1 >> 4, var3 >> 4).getBlockType(var1 & 15, var2, var3 & 15);
   }

   @Override
   public boolean B(int var1) {
      return SpigotUtil.a(var1, this.atP);
   }
}
