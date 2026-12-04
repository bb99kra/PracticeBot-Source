/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.nL;
import java.util.function.Supplier;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;

class lj
extends SchedulerRunnable {
    final /* synthetic */ Player bMe;
    final /* synthetic */ Supplier bMf;
    final /* synthetic */ lh bMg;
    private static final /* synthetic */ String bMh;

    lj(lh lh2, Player player, Supplier supplier) {
        this.bMe = player;
        this.bMf = supplier;
        this.bMg = lh2;
    }

    @Override
    public void run() {
        if (!lc.isValid((Entity)this.bMe)) {
            this.cancel();
            return;
        }
        lc.playAnimation(lh.STOP_USE_ITEM, this.bMe, (Iterable)this.bMf.get());
        lc.playAnimation(this.bMg, this.bMe, (Iterable)this.bMf.get());
        if (!this.bMe.hasMetadata(bMh)) {
            this.bMe.setMetadata(bMh, (MetadataValue)new FixedMetadataValue(NexusCoreAPI.im(), (Object)this));
        }
    }

    static {
        bMh = nL.h("RbTpBEQad37jgm067eeNjwwPjA==", -533648606);
    }
}

