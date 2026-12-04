/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.Entity
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$PassableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.practicebot.x.lc;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class hq
implements BlockExaminer {
    private double big;
    private double bih;

    public hq(Entity entity) {
        if (entity != null) {
            this.big = lc.p(entity);
            this.bih = lc.getWidth(entity);
        }
    }

    @Override
    public float b(BlockSource blockSource, PathPoint pathPoint) {
        return 0.0f;
    }

    @Override
    public BlockExaminer$PassableState c(BlockSource blockSource, PathPoint pathPoint) {
        Vector vector = pathPoint.ke();
        Material material = blockSource.q(vector.getBlockX(), vector.getBlockY() + 1, vector.getBlockZ());
        Material material2 = blockSource.q(vector.getBlockX(), vector.getBlockY() - 1, vector.getBlockZ());
        if (!MinecraftBlockExaminer.a(material) && MinecraftBlockExaminer.e(material2)) {
            BoundingBox boundingBox = blockSource.p(vector.getBlockX(), vector.getBlockY() + 1, vector.getBlockZ());
            BoundingBox boundingBox2 = blockSource.p(vector.getBlockX(), vector.getBlockY() - 1, vector.getBlockZ());
            if (boundingBox == null || boundingBox2 == null) {
                return BlockExaminer$PassableState.IGNORE;
            }
            float f2 = (float)(boundingBox.aIs - boundingBox2.aIp);
            if ((double)f2 < this.big) {
                return BlockExaminer$PassableState.IMPASSABLE;
            }
        }
        return BlockExaminer$PassableState.IGNORE;
    }
}

