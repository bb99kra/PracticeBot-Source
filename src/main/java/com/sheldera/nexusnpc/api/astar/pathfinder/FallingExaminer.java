/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.google.common.collect.ImmutableList;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$AdditionalNeighbourGenerator;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$PassableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$StandableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import java.util.List;
import org.bukkit.util.Vector;

public class FallingExaminer
implements BlockExaminer$AdditionalNeighbourGenerator {
    private final int auP;

    public FallingExaminer(int n2) {
        this.auP = n2;
    }

    @Override
    public void a(BlockSource blockSource, PathPoint pathPoint, List<PathPoint> list) {
        Vector vector = pathPoint.ke();
        if (!blockSource.B(vector.getBlockY() - 1)) {
            return;
        }
        for (int i2 = -1; i2 <= 1; ++i2) {
            block1: for (int i3 = -1; i3 <= 1; ++i3) {
                int n2 = vector.getBlockX() + i2;
                int n3 = vector.getBlockZ() + i3;
                if (!MinecraftBlockExaminer.a(blockSource.q(n2, vector.getBlockY(), n3), blockSource.o(n2, vector.getBlockY(), n3)) || MinecraftBlockExaminer.b(blockSource.q(n2, vector.getBlockY() - 1, n3), blockSource.o(n2, vector.getBlockY() - 1, n3))) continue;
                for (int i4 = 2; i4 <= this.auP && blockSource.B(vector.getBlockY() - i4); ++i4) {
                    if (!MinecraftBlockExaminer.a(blockSource.q(n2, vector.getBlockY() - i4 + 1, n3), blockSource.o(n2, vector.getBlockY() - i4 + 1, n3)) || !MinecraftBlockExaminer.b(blockSource.q(n2, vector.getBlockY() - i4, n3), blockSource.o(n2, vector.getBlockY() - i4, n3))) continue;
                    Vector vector2 = new Vector((double)n2 + 0.5, (double)(vector.getBlockY() - i4), (double)n3 + 0.5);
                    PathPoint pathPoint2 = pathPoint.a(vector2, (float)(i4 + 1) * 2.5f);
                    pathPoint2.g((List<Vector>)ImmutableList.of((Object)new Vector((double)n2 + 0.5, (double)vector.getBlockY(), (double)n3 + 0.5), (Object)vector2));
                    list.add(pathPoint2);
                    continue block1;
                }
            }
        }
    }

    @Override
    public BlockExaminer$StandableState a(BlockSource blockSource, PathPoint pathPoint) {
        return BlockExaminer$StandableState.IGNORE;
    }

    @Override
    public float b(BlockSource blockSource, PathPoint pathPoint) {
        return 0.0f;
    }

    @Override
    public BlockExaminer$PassableState c(BlockSource blockSource, PathPoint pathPoint) {
        return BlockExaminer$PassableState.IGNORE;
    }
}

