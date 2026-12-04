/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$PassableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$StandableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Material;
import org.bukkit.util.Vector;

public class SwimmingExaminer
implements BlockExaminer {
    private boolean avS;
    private static final Vector avT;
    private static final /* synthetic */ String avU;
    private static final /* synthetic */ String avV;

    @Override
    public BlockExaminer$StandableState a(BlockSource blockSource, PathPoint pathPoint) {
        Vector vector = pathPoint.ke();
        Material material = blockSource.c(vector);
        if (MinecraftBlockExaminer.c(material, blockSource.a(vector))) {
            return BlockExaminer$StandableState.STANDABLE;
        }
        return BlockExaminer$StandableState.IGNORE;
    }

    public boolean kf() {
        return this.avS;
    }

    @Override
    public float b(BlockSource blockSource, PathPoint pathPoint) {
        return 0.0f;
    }

    @Override
    public BlockExaminer$PassableState c(BlockSource blockSource, PathPoint pathPoint) {
        Vector vector = pathPoint.ke();
        if (!MinecraftBlockExaminer.c(blockSource.c(vector), blockSource.a(vector))) {
            return BlockExaminer$PassableState.IGNORE;
        }
        Vector vector2 = vector.clone().add(avT);
        Material material = blockSource.c(vector2);
        return this.i(material) || MinecraftBlockExaminer.a(material, blockSource.a(vector2)) ? BlockExaminer$PassableState.PASSABLE : BlockExaminer$PassableState.IMPASSABLE;
    }

    private boolean i(Material material) {
        if (material == Material.LAVA || !SpigotUtil.oG() && material == Material.valueOf((String)avU)) {
            return this.kf();
        }
        return material == Material.WATER || !SpigotUtil.oG() && material == Material.valueOf((String)avV);
    }

    public void x(boolean bl2) {
        this.avS = bl2;
    }

    static {
        avU = nL.h("gWiTeM1eFMY4rwEIwj0E", 723975648);
        avV = nL.h("uo6filkkHfmbBRa7QiZgcA==", 72580241);
        avT = new Vector(0, 1, 0);
    }
}

