/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Chunk
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache$ChunkKey;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Chunk;

class AsyncChunkCache$ChunkFutureRequest {
    final CompletableFuture<Chunk> atQ;
    final AsyncChunkCache.ChunkKey atR;

    public AsyncChunkCache$ChunkFutureRequest(CompletableFuture<Chunk> completableFuture, AsyncChunkCache.ChunkKey chunkKey) {
        this.atQ = completableFuture;
        this.atR = chunkKey;
    }
}

