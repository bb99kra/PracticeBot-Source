package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.astar.pathfinder.ChunkBlockSource;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import org.bukkit.Chunk;
import org.bukkit.Location;

public class hy extends ChunkBlockSource {
   public hy(Location var1, float var2) {
      super(var1, var2);
   }

   @Override
   public BoundingBox b(Chunk var1, int var2, int var3, int var4) {
      return lc.getCollisionBox(var1.getBlock(var2, var3, var4));
   }
}
