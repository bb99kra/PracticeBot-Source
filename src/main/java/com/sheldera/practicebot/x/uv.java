/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask$ExecutionState
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.java.JavaPlugin
 */
package com.sheldera.practicebot.x;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public final class uv {
    private static final long doY = 50L;
    private static final boolean doZ = uv.Oi();
    private final JavaPlugin dpa;
    private final Set<ScheduledTask> dpb = ConcurrentHashMap.newKeySet();

    public uv(JavaPlugin javaPlugin) {
        this.dpa = javaPlugin;
    }

    public boolean Og() {
        return doZ;
    }

    public void m(Runnable runnable) {
        this.dpa.getServer().getGlobalRegionScheduler().execute((Plugin)this.dpa, this.q(runnable));
    }

    public ScheduledTask n(Runnable runnable) {
        return this.q(this.dpa.getServer().getGlobalRegionScheduler().run((Plugin)this.dpa, scheduledTask -> {
            try {
                runnable.run();
            }
            finally {
                this.dpb.remove(scheduledTask);
            }
        }));
    }

    public ScheduledTask c(Runnable runnable, long l2) {
        return this.q(this.dpa.getServer().getGlobalRegionScheduler().runDelayed((Plugin)this.dpa, scheduledTask -> {
            try {
                runnable.run();
            }
            finally {
                this.dpb.remove(scheduledTask);
            }
        }, uv.by(l2)));
    }

    public ScheduledTask c(Runnable runnable, long l2, long l3) {
        return this.q(this.dpa.getServer().getGlobalRegionScheduler().runAtFixedRate((Plugin)this.dpa, this.p(runnable), uv.by(l2), uv.by(l3)));
    }

    public ScheduledTask c(Location location, Runnable runnable) {
        return this.q(this.dpa.getServer().getRegionScheduler().run((Plugin)this.dpa, location, scheduledTask -> {
            try {
                runnable.run();
            }
            finally {
                this.dpb.remove(scheduledTask);
            }
        }));
    }

    public ScheduledTask b(Location location, Runnable runnable, long l2) {
        return this.q(this.dpa.getServer().getRegionScheduler().runDelayed((Plugin)this.dpa, location, scheduledTask -> {
            try {
                runnable.run();
            }
            finally {
                this.dpb.remove(scheduledTask);
            }
        }, uv.by(l2)));
    }

    public ScheduledTask b(Location location, Runnable runnable, long l2, long l3) {
        return this.q(this.dpa.getServer().getRegionScheduler().runAtFixedRate((Plugin)this.dpa, location, this.p(runnable), uv.by(l2), uv.by(l3)));
    }

    public ScheduledTask c(Entity entity, Runnable runnable) {
        return this.b(entity, runnable, () -> {});
    }

    public ScheduledTask b(Entity entity, Runnable runnable, Runnable runnable2) {
        return this.q(entity.getScheduler().run((Plugin)this.dpa, scheduledTask -> {
            try {
                runnable.run();
            }
            finally {
                this.dpb.remove(scheduledTask);
            }
        }, this.q(runnable2)));
    }

    public ScheduledTask b(Entity entity, Runnable runnable, long l2) {
        return this.a(entity, runnable, () -> {}, l2);
    }

    public ScheduledTask a(Entity entity, Runnable runnable, Runnable runnable2, long l2) {
        return this.q(entity.getScheduler().runDelayed((Plugin)this.dpa, scheduledTask -> {
            try {
                runnable.run();
            }
            finally {
                this.dpb.remove(scheduledTask);
            }
        }, this.q(runnable2), uv.by(l2)));
    }

    public ScheduledTask b(Entity entity, Runnable runnable, Runnable runnable2, long l2, long l3) {
        return this.q(entity.getScheduler().runAtFixedRate((Plugin)this.dpa, this.p(runnable), this.q(runnable2), uv.by(l2), uv.by(l3)));
    }

    public ScheduledTask o(Runnable runnable) {
        return this.q(this.dpa.getServer().getAsyncScheduler().runNow((Plugin)this.dpa, scheduledTask -> {
            try {
                runnable.run();
            }
            finally {
                this.dpb.remove(scheduledTask);
            }
        }));
    }

    public ScheduledTask d(Runnable runnable, long l2) {
        return this.q(this.dpa.getServer().getAsyncScheduler().runDelayed((Plugin)this.dpa, scheduledTask -> {
            try {
                runnable.run();
            }
            finally {
                this.dpb.remove(scheduledTask);
            }
        }, uv.ab(l2), TimeUnit.MILLISECONDS));
    }

    public void Oh() {
        for (ScheduledTask scheduledTask : (ScheduledTask[])this.dpb.toArray(ScheduledTask[]::new)) {
            scheduledTask.cancel();
        }
        this.dpb.clear();
        this.dpa.getServer().getGlobalRegionScheduler().cancelTasks((Plugin)this.dpa);
        this.dpa.getServer().getAsyncScheduler().cancelTasks((Plugin)this.dpa);
    }

    private Consumer<ScheduledTask> p(Runnable runnable) {
        return scheduledTask -> {
            if (!this.dpa.isEnabled()) {
                scheduledTask.cancel();
                this.dpb.remove(scheduledTask);
                return;
            }
            runnable.run();
        };
    }

    private Runnable q(Runnable runnable) {
        return () -> {
            if (this.dpa.isEnabled()) {
                runnable.run();
            }
        };
    }

    private ScheduledTask q(ScheduledTask scheduledTask) {
        if (scheduledTask != null) {
            this.dpb.add(scheduledTask);
            ScheduledTask.ExecutionState executionState = scheduledTask.getExecutionState();
            if (executionState == ScheduledTask.ExecutionState.FINISHED || executionState == ScheduledTask.ExecutionState.CANCELLED || executionState == ScheduledTask.ExecutionState.CANCELLED_RUNNING) {
                this.dpb.remove(scheduledTask);
            }
        }
        return scheduledTask;
    }

    private static long by(long l2) {
        return Math.max(1L, l2);
    }

    private static long ab(long l2) {
        long l3 = Math.max(0L, l2);
        if (l3 > 184467440737095516L) {
            return Long.MAX_VALUE;
        }
        return l3 * 50L;
    }

    private static boolean Oi() {
        try {
            Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
            return true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            return false;
        }
    }
}

