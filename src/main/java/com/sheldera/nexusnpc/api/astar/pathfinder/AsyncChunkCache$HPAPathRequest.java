package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.hpastar.HPAGraph;
import org.bukkit.Location;

public final class AsyncChunkCache$HPAPathRequest {
   final Location atX;
   final HPAGraph atY;
   final int atZ;
   final Location aua;

   public AsyncChunkCache$HPAPathRequest(HPAGraph var1, Location var2, Location var3, int var4) {
      this.atY = var1;
      this.atX = var2;
      this.aua = var3;
      this.atZ = var4;
   }

   public AsyncChunkCache$HPAPathRequest(Location var1, Location var2, int var3) {
      this(null, var1, var2, var3);
   }
}
