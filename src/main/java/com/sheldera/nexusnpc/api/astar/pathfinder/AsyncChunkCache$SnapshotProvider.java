package com.sheldera.nexusnpc.api.astar.pathfinder;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;
import org.bukkit.ChunkSnapshot;
import org.bukkit.World;

class AsyncChunkCache$SnapshotProvider {
   private final World aup;

   AsyncChunkCache$SnapshotProvider(AsyncChunkCache var1, World var2) {
      this.auq = var1;
      this.aup = var2;
   }

   public ChunkSnapshot t(int var1, int var2) {
      CompletableFuture var3 = this.u(var1, var2);
      if (!var3.isDone() && Thread.currentThread() instanceof ForkJoinWorkerThread) {
         try {
            ForkJoinPool.managedBlock(new AsyncChunkCache$CompletableFutureManagedBlocker(var3));
         } catch (InterruptedException var5) {
            Thread.currentThread().interrupt();
            throw new CompletionException(var5);
         }
      }

      return (ChunkSnapshot)var3.join();
   }

   public CompletableFuture<ChunkSnapshot> u(int var1, int var2) {
      return this.auq.a(this.aup, var1, var2);
   }
}
