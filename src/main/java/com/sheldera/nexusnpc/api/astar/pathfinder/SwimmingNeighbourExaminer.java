/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$PassableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$ReplacementNeighbourGenerator;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$StandableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;
import org.bukkit.util.Vector;

public class SwimmingNeighbourExaminer
implements BlockExaminer$ReplacementNeighbourGenerator {
    private boolean avS;
    private static final /* synthetic */ String avW;
    private static final /* synthetic */ String avX;

    private void a(BlockSource blockSource, PathPoint pathPoint, List<PathPoint> list, int n2, int n3, int n4, int n5, int n6) {
        if (!blockSource.B(n3)) {
            return;
        }
        if (!this.b(blockSource, n2 + n5, n3, n4)) {
            return;
        }
        if (!this.b(blockSource, n2, n3, n4 + n6)) {
            return;
        }
        if (!this.b(blockSource, n2 + n5, n3, n4 + n6)) {
            return;
        }
        list.add(pathPoint.r(n2 + n5, n3, n4 + n6));
    }

    private void a(BlockSource blockSource, PathPoint pathPoint, List<PathPoint> list, int n2, int n3, int n4) {
        if (!blockSource.B(n3)) {
            return;
        }
        if (!this.b(blockSource, n2, n3, n4)) {
            return;
        }
        list.add(pathPoint.r(n2, n3, n4));
    }

    @Override
    public BlockExaminer$StandableState a(BlockSource blockSource, PathPoint pathPoint) {
        return BlockExaminer$StandableState.STANDABLE;
    }

    @Override
    public float b(BlockSource blockSource, PathPoint pathPoint) {
        return 0.0f;
    }

    @Override
    public List<PathPoint> d(BlockSource blockSource, PathPoint pathPoint) {
        if (this.c(blockSource, pathPoint) != BlockExaminer$PassableState.PASSABLE) {
            return Collections.emptyList();
        }
        Vector vector = pathPoint.ke();
        int n2 = vector.getBlockX();
        int n3 = vector.getBlockY();
        int n4 = vector.getBlockZ();
        ArrayList<PathPoint> arrayList = new ArrayList<PathPoint>(10);
        this.a(blockSource, pathPoint, arrayList, n2 + 1, n3, n4);
        this.a(blockSource, pathPoint, arrayList, n2 - 1, n3, n4);
        this.a(blockSource, pathPoint, arrayList, n2, n3, n4 + 1);
        this.a(blockSource, pathPoint, arrayList, n2, n3, n4 - 1);
        this.a(blockSource, pathPoint, arrayList, n2, n3 + 1, n4);
        this.a(blockSource, pathPoint, arrayList, n2, n3 - 1, n4);
        this.a(blockSource, pathPoint, arrayList, n2, n3, n4, 1, 1);
        this.a(blockSource, pathPoint, arrayList, n2, n3, n4, 1, -1);
        this.a(blockSource, pathPoint, arrayList, n2, n3, n4, -1, 1);
        this.a(blockSource, pathPoint, arrayList, n2, n3, n4, -1, -1);
        return arrayList;
    }

    @Override
    public BlockExaminer$PassableState c(BlockSource blockSource, PathPoint pathPoint) {
        Vector vector = pathPoint.ke();
        if (!blockSource.B(vector.getBlockY())) {
            return BlockExaminer$PassableState.IMPASSABLE;
        }
        return this.b(blockSource, vector.getBlockX(), vector.getBlockY(), vector.getBlockZ()) ? BlockExaminer$PassableState.PASSABLE : BlockExaminer$PassableState.IMPASSABLE;
    }

    private boolean b(BlockSource blockSource, int n2, int n3, int n4) {
        BlockData blockData;
        Material material = blockSource.q(n2, n3, n4);
        if (!MinecraftBlockExaminer.c(material, blockData = blockSource.o(n2, n3, n4))) {
            return false;
        }
        if (MinecraftBlockExaminer.b(material)) {
            return this.i(material);
        }
        return true;
    }

    private boolean i(Material material) {
        if (material == Material.LAVA || !SpigotUtil.oG() && material == Material.valueOf((String)avW)) {
            return this.avS;
        }
        return material == Material.WATER || !SpigotUtil.oG() && material == Material.valueOf((String)avX);
    }

    public void x(boolean bl2) {
        this.avS = bl2;
    }

    static {
        avW = nL.h("tDARy1DaSrrRNGReLHAP", 178773348);
        avX = nL.h("DrjQahGyo+bWu7pgU3u+lQ==", -969751131);
    }
}

