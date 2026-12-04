/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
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
import java.util.List;
import org.bukkit.Material;
import org.bukkit.util.Vector;

public class FlyingBlockExaminer
implements BlockExaminer$ReplacementNeighbourGenerator {
    private static final Vector auQ;
    private static final Material auR;
    private static final /* synthetic */ String auS;

    @Override
    public BlockExaminer$StandableState a(BlockSource blockSource, PathPoint pathPoint) {
        return BlockExaminer$StandableState.STANDABLE;
    }

    @Override
    public float b(BlockSource blockSource, PathPoint pathPoint) {
        Vector vector = pathPoint.ke();
        Material material = blockSource.c(vector.clone().add(auQ));
        Material material2 = blockSource.c(vector);
        if (material == auR || material2 == auR) {
            return 2.0f;
        }
        return 0.0f;
    }

    @Override
    public List<PathPoint> d(BlockSource blockSource, PathPoint pathPoint) {
        ArrayList<PathPoint> arrayList = new ArrayList<PathPoint>(26);
        Vector vector = pathPoint.ke();
        for (int i2 = -1; i2 <= 1; ++i2) {
            for (int i3 = -1; i3 <= 1; ++i3) {
                if (!blockSource.B(vector.getBlockY() + i3)) continue;
                for (int i4 = -1; i4 <= 1; ++i4) {
                    if (i2 == 0 && i3 == 0 && i4 == 0) continue;
                    arrayList.add(pathPoint.r(vector.getBlockX() + i2, vector.getBlockY() + i3, vector.getBlockZ() + i4));
                }
            }
        }
        return arrayList;
    }

    @Override
    public BlockExaminer$PassableState c(BlockSource blockSource, PathPoint pathPoint) {
        Material material;
        Vector vector = pathPoint.ke();
        Material material2 = blockSource.c(vector.clone().add(auQ));
        if (MinecraftBlockExaminer.b(material2, material = blockSource.c(vector))) {
            return BlockExaminer$PassableState.IMPASSABLE;
        }
        return MinecraftBlockExaminer.a(material2, material) ? BlockExaminer$PassableState.PASSABLE : BlockExaminer$PassableState.IMPASSABLE;
    }

    static {
        auS = nL.h("cuMx", -1862364464);
        auQ = new Vector(0, 1, 0);
        auR = SpigotUtil.oG() ? Material.COBWEB : Material.valueOf((String)auS);
    }
}

