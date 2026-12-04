/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sk89q.worldedit.bukkit.BukkitAdapter
 *  com.sk89q.worldguard.protection.regions.ProtectedRegion
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.event.Listener
 */
package com.sheldera.nexusnpc.api.ai.goals;

import com.sheldera.nexusnpc.api.ai.StuckAction;
import com.sheldera.nexusnpc.api.ai.goals.WanderGoal$Builder;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.bg;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Supplier;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.Listener;

public class WanderGoal
implements Behavior,
Listener {
    private int delay;
    private int apZ;
    private Function<Block, Boolean> filter;
    private boolean aqa;
    private int aqb;
    private final NPC aqc;
    private boolean pathfind;
    private boolean apl;
    private final Function<NPC, Location> aqd;
    private Location apT;
    private int xrange;
    private int yrange;
    private static final Random aqe = new Random();

    WanderGoal(NPC nPC, boolean bl2, int n2, int n3, Supplier<bg<Boolean>> supplier, Supplier<Object> supplier2, int n4, Function<Block, Boolean> function, Function<NPC, Location> function2) {
        this.aqc = nPC;
        this.pathfind = bl2;
        this.xrange = n2;
        this.yrange = n3;
        this.delay = n4;
        this.aqd = function2;
        this.filter = function == null ? block -> {
            Object object;
            if (nPC.jn().iI().iP() && (MinecraftBlockExaminer.c(block.getRelative(BlockFace.UP)) || MinecraftBlockExaminer.c(block.getRelative(0, 2, 0)))) {
                return false;
            }
            if (supplier2 != null && (object = supplier2.get()) != null) {
                try {
                    if (!((ProtectedRegion)object).contains(BukkitAdapter.asBlockVector((Location)block.getLocation()))) {
                        return false;
                    }
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }
            if (supplier != null) {
                object = new long[]{block.getX(), block.getY(), block.getZ()};
                if (supplier.get() != null && !((bg)supplier.get()).k((long[])object, (long[])object).hasNext()) {
                    return false;
                }
            }
            return true;
        } : function;
    }

    private Location jr() {
        if (this.aqd != null) {
            return this.aqd.apply(this.aqc);
        }
        return MinecraftBlockExaminer.a(this.aqc.nr(), this.pathfind ? this.xrange : 1, this.pathfind ? this.yrange : 1, this.filter, aqe);
    }

    public void pause() {
        this.apl = true;
        if (this.apT != null) {
            if (this.pathfind) {
                this.aqc.jn().cancelNavigation();
            } else {
                this.aqc.h(null);
            }
        }
    }

    @Override
    public void reset() {
        this.apT = null;
        this.aqb = 0;
        this.apZ = this.delay;
        this.aqa = false;
    }

    @Override
    public BehaviorStatus run() {
        if (this.apl || this.aqa) {
            return BehaviorStatus.SUCCESS;
        }
        if (this.pathfind) {
            if (!this.aqc.jn().isNavigating()) {
                return BehaviorStatus.SUCCESS;
            }
        } else {
            if (this.apT.getWorld() != this.aqc.jw().getWorld()) {
                return BehaviorStatus.SUCCESS;
            }
            if (!(this.aqc.jw().getLocation().distance(this.apT) >= 0.1)) {
                return BehaviorStatus.SUCCESS;
            }
            this.aqc.h(this.apT);
            if (this.aqb-- <= 0) {
                this.aqc.h(null);
                return BehaviorStatus.SUCCESS;
            }
        }
        return BehaviorStatus.RUNNING;
    }

    public void setDelay(int n2) {
        this.delay = n2;
        this.apZ = n2;
        this.aqa = true;
    }

    public void v(boolean bl2) {
        this.pathfind = bl2;
        this.aqa = true;
    }

    public void s(int n2, int n3) {
        this.xrange = n2;
        this.yrange = n3;
        this.aqa = true;
    }

    @Override
    public boolean shouldExecute() {
        if (!this.aqc.nv() || this.aqc.jn().isNavigating() || this.apl || this.apZ-- > 0) {
            return false;
        }
        Location location = this.jr();
        if (location == null) {
            return false;
        }
        if (this.pathfind) {
            this.aqc.jn().setTarget(location);
            this.aqc.jn().iK().a((StuckAction)null);
            this.aqc.jn().iK().a(cancelReason -> {
                this.aqa = true;
            });
        } else {
            Random random = new Random();
            location.setX(location.getX() + random.nextDouble() * 0.5);
            location.setZ(location.getZ() + random.nextDouble() * 0.5);
            this.aqb = 20 + random.nextInt(20);
        }
        this.apT = location;
        return true;
    }

    public void js() {
        this.apl = false;
    }

    public static WanderGoal$Builder ab(NPC nPC) {
        return new WanderGoal$Builder(nPC);
    }
}

