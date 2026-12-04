/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 */
package com.sheldera.nexusnpc.api.ai.goals;

import com.sheldera.nexusnpc.api.ai.goals.WanderGoal;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.bg;
import java.util.function.Function;
import java.util.function.Supplier;
import org.bukkit.Location;
import org.bukkit.block.Block;

public class WanderGoal$Builder {
    private int delay = 10;
    private Function<Block, Boolean> filter;
    private final NPC aqf;
    private boolean pathfind = true;
    private Function<NPC, Location> aqd;
    private Supplier<bg<Boolean>> aqg;
    private Supplier<Object> aqh;
    private int xrange = 10;
    private int yrange = 2;

    WanderGoal$Builder(NPC nPC) {
        this.aqf = nPC;
    }

    public WanderGoal jt() {
        return new WanderGoal(this.aqf, this.pathfind, this.xrange, this.yrange, this.aqg, this.aqh, this.delay, this.filter, this.aqd);
    }

    public WanderGoal$Builder z0(int n2) {
        this.delay = n2;
        return this;
    }

    public WanderGoal$Builder e(Function<NPC, Location> function) {
        this.aqd = function;
        return this;
    }

    public WanderGoal$Builder f(Function<Block, Boolean> function) {
        this.filter = function;
        return this;
    }

    public WanderGoal$Builder w(boolean bl2) {
        this.pathfind = bl2;
        return this;
    }

    public WanderGoal$Builder d(Supplier<Iterable<Location>> supplier) {
        this.aqg = () -> {
            bg<Boolean> bg2 = bg.n(3);
            for (Location location : (Iterable)supplier.get()) {
                long[] lArray = new long[]{location.getBlockX() - this.xrange, location.getBlockY() - this.yrange, location.getBlockZ() - this.xrange};
                long[] lArray2 = new long[]{location.getBlockX() + this.xrange, location.getBlockY() + this.yrange, location.getBlockZ() + this.xrange};
                bg2.b(lArray, lArray2, true);
            }
            return bg2;
        };
        return this;
    }

    public WanderGoal$Builder e(Supplier<bg<Boolean>> supplier) {
        this.aqg = supplier;
        return this;
    }

    public WanderGoal$Builder f(Supplier<Object> supplier) {
        this.aqh = supplier;
        return this;
    }

    public WanderGoal$Builder z1(int n2) {
        this.xrange = n2;
        return this;
    }

    public WanderGoal$Builder A(int n2) {
        this.yrange = n2;
        return this;
    }
}

