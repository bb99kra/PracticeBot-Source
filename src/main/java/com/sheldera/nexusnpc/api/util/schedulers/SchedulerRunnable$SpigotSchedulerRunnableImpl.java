/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.util.schedulers;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.nexusnpc.api.util.schedulers.runnables.SpigotSchedulerRunnable;

final class SchedulerRunnable$SpigotSchedulerRunnableImpl
extends SpigotSchedulerRunnable {
    private final SchedulerRunnable aOa;

    SchedulerRunnable$SpigotSchedulerRunnableImpl(SchedulerRunnable schedulerRunnable) {
        this.aOa = schedulerRunnable;
    }

    @Override
    public void run() {
        this.aOa.run();
    }

    @Override
    protected SchedulerTask a(SchedulerTask schedulerTask) {
        this.aOa.a(schedulerTask);
        return schedulerTask;
    }
}

