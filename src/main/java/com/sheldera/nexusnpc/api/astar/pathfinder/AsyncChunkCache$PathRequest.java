package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import org.bukkit.Location;

public final class AsyncChunkCache$PathRequest {
   final Location aub;
   final int auc;
   final NavigatorParameters aud;
   final int aue;
   final Location auf;

   public AsyncChunkCache$PathRequest(Location var1, Location var2, int var3, NavigatorParameters var4) {
      this(var1, var2, var3, var4, -1);
   }

   public AsyncChunkCache$PathRequest(Location var1, Location var2, int var3, NavigatorParameters var4, int var5) {
      this.aub = var1;
      this.auf = var2;
      this.aud = var4;
      this.aue = var3;
      this.auc = var5;
   }
}
