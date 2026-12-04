package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.util.BoundingBox;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;
import org.bukkit.util.Vector;

public abstract class BlockSource {
   public abstract BlockData o(int var1, int var2, int var3);

   public BlockData a(Vector var1) {
      return this.o(var1.getBlockX(), var1.getBlockY(), var1.getBlockZ());
   }

   public abstract BoundingBox p(int var1, int var2, int var3);

   public BoundingBox b(Vector var1) {
      return this.p(var1.getBlockX(), var1.getBlockY(), var1.getBlockZ());
   }

   public abstract Material q(int var1, int var2, int var3);

   public Material c(Vector var1) {
      return this.q(var1.getBlockX(), var1.getBlockY(), var1.getBlockZ());
   }

   public abstract boolean B(int var1);
}
