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
import com.sheldera.nexusnpc.api.astar.pathfinder.JumpingExaminer$JumpCallback;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import java.util.List;
import java.util.function.Supplier;
import org.bukkit.util.Vector;

public class JumpingExaminer
implements BlockExaminer$AdditionalNeighbourGenerator {
    private final Supplier<Integer> auT;
    private final Supplier<Float> auU;
    private static final int[] auV = new int[]{1, -1, 0, 0, 1, 1, -1, -1};
    private static final int[] auW = new int[]{0, 0, 1, -1, 1, -1, 1, -1};
    private static final double auXX = 0.08;
    private static final double[] auY = new double[]{1.0, 1.0, 1.0, 1.0, 0.7071067811865476, 0.7071067811865476, 0.7071067811865476, 0.7071067811865476};
    private static final double auZ = 0.42;
    private static final double ava = 0.91;

    public JumpingExaminer(Supplier<Integer> supplier, Supplier<Float> supplier2) {
        this.auT = supplier;
        this.auU = supplier2;
    }

    @Override
    public void a(BlockSource blockSource, PathPoint pathPoint, List<PathPoint> list) {
        Vector vector = pathPoint.ke();
        int n2 = vector.getBlockY() - 3;
        block0: for (int i2 = 0; i2 < 8; ++i2) {
            double d2 = (double)auV[i2] * auY[i2] * (double)this.auU.get().floatValue();
            double d3 = 0.42;
            double d4 = (double)auW[i2] * auY[i2] * (double)this.auU.get().floatValue();
            double d5 = (double)vector.getBlockX() + 0.5 + (double)auV[i2] * auY[i2] * 0.3;
            double d6 = vector.getBlockY();
            double d7 = (double)vector.getBlockZ() + 0.5 + (double)auW[i2] * auY[i2] * 0.3;
            int n3 = vector.getBlockX();
            int n4 = vector.getBlockY();
            int n5 = vector.getBlockZ();
            block1: for (int i3 = 0; i3 < 60; ++i3) {
                d5 += d2;
                d6 += d3;
                d7 += d4;
                d2 *= 0.91;
                d3 = (d3 - 0.08) * 0.98;
                d4 *= 0.91;
                int n6 = JumpingExaminer.floor(d5);
                int n7 = JumpingExaminer.floor(d6);
                int n8 = JumpingExaminer.floor(d7);
                if (n6 == n3 && n7 == n4 && n8 == n5) continue;
                if (n7 < n2 || !blockSource.B(n7) || !this.a(blockSource, n6, n7, n8)) continue block0;
                int n9 = n3;
                int n10 = n4;
                int n11 = n5;
                while (n9 != n6 || n10 != n7 || n11 != n8) {
                    if (n9 != n6) {
                        n9 += Integer.compare(n6, n9);
                    }
                    if (n10 != n7) {
                        n10 += Integer.compare(n7, n10);
                    }
                    if (n11 != n8) {
                        n11 += Integer.compare(n8, n11);
                    }
                    if (n10 < n2 || !blockSource.B(n10) || !this.a(blockSource, n9, n10, n11)) continue block1;
                    if (!blockSource.B(n10 - 1) || !MinecraftBlockExaminer.e(blockSource.q(n9, n10 - 1, n11))) continue;
                    Vector vector2 = new Vector((double)n9 + 0.5 + (double)auV[i2] * auY[i2] * 0.3, (double)n10, (double)n11 + 0.5 + (double)auW[i2] * auY[i2] * 0.3);
                    pathPoint.a(new JumpingExaminer$JumpCallback(vector2));
                    Vector vector3 = new Vector(n9, n10, n11);
                    PathPoint pathPoint2 = pathPoint.a(vector3, 1.5f);
                    pathPoint2.g((List<Vector>)ImmutableList.of((Object)vector2, (Object)vector3));
                    list.add(pathPoint2);
                    continue block1;
                }
                n3 = n6;
                n4 = n7;
                n5 = n8;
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

    private boolean a(BlockSource blockSource, int n2, int n3, int n4) {
        int n5 = this.auT.get();
        for (int i2 = 0; i2 < n5; ++i2) {
            if (MinecraftBlockExaminer.a(blockSource.q(n2, n3 + i2, n4))) continue;
            return false;
        }
        return true;
    }

    @Override
    public BlockExaminer$PassableState c(BlockSource blockSource, PathPoint pathPoint) {
        return BlockExaminer$PassableState.IGNORE;
    }

    private static int floor(double d2) {
        int n2 = (int)d2;
        return d2 < (double)n2 ? n2 - 1 : n2;
    }
}

