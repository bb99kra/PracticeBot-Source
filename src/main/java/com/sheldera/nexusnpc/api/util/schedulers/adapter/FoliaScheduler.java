/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.threadedregions.scheduler.AsyncScheduler
 *  io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler
 *  io.papermc.paper.threadedregions.scheduler.RegionScheduler
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.nexusnpc.api.util.schedulers.adapter;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerAdapter;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.nexusnpc.api.util.schedulers.adapter.FoliaSchedulerTask;
import io.papermc.paper.threadedregions.scheduler.AsyncScheduler;
import io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler;
import io.papermc.paper.threadedregions.scheduler.RegionScheduler;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.concurrent.TimeUnit;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

public class FoliaScheduler
implements SchedulerAdapter {
    private final AsyncScheduler aOb;
    private final GlobalRegionScheduler aOc;
    private final Plugin aOd;
    private final RegionScheduler aOe;

    public FoliaScheduler(Plugin plugin) {
        this.aOd = plugin;
        this.aOc = Bukkit.getGlobalRegionScheduler();
        this.aOb = Bukkit.getAsyncScheduler();
        this.aOe = Bukkit.getRegionScheduler();
    }

    @Override
    public boolean e(Block block) {
        return Bukkit.isOwnedByCurrentRegion((Block)block);
    }

    @Override
    public boolean i(Entity entity) {
        return Bukkit.isOwnedByCurrentRegion((Entity)entity);
    }

    @Override
    public boolean k(Location location) {
        return Bukkit.isOwnedByCurrentRegion((Location)location);
    }

    @Override
    public boolean b(World world, int n2, int n3) {
        return Bukkit.isOwnedByCurrentRegion((World)world, (int)n2, (int)n3);
    }

    @Override
    public SchedulerTask b(Entity entity, Runnable runnable) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = entity.getScheduler().run(this.aOd, scheduledTask -> runnable.run(), null);
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask a(Entity entity, Runnable runnable, Runnable runnable2) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = entity.getScheduler().run(this.aOd, scheduledTask -> runnable.run(), runnable2);
        return scheduledTask2 == null ? null : this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask a(Entity entity, Runnable runnable, long l2) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = entity.getScheduler().runDelayed(this.aOd, scheduledTask -> runnable.run(), null, Math.max(1L, l2));
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask a(Entity entity, Runnable runnable, long l2, long l3) {
        return this.a(entity, runnable, null, l2, l3);
    }

    @Override
    public SchedulerTask a(Entity entity, Runnable runnable, Runnable runnable2, long l2, long l3) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = entity.getScheduler().runAtFixedRate(this.aOd, scheduledTask -> runnable.run(), runnable2, Math.max(1L, l2), Math.max(1L, l3));
        return scheduledTask2 == null ? null : this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask b(Location location, Runnable runnable) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = this.aOe.run(this.aOd, location, scheduledTask -> runnable.run());
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask a(World world, int n2, int n3, Runnable runnable) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = this.aOe.run(this.aOd, world, n2, n3, scheduledTask -> runnable.run());
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask a(Location location, Runnable runnable, long l2) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = this.aOe.runDelayed(this.aOd, location, scheduledTask -> runnable.run(), Math.max(1L, l2));
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask a(World world, int n2, int n3, Runnable runnable, long l2) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = this.aOe.runDelayed(this.aOd, world, n2, n3, scheduledTask -> runnable.run(), Math.max(1L, l2));
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask a(Location location, Runnable runnable, long l2, long l3) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = this.aOe.runAtFixedRate(this.aOd, location, scheduledTask -> runnable.run(), Math.max(1L, l2), Math.max(1L, l3));
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask a(World world, int n2, int n3, Runnable runnable, long l2, long l3) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = this.aOe.runAtFixedRate(this.aOd, world, n2, n3, scheduledTask -> runnable.run(), Math.max(1L, l2), Math.max(1L, l3));
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask i(Runnable runnable) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = this.aOc.run(this.aOd, scheduledTask -> runnable.run());
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask j(Runnable runnable) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = this.aOb.runNow(this.aOd, scheduledTask -> runnable.run());
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask a(Runnable runnable, long l2) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = this.aOc.runDelayed(this.aOd, scheduledTask -> runnable.run(), Math.max(1L, l2));
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask b(Runnable runnable, long l2) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = this.aOb.runDelayed(this.aOd, scheduledTask -> runnable.run(), this.ab(Math.max(1L, l2)), TimeUnit.MILLISECONDS);
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask a(Runnable runnable, long l2, long l3) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = this.aOc.runAtFixedRate(this.aOd, scheduledTask -> runnable.run(), Math.max(1L, l2), Math.max(1L, l3));
        return this.a(scheduledTask2);
    }

    @Override
    public SchedulerTask b(Runnable runnable, long l2, long l3) {
        if (!this.aOd.isEnabled()) {
            return null;
        }
        ScheduledTask scheduledTask2 = this.aOb.runAtFixedRate(this.aOd, scheduledTask -> runnable.run(), this.ab(Math.max(1L, l2)), this.ab(Math.max(1L, l3)), TimeUnit.MILLISECONDS);
        return this.a(scheduledTask2);
    }

    private long ab(long l2) {
        return l2 * 50L;
    }

    private SchedulerTask a(ScheduledTask scheduledTask) {
        return new FoliaSchedulerTask(scheduledTask);
    }
}

