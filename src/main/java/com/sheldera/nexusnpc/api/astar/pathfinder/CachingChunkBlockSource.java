/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.data.BlockData
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.CachingChunkBlockSource$ChunkCache;
import com.sheldera.nexusnpc.api.astar.pathfinder.CachingChunkBlockSource$ChunkCoord;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;

public abstract class CachingChunkBlockSource<T>
extends BlockSource {
    private final Map<CachingChunkBlockSource$ChunkCoord, CachingChunkBlockSource$ChunkCache> aur = new HashMap<CachingChunkBlockSource$ChunkCoord, CachingChunkBlockSource$ChunkCache>();
    private final Object[][] aus;
    private final int aut;
    private final int auu;
    protected final World auv;
    private static boolean auw;
    private static boolean auxx;
    private static final /* synthetic */ String auy;
    private static final /* synthetic */ String auz;
    private static final /* synthetic */ String auA;

    protected CachingChunkBlockSource(Location location, float f2) {
        this(location.getWorld(), location.getBlockX(), location.getBlockZ(), f2);
    }

    protected CachingChunkBlockSource(World world, int n2, int n3, float f2) {
        this(world, (int)((float)n2 - f2), (int)((float)n3 - f2), (int)((float)n2 + f2), (int)((float)n3 + f2));
    }

    protected CachingChunkBlockSource(World world, int n2, int n3, int n4, int n5) {
        this.auv = world;
        this.aut = n2 >> 4;
        this.auu = n3 >> 4;
        int n6 = n4 >> 4;
        int n7 = n5 >> 4;
        this.aus = new Object[n6 - this.aut + 1][n7 - this.auu + 1];
        for (int i2 = this.aut; i2 < n6; ++i2) {
            for (int i3 = this.auu; i3 < n7; ++i3) {
                this.aus[i2 - this.aut][i3 - this.auu] = this.v(i2, i3);
            }
        }
    }

    protected abstract BlockData a(T var1, int var2, int var3, int var4);

    @Override
    public BlockData o(int n2, int n3, int n4) {
        if (!this.B(n3)) {
            return null;
        }
        T t2 = this.w(n2, n4);
        if (t2 != null) {
            return this.a(t2, n2, n3, n4);
        }
        return this.auv.getBlockData(n2, n3, n4);
    }

    protected abstract T v(int var1, int var2);

    @Override
    public BoundingBox p(int n2, int n3, int n4) {
        if (!this.B(n3)) {
            return BoundingBox.aIu;
        }
        T t2 = this.w(n2, n4);
        if (t2 != null) {
            return this.b(t2, n2 & 0xF, n3, n4 & 0xF);
        }
        if (!auw) {
            return null;
        }
        return BoundingBox.a(this.auv.getBlockAt(n2, n3, n4).getBoundingBox());
    }

    protected abstract BoundingBox b(T var1, int var2, int var3, int var4);

    protected abstract int c(T var1, int var2, int var3, int var4);

    @Override
    public Material q(int n2, int n3, int n4) {
        if (!this.B(n3)) {
            return Material.AIR;
        }
        T t2 = this.w(n2, n4);
        if (t2 != null) {
            return this.d(t2, n2, n3, n4);
        }
        return auxx ? this.auv.getType(n2, n3, n4) : this.auv.getBlockAt(n2, n3, n4).getType();
    }

    private T w(int n2, int n3) {
        CachingChunkBlockSource$ChunkCache cachingChunkBlockSource$ChunkCache;
        Object object;
        int n4 = (n2 >> 4) - this.aut;
        int n5 = (n3 >> 4) - this.auu;
        if (n4 >= 0 && n4 < this.aus.length) {
            object = this.aus[n4];
            if (n5 >= 0 && n5 < ((Object[])object).length) {
                return (T)object[n5];
            }
        }
        if ((cachingChunkBlockSource$ChunkCache = this.aur.get(object = new CachingChunkBlockSource$ChunkCoord(n2 >> 4, n3 >> 4))) == null) {
            cachingChunkBlockSource$ChunkCache = new CachingChunkBlockSource$ChunkCache(this);
            this.aur.put((CachingChunkBlockSource$ChunkCoord)object, cachingChunkBlockSource$ChunkCache);
        } else {
            if (cachingChunkBlockSource$ChunkCache.auC != null) {
                return cachingChunkBlockSource$ChunkCache.auC;
            }
            if (++cachingChunkBlockSource$ChunkCache.auB >= 2) {
                cachingChunkBlockSource$ChunkCache.auC = this.v(n2 >> 4, n3 >> 4);
                return cachingChunkBlockSource$ChunkCache.auC;
            }
        }
        return null;
    }

    protected abstract Material d(T var1, int var2, int var3, int var4);

    @Override
    public boolean B(int n2) {
        return SpigotUtil.a(n2, this.auv);
    }

    static {
        auy = nL.h("vZmieqR2v9rL/+CpXX5p9DR1Rypi9E/Zqw==", 536499513);
        auz = nL.h("hW4VVzALmg==", -2037142286);
        auA = nL.h("c4iFoa0F+/rgxDAp2h8=", -1074388631);
        auw = true;
        auxx = true;
        try {
            Class.forName(auy).getMethod(auz, Integer.TYPE, Integer.TYPE, Integer.TYPE);
        }
        catch (ClassNotFoundException | NoSuchMethodException | SecurityException exception) {
            auxx = false;
        }
        try {
            Block.class.getMethod(auA, new Class[0]);
        }
        catch (NoSuchMethodException | SecurityException exception) {
            auw = false;
        }
    }
}

