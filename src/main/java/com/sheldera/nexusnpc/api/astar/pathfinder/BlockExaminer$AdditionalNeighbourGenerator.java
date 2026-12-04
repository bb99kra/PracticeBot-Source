/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import java.util.List;

public interface BlockExaminer$AdditionalNeighbourGenerator
extends BlockExaminer {
    public void a(BlockSource var1, PathPoint var2, List<PathPoint> var3);
}

