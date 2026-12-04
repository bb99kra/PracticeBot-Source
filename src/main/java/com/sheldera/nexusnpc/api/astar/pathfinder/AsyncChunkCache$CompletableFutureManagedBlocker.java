package com.sheldera.nexusnpc.api.astar.pathfinder;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ForkJoinPool.ManagedBlocker;

class AsyncChunkCache$CompletableFutureManagedBlocker<T> implements ManagedBlocker {
   private final CompletableFuture<T> atW;

   AsyncChunkCache$CompletableFutureManagedBlocker(CompletableFuture<T> var1) {
      this.atW = var1;
   }

   @Override
   public boolean block() {
      try {
         this.atW.join();
      } catch (CompletionException var2) {
      }

      return true;
   }

   @Override
   public boolean isReleasable() {
      return this.atW.isDone();
   }
}
