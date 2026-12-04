/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.FishHook
 *  org.bukkit.event.entity.ProjectileHitEvent
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.practicebot.x.fL;
import com.sheldera.practicebot.x.lc;
import org.bukkit.entity.FishHook;
import org.bukkit.event.entity.ProjectileHitEvent;

class fQ
extends SchedulerRunnable {
    int aPp = 0;
    final /* synthetic */ ProjectileHitEvent aPq;
    final /* synthetic */ fL aPr;

    fQ(fL fL2, ProjectileHitEvent projectileHitEvent) {
        this.aPq = projectileHitEvent;
        this.aPr = fL2;
    }

    @Override
    public void run() {
        if (this.aPp++ > 5 || !this.aPr.aOj.isEnabled()) {
            this.cancel();
            return;
        }
        lc.removeHookIfNecessary((FishHook)this.aPq.getEntity());
    }
}

