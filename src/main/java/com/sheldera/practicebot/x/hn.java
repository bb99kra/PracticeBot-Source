/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$PassableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import com.sheldera.practicebot.x.hm;
import org.bukkit.Material;
import org.bukkit.util.Vector;

class hn
implements BlockExaminer {
    final /* synthetic */ NavigatorParameters bic;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    hn(hm hm2, NavigatorParameters navigatorParameters) {
        this.bic = navigatorParameters;
    }

    @Override
    public float b(BlockSource blockSource, PathPoint pathPoint) {
        Vector vector = pathPoint.ke();
        Material material = blockSource.q(vector.getBlockX(), vector.getBlockY() + 1, vector.getBlockZ());
        return this.bic.iP() && (MinecraftBlockExaminer.b(material) || MinecraftBlockExaminer.c(blockSource.c(vector), blockSource.a(vector))) ? 2.0f : 0.0f;
    }

    @Override
    public BlockExaminer$PassableState c(BlockSource blockSource, PathPoint pathPoint) {
        return BlockExaminer$PassableState.IGNORE;
    }
}

