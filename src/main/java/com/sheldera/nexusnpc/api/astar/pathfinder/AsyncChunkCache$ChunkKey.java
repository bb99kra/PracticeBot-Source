/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.practicebot.x.nL;
import java.util.Objects;
import java.util.UUID;

class AsyncChunkCache$ChunkKey {
    public final int atS;
    public final int atT;
    public final UUID uuid;
    private static final /* synthetic */ String atU;
    private static final /* synthetic */ String atV;

    public AsyncChunkCache$ChunkKey(UUID uUID, int n2, int n3) {
        this.uuid = uUID;
        this.atS = n2;
        this.atT = n3;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof AsyncChunkCache$ChunkKey)) {
            return false;
        }
        AsyncChunkCache$ChunkKey asyncChunkCache$ChunkKey = (AsyncChunkCache$ChunkKey)object;
        return this.atS == asyncChunkCache$ChunkKey.atS && this.atT == asyncChunkCache$ChunkKey.atT && Objects.equals(this.uuid, asyncChunkCache$ChunkKey.uuid);
    }

    public int hashCode() {
        return Objects.hash(this.uuid, this.atS, this.atT);
    }

    public String toString() {
        return this.uuid + atU + this.atS + atV + this.atT;
    }

    static {
        atU = nL.h("bA==", -915399405);
        atV = nL.h("hg==", 829579437);
    }
}

