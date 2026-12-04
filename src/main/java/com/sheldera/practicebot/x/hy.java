/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Chunk
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.astar.pathfinder.ChunkBlockSource;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.practicebot.x.lc;
import org.bukkit.Chunk;
import org.bukkit.Location;

public class hy
extends ChunkBlockSource {
    public hy(Location location, float f2) {
        super(location, f2);
    }

    @Override
    public BoundingBox b(Chunk chunk, int n2, int n3, int n4) {
        return lc.getCollisionBox(chunk.getBlock(n2, n3, n4));
    }
}

