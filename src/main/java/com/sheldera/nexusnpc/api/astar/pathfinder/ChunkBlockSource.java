package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.util.BoundingBox;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;

public class ChunkBlockSource extends CachingChunkBlockSource<Chunk> {
   private static boolean auw = true;
   private static boolean auxx = true;

   public ChunkBlockSource(Location var1, float var2) {
      super(var1, var2);
   }

   public ChunkBlockSource(World var1, int var2, int var3, float var4) {
      super(var1, var2, var3, var4);
   }

   protected BlockData a(Chunk var1, int var2, int var3, int var4) {
      return var1.getBlock(var2 & 15, var3, var4 & 15).getBlockData();
   }

   protected Chunk x(int var1, int var2) {
      return this.auv.getChunkAt(var1, var2);
   }

   protected BoundingBox b(Chunk var1, int var2, int var3, int var4) {
      return !auw ? null : BoundingBox.a(this.auv.getBlockAt(var2, var3, var4).getBoundingBox());
   }

   protected int c(Chunk var1, int var2, int var3, int var4) {
      return var1.getBlock(var2, var3, var4).getLightLevel();
   }

   protected Material d(Chunk var1, int var2, int var3, int var4) {
      return auxx ? this.auv.getType(var2, var3, var4) : var1.getBlock(var2 & 15, var3, var4 & 15).getType();
   }

   static {
      try {
         Class.forName(auF).getMethod(auG, int.class, int.class, int.class);
      } catch (SecurityException | ClassNotFoundException | NoSuchMethodException var2) {
         auxx = false;
      }

      try {
         Block.class.getMethod(auH);
      } catch (SecurityException | NoSuchMethodException var1) {
         auw = false;
      }
   }
}
