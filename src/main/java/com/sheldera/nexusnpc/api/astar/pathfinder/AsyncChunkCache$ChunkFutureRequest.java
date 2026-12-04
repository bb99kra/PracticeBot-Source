package com.sheldera.nexusnpc.api.astar.pathfinder;

import java.util.concurrent.CompletableFuture;
import org.bukkit.Chunk;

class AsyncChunkCache$ChunkFutureRequest {
   final CompletableFuture<Chunk> atQ;
   final AsyncChunkCache$ChunkKey atR;

   public AsyncChunkCache$ChunkFutureRequest(CompletableFuture<Chunk> var1, AsyncChunkCache$ChunkKey var2) {
      this.atQ = var1;
      this.atR = var2;
   }
}
