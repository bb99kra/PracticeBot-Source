/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.nexusnpc.api.util.schedulers.runnables;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.nexusnpc.api.util.schedulers.adapter.FoliaSchedulerTask;
import java.util.concurrent.TimeUnit;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

public abstract class FoliaSchedulerRunnable
extends SchedulerRunnable {
    @Override
    public SchedulerTask a(Plugin plugin, Entity entity, Runnable runnable) {
        return this.a(new FoliaSchedulerTask(entity.getScheduler().run(plugin, scheduledTask -> this.run(), runnable)));
    }

    @Override
    public SchedulerTask a(Plugin plugin, Entity entity, Runnable runnable, long l2) {
        return this.a(new FoliaSchedulerTask(entity.getScheduler().runDelayed(plugin, scheduledTask -> this.run(), runnable, Math.max(1L, l2))));
    }

    @Override
    public SchedulerTask a(Plugin plugin, Entity entity, Runnable runnable, long l2, long l3) {
        return this.a(new FoliaSchedulerTask(entity.getScheduler().runAtFixedRate(plugin, scheduledTask -> this.run(), runnable, Math.max(1L, l2), Math.max(1L, l3))));
    }

    @Override
    public SchedulerTask a(Plugin plugin, Location location) {
        return this.a(new FoliaSchedulerTask(Bukkit.getRegionScheduler().run(plugin, location, scheduledTask -> this.run())));
    }

    @Override
    public SchedulerTask a(Plugin plugin, World world, int n2, int n3) {
        return this.a(new FoliaSchedulerTask(Bukkit.getRegionScheduler().run(plugin, world, n2, n3, scheduledTask -> this.run())));
    }

    @Override
    public SchedulerTask a(Plugin plugin, Location location, long l2) {
        return this.a(new FoliaSchedulerTask(Bukkit.getRegionScheduler().runDelayed(plugin, location, scheduledTask -> this.run(), Math.max(1L, l2))));
    }

    @Override
    public SchedulerTask a(Plugin plugin, World world, int n2, int n3, long l2) {
        return this.a(new FoliaSchedulerTask(Bukkit.getRegionScheduler().runDelayed(plugin, world, n2, n3, scheduledTask -> this.run(), Math.max(1L, l2))));
    }

    @Override
    public SchedulerTask a(Plugin plugin, Location location, long l2, long l3) {
        return this.a(new FoliaSchedulerTask(Bukkit.getRegionScheduler().runAtFixedRate(plugin, location, scheduledTask -> this.run(), Math.max(1L, l2), Math.max(1L, l3))));
    }

    @Override
    public SchedulerTask a(Plugin plugin, World world, int n2, int n3, long l2, long l3) {
        return this.a(new FoliaSchedulerTask(Bukkit.getRegionScheduler().runAtFixedRate(plugin, world, n2, n3, scheduledTask -> this.run(), Math.max(1L, l2), Math.max(1L, l3))));
    }

    @Override
    public SchedulerTask b(Plugin plugin) {
        return this.a(new FoliaSchedulerTask(Bukkit.getGlobalRegionScheduler().run(plugin, scheduledTask -> this.run())));
    }

    @Override
    public SchedulerTask c(Plugin plugin) {
        return this.a(new FoliaSchedulerTask(Bukkit.getAsyncScheduler().runNow(plugin, scheduledTask -> this.run())));
    }

    @Override
    public SchedulerTask a(Plugin plugin, long l2) {
        return this.a(new FoliaSchedulerTask(Bukkit.getGlobalRegionScheduler().runDelayed(plugin, scheduledTask -> this.run(), Math.max(1L, l2))));
    }

    @Override
    public SchedulerTask b(Plugin plugin, long l2) {
        return this.a(new FoliaSchedulerTask(Bukkit.getAsyncScheduler().runDelayed(plugin, scheduledTask -> this.run(), Math.max(1L, l2) * 50L, TimeUnit.MILLISECONDS)));
    }

    @Override
    public SchedulerTask a(Plugin plugin, long l2, long l3) {
        return this.a(new FoliaSchedulerTask(Bukkit.getGlobalRegionScheduler().runAtFixedRate(plugin, scheduledTask -> this.run(), Math.max(1L, l2), Math.max(1L, l3))));
    }

    @Override
    public SchedulerTask b(Plugin plugin, long l2, long l3) {
        return this.a(new FoliaSchedulerTask(Bukkit.getAsyncScheduler().runAtFixedRate(plugin, scheduledTask -> this.run(), Math.max(1L, l2) * 50L, Math.max(1L, l3) * 50L, TimeUnit.MILLISECONDS)));
    }
}

