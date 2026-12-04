/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import java.util.List;

public interface BlockExaminer$ReplacementNeighbourGenerator
extends BlockExaminer {
    public List<PathPoint> d(BlockSource var1, PathPoint var2);
}

