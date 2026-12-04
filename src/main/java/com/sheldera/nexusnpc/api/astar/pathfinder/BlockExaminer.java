/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$PassableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$StandableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;

public interface BlockExaminer {
    default public BlockExaminer$StandableState a(BlockSource blockSource, PathPoint pathPoint) {
        return BlockExaminer$StandableState.IGNORE;
    }

    public float b(BlockSource var1, PathPoint var2);

    public BlockExaminer$PassableState c(BlockSource var1, PathPoint var2);
}

