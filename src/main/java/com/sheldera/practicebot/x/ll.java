/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.practicebot.x.lk;
import org.bukkit.entity.Entity;

class ll
implements Runnable {
    final Entity bMn;
    private final Runnable bMo;
    private final Runnable bMp;
    private final Runnable bMq;
    private final SchedulerTask bMr;

    public ll(Entity entity, Runnable runnable) {
        this.bMn = entity;
        this.bMq = runnable;
        this.bMo = () -> {
            if (!this.bMn.isValid()) {
                lk.w(this.bMn);
                return;
            }
            this.bMq.run();
        };
        this.bMp = () -> lk.w(this.bMn);
        this.bMr = SpigotUtil.oF() ? NexusCoreAPI.in().a(this.bMn, this.bMo, this.bMp, 1L, 1L) : null;
    }

    @Override
    public void run() {
        this.bMo.run();
    }

    void cancel() {
        if (this.bMr != null && !this.bMr.isCancelled()) {
            this.bMr.cancel();
        }
    }
}

