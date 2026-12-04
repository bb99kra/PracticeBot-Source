/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitTask
 */
package com.sheldera.nexusnpc.api.util.schedulers.adapter;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerAdapter;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.nexusnpc.api.util.schedulers.adapter.SpigotSchedulerTask;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

public class SpigotScheduler
implements SchedulerAdapter {
    private final Plugin aOg;

    public SpigotScheduler(Plugin plugin) {
        this.aOg = plugin;
    }

    @Override
    public boolean e(Block block) {
        return Bukkit.isPrimaryThread();
    }

    @Override
    public boolean i(Entity entity) {
        return Bukkit.isPrimaryThread();
    }

    @Override
    public boolean k(Location location) {
        return Bukkit.isPrimaryThread();
    }

    @Override
    public boolean b(World world, int n2, int n3) {
        return Bukkit.isPrimaryThread();
    }

    @Override
    public SchedulerTask b(Entity entity, Runnable runnable) {
        return this.i(runnable);
    }

    @Override
    public SchedulerTask a(Entity entity, Runnable runnable, long l2) {
        return this.a(runnable, l2);
    }

    @Override
    public SchedulerTask a(Entity entity, Runnable runnable, long l2, long l3) {
        return this.a(runnable, l2, l3);
    }

    @Override
    public SchedulerTask b(Location location, Runnable runnable) {
        return this.i(runnable);
    }

    @Override
    public SchedulerTask a(World world, int n2, int n3, Runnable runnable) {
        return this.i(runnable);
    }

    @Override
    public SchedulerTask a(Location location, Runnable runnable, long l2) {
        return this.a(runnable, l2);
    }

    @Override
    public SchedulerTask a(World world, int n2, int n3, Runnable runnable, long l2) {
        return this.a(runnable, l2);
    }

    @Override
    public SchedulerTask a(Location location, Runnable runnable, long l2, long l3) {
        return this.a(runnable, l2, l3);
    }

    @Override
    public SchedulerTask a(World world, int n2, int n3, Runnable runnable, long l2, long l3) {
        return this.a(runnable, l2, l3);
    }

    @Override
    public SchedulerTask i(Runnable runnable) {
        return this.a(Bukkit.getScheduler().runTask(this.aOg, runnable));
    }

    @Override
    public SchedulerTask j(Runnable runnable) {
        return this.a(Bukkit.getScheduler().runTaskAsynchronously(this.aOg, runnable));
    }

    @Override
    public SchedulerTask a(Runnable runnable, long l2) {
        return this.a(Bukkit.getScheduler().runTaskLater(this.aOg, runnable, l2));
    }

    @Override
    public SchedulerTask b(Runnable runnable, long l2) {
        return this.a(Bukkit.getScheduler().runTaskLaterAsynchronously(this.aOg, runnable, l2));
    }

    @Override
    public SchedulerTask a(Runnable runnable, long l2, long l3) {
        return this.a(Bukkit.getScheduler().runTaskTimer(this.aOg, runnable, l2, l3));
    }

    @Override
    public SchedulerTask b(Runnable runnable, long l2, long l3) {
        return this.a(Bukkit.getScheduler().runTaskTimerAsynchronously(this.aOg, runnable, l2, l3));
    }

    private SchedulerTask a(BukkitTask bukkitTask) {
        return new SpigotSchedulerTask(bukkitTask);
    }
}

