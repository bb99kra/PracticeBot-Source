package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.util.BoundingBox;
import org.bukkit.ChunkSnapshot;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.data.BlockData;

public class ChunkSnapshotBlockSource extends CachingChunkBlockSource<ChunkSnapshot> {
   public ChunkSnapshotBlockSource(Location var1, float var2) {
      super(var1, var2);
   }

   public ChunkSnapshotBlockSource(World var1, int var2, int var3, float var4) {
      super(var1, var2, var3, var4);
   }

   protected BlockData a(ChunkSnapshot var1, int var2, int var3, int var4) {
      return var1.getBlockData(var2 & 15, var3, var4 & 15);
   }

   protected ChunkSnapshot y(int var1, int var2) {
      return this.auv.getChunkAt(var1, var2).getChunkSnapshot(false, false, false);
   }

   protected BoundingBox b(ChunkSnapshot var1, int var2, int var3, int var4) {
      return null;
   }

   protected int c(ChunkSnapshot var1, int var2, int var3, int var4) {
      return Math.min(15, var1.getBlockSkyLight(var2, var3, var4) + var1.getBlockEmittedLight(var2, var3, var4));
   }

   protected Material d(ChunkSnapshot var1, int var2, int var3, int var4) {
      return var1.getBlockType(var2 & 15, var3, var4 & 15);
   }
}
