/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitTask
 */
package com.sheldera.nexusnpc.api.util.schedulers.adapter;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

public class SpigotSchedulerTask
implements SchedulerTask {
    private final BukkitTask aOh;

    public SpigotSchedulerTask(BukkitTask bukkitTask) {
        this.aOh = bukkitTask;
    }

    @Override
    public void cancel() {
        this.aOh.cancel();
    }

    public BukkitTask oS() {
        return this.aOh;
    }

    @Override
    public Plugin im() {
        return this.aOh.getOwner();
    }

    @Override
    public boolean isCancelled() {
        return this.aOh.isCancelled();
    }

    @Override
    public boolean oQ() {
        return false;
    }

    @Override
    public /* synthetic */ Object oP() {
        return this.oS();
    }
}

