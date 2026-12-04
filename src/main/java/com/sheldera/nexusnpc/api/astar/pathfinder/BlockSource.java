/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.util.BoundingBox;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;
import org.bukkit.util.Vector;

public abstract class BlockSource {
    public abstract BlockData o(int var1, int var2, int var3);

    public BlockData a(Vector vector) {
        return this.o(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ());
    }

    public abstract BoundingBox p(int var1, int var2, int var3);

    public BoundingBox b(Vector vector) {
        return this.p(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ());
    }

    public abstract Material q(int var1, int var2, int var3);

    public Material c(Vector vector) {
        return this.q(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ());
    }

    public abstract boolean B(int var1);
}

