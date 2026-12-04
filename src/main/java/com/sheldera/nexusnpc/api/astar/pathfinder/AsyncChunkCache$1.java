/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.data.BlockData
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache$SnapshotProvider;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.data.BlockData;

class AsyncChunkCache$1
extends BlockSource {
    final /* synthetic */ AsyncChunkCache$SnapshotProvider atO;
    final /* synthetic */ World atP;

    AsyncChunkCache$1(AsyncChunkCache asyncChunkCache, AsyncChunkCache$SnapshotProvider snapshotProvider, World world) {
        this.atO = snapshotProvider;
        this.atP = world;
    }

    @Override
    public BlockData o(int n2, int n3, int n4) {
        return this.atO.t(n2 >> 4, n4 >> 4).getBlockData(n2 & 0xF, n3, n4 & 0xF);
    }

    @Override
    public BoundingBox p(int n2, int n3, int n4) {
        return null;
    }

    @Override
    public Material q(int n2, int n3, int n4) {
        return this.atO.t(n2 >> 4, n4 >> 4).getBlockType(n2 & 0xF, n3, n4 & 0xF);
    }

    @Override
    public boolean B(int n2) {
        return SpigotUtil.a(n2, this.atP);
    }
}

