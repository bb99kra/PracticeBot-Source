/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.nexusnpc.api.util.schedulers.adapter;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import org.bukkit.plugin.Plugin;

public class FoliaSchedulerTask
implements SchedulerTask {
    private final ScheduledTask aOf;

    public FoliaSchedulerTask(ScheduledTask scheduledTask) {
        this.aOf = scheduledTask;
    }

    @Override
    public void cancel() {
        this.aOf.cancel();
    }

    public ScheduledTask oR() {
        return this.aOf;
    }

    @Override
    public Plugin im() {
        return this.aOf.getOwningPlugin();
    }

    @Override
    public boolean isCancelled() {
        return this.aOf.isCancelled();
    }

    @Override
    public boolean oQ() {
        return this.aOf.isRepeatingTask();
    }

    @Override
    public /* synthetic */ Object oP() {
        return this.oR();
    }
}

