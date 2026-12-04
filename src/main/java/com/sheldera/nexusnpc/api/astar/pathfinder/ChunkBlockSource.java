/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Chunk
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.data.BlockData
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.CachingChunkBlockSource;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;

public class ChunkBlockSource
extends CachingChunkBlockSource<Chunk> {
    private static boolean auw;
    private static boolean auxx;
    private static final /* synthetic */ String auF;
    private static final /* synthetic */ String auG;
    private static final /* synthetic */ String auH;

    public ChunkBlockSource(Location location, float f2) {
        super(location, f2);
    }

    public ChunkBlockSource(World world, int n2, int n3, float f2) {
        super(world, n2, n3, f2);
    }

    @Override
    protected BlockData a(Chunk chunk, int n2, int n3, int n4) {
        return chunk.getBlock(n2 & 0xF, n3, n4 & 0xF).getBlockData();
    }

    protected Chunk x(int n2, int n3) {
        return this.auv.getChunkAt(n2, n3);
    }

    @Override
    protected BoundingBox b(Chunk chunk, int n2, int n3, int n4) {
        if (!auw) {
            return null;
        }
        return BoundingBox.a(this.auv.getBlockAt(n2, n3, n4).getBoundingBox());
    }

    @Override
    protected int c(Chunk chunk, int n2, int n3, int n4) {
        return chunk.getBlock(n2, n3, n4).getLightLevel();
    }

    @Override
    protected Material d(Chunk chunk, int n2, int n3, int n4) {
        return auxx ? this.auv.getType(n2, n3, n4) : chunk.getBlock(n2 & 0xF, n3, n4 & 0xF).getType();
    }

    @Override
    protected /* synthetic */ Object v(int n2, int n3) {
        return this.x(n2, n3);
    }

    static {
        auF = nL.h("HEGoPCbLRel9Gxau4etoO13olXGWoQTh0g==", 239611197);
        auG = nL.h("AmiarXiNaw==", 316515276);
        auH = nL.h("/dOwqYzPKzWBQzebdyA=", -337304866);
        auw = true;
        auxx = true;
        try {
            Class.forName(auF).getMethod(auG, Integer.TYPE, Integer.TYPE, Integer.TYPE);
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException exception) {
            auxx = false;
        }
        try {
            Block.class.getMethod(auH, new Class[0]);
        }
        catch (NoSuchMethodException | SecurityException exception) {
            auw = false;
        }
    }
}

