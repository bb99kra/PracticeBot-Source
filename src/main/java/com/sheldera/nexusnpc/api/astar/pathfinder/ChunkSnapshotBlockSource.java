/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChunkSnapshot
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.data.BlockData
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.CachingChunkBlockSource;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import org.bukkit.ChunkSnapshot;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.data.BlockData;

public class ChunkSnapshotBlockSource
extends CachingChunkBlockSource<ChunkSnapshot> {
    public ChunkSnapshotBlockSource(Location location, float f2) {
        super(location, f2);
    }

    public ChunkSnapshotBlockSource(World world, int n2, int n3, float f2) {
        super(world, n2, n3, f2);
    }

    @Override
    protected BlockData a(ChunkSnapshot chunkSnapshot, int n2, int n3, int n4) {
        return chunkSnapshot.getBlockData(n2 & 0xF, n3, n4 & 0xF);
    }

    protected ChunkSnapshot y(int n2, int n3) {
        return this.auv.getChunkAt(n2, n3).getChunkSnapshot(false, false, false);
    }

    @Override
    protected BoundingBox b(ChunkSnapshot chunkSnapshot, int n2, int n3, int n4) {
        return null;
    }

    @Override
    protected int c(ChunkSnapshot chunkSnapshot, int n2, int n3, int n4) {
        return Math.min(15, chunkSnapshot.getBlockSkyLight(n2, n3, n4) + chunkSnapshot.getBlockEmittedLight(n2, n3, n4));
    }

    @Override
    protected Material d(ChunkSnapshot chunkSnapshot, int n2, int n3, int n4) {
        return chunkSnapshot.getBlockType(n2 & 0xF, n3, n4 & 0xF);
    }

    @Override
    protected /* synthetic */ Object v(int n2, int n3) {
        return this.y(n2, n3);
    }
}

