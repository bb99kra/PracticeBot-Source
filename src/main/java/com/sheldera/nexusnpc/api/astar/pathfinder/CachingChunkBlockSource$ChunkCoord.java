/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

class CachingChunkBlockSource$ChunkCoord {
    int auD;
    int auE;

    public CachingChunkBlockSource$ChunkCoord(int n2, int n3) {
        this.auD = n2;
        this.auE = n3;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        CachingChunkBlockSource$ChunkCoord cachingChunkBlockSource$ChunkCoord = (CachingChunkBlockSource$ChunkCoord)object;
        return this.auD == cachingChunkBlockSource$ChunkCoord.auD && this.auE == cachingChunkBlockSource$ChunkCoord.auE;
    }

    public int hashCode() {
        return 31 * (31 * this.auD) + this.auE;
    }
}

