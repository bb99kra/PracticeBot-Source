/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ForkJoinPool;

class AsyncChunkCache$CompletableFutureManagedBlocker<T>
implements ForkJoinPool.ManagedBlocker {
    private final CompletableFuture<T> atW;

    AsyncChunkCache$CompletableFutureManagedBlocker(CompletableFuture<T> completableFuture) {
        this.atW = completableFuture;
    }

    @Override
    public boolean block() {
        try {
            this.atW.join();
        }
        catch (CompletionException completionException) {
            // empty catch block
        }
        return true;
    }

    @Override
    public boolean isReleasable() {
        return this.atW.isDone();
    }
}

