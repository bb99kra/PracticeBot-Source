/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChunkSnapshot
 *  org.bukkit.World
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache$CompletableFutureManagedBlocker;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;
import org.bukkit.ChunkSnapshot;
import org.bukkit.World;

class AsyncChunkCache$SnapshotProvider {
    private final World aup;
    final /* synthetic */ AsyncChunkCache auq;

    AsyncChunkCache$SnapshotProvider(AsyncChunkCache asyncChunkCache, World world) {
        this.auq = asyncChunkCache;
        this.aup = world;
    }

    public ChunkSnapshot t(int n2, int n3) {
        CompletableFuture<ChunkSnapshot> completableFuture = this.u(n2, n3);
        if (!completableFuture.isDone() && Thread.currentThread() instanceof ForkJoinWorkerThread) {
            try {
                ForkJoinPool.managedBlock(new AsyncChunkCache$CompletableFutureManagedBlocker<ChunkSnapshot>(completableFuture));
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
                throw new CompletionException(interruptedException);
            }
        }
        return completableFuture.join();
    }

    public CompletableFuture<ChunkSnapshot> u(int n2, int n3) {
        return this.auq.a(this.aup, n2, n3);
    }
}

