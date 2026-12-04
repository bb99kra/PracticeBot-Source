/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.util.schedulers;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.nexusnpc.api.util.schedulers.runnables.FoliaSchedulerRunnable;

final class SchedulerRunnable$FoliaSchedulerRunnableImpl
extends FoliaSchedulerRunnable {
    private final SchedulerRunnable aNZ;

    SchedulerRunnable$FoliaSchedulerRunnableImpl(SchedulerRunnable schedulerRunnable) {
        this.aNZ = schedulerRunnable;
    }

    @Override
    public void run() {
        this.aNZ.run();
    }

    @Override
    protected SchedulerTask a(SchedulerTask schedulerTask) {
        this.aNZ.a(schedulerTask);
        return schedulerTask;
    }
}

