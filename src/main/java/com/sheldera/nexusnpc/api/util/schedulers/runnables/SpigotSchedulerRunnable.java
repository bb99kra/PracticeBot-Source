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
import com.sheldera.nexusnpc.api.util.schedulers.adapter.SpigotSchedulerTask;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

public abstract class SpigotSchedulerRunnable
extends SchedulerRunnable {
    @Override
    public SchedulerTask a(Plugin plugin, Entity entity, Runnable runnable) {
        return this.b(plugin);
    }

    @Override
    public SchedulerTask a(Plugin plugin, Entity entity, Runnable runnable, long l2) {
        return this.a(plugin, l2);
    }

    @Override
    public SchedulerTask a(Plugin plugin, Entity entity, Runnable runnable, long l2, long l3) {
        return this.a(plugin, l2, l3);
    }

    @Override
    public SchedulerTask a(Plugin plugin, Location location) {
        return this.b(plugin);
    }

    @Override
    public SchedulerTask a(Plugin plugin, World world, int n2, int n3) {
        return this.b(plugin);
    }

    @Override
    public SchedulerTask a(Plugin plugin, Location location, long l2) {
        return this.a(plugin, l2);
    }

    @Override
    public SchedulerTask a(Plugin plugin, World world, int n2, int n3, long l2) {
        return this.a(plugin, l2);
    }

    @Override
    public SchedulerTask a(Plugin plugin, Location location, long l2, long l3) {
        return this.a(plugin, l2, l3);
    }

    @Override
    public SchedulerTask a(Plugin plugin, World world, int n2, int n3, long l2, long l3) {
        return this.a(plugin, l2, l3);
    }

    @Override
    public SchedulerTask b(Plugin plugin) {
        return this.a(new SpigotSchedulerTask(Bukkit.getScheduler().runTask(plugin, (Runnable)this)));
    }

    @Override
    public SchedulerTask c(Plugin plugin) {
        return this.a(new SpigotSchedulerTask(Bukkit.getScheduler().runTaskAsynchronously(plugin, (Runnable)this)));
    }

    @Override
    public SchedulerTask a(Plugin plugin, long l2) {
        return this.a(new SpigotSchedulerTask(Bukkit.getScheduler().runTaskLater(plugin, (Runnable)this, l2)));
    }

    @Override
    public SchedulerTask b(Plugin plugin, long l2) {
        return this.a(new SpigotSchedulerTask(Bukkit.getScheduler().runTaskLaterAsynchronously(plugin, (Runnable)this, l2)));
    }

    @Override
    public SchedulerTask a(Plugin plugin, long l2, long l3) {
        return this.a(new SpigotSchedulerTask(Bukkit.getScheduler().runTaskTimer(plugin, (Runnable)this, l2, l3)));
    }

    @Override
    public SchedulerTask b(Plugin plugin, long l2, long l3) {
        return this.a(new SpigotSchedulerTask(Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, (Runnable)this, l2, l3)));
    }
}

