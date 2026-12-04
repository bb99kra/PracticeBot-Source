/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.block.data.Bisected
 *  org.bukkit.block.data.Bisected$Half
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.material.Door
 *  org.bukkit.material.MaterialData
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$PassableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.DoorExaminer$DoorOpener;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Bisected;
import org.bukkit.block.data.BlockData;
import org.bukkit.material.Door;
import org.bukkit.material.MaterialData;

public class DoorExaminer
implements BlockExaminer {
    @Override
    public float b(BlockSource blockSource, PathPoint pathPoint) {
        return 0.0f;
    }

    @Override
    public BlockExaminer$PassableState c(BlockSource blockSource, PathPoint pathPoint) {
        Material material = blockSource.c(pathPoint.ke());
        if (MinecraftBlockExaminer.f(material) && DoorExaminer.a(blockSource.a(pathPoint.ke())) || MinecraftBlockExaminer.g(material)) {
            pathPoint.a(new DoorExaminer$DoorOpener());
            return BlockExaminer$PassableState.PASSABLE;
        }
        return BlockExaminer$PassableState.IGNORE;
    }

    static Block a(Block block) {
        if (SpigotUtil.oG()) {
            BlockData blockData = block.getBlockData();
            if (!(blockData instanceof Bisected)) {
                return block;
            }
            return ((Bisected)blockData).getHalf() == Bisected.Half.BOTTOM ? block : block.getRelative(BlockFace.DOWN);
        }
        MaterialData materialData = block.getState().getData();
        if (!(materialData instanceof Door)) {
            return block;
        }
        Door door = (Door)materialData;
        boolean bl2 = !door.isTopHalf();
        return bl2 ? block : block.getRelative(BlockFace.DOWN);
    }

    private static boolean a(BlockData blockData) {
        if (!(blockData instanceof Bisected)) {
            return false;
        }
        return ((Bisected)blockData).getHalf() == Bisected.Half.BOTTOM;
    }
}

