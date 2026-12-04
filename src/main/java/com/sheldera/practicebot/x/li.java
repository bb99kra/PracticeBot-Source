/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.metadata.MetadataValue
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lh;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.metadata.MetadataValue;

class li
extends SchedulerRunnable {
    final /* synthetic */ NPC bMb;
    final /* synthetic */ Player bMc;
    private static final /* synthetic */ String bMd;

    li(lh lh2, NPC nPC, Player player) {
        this.bMb = nPC;
        this.bMc = player;
    }

    @Override
    public void cancel() {
        super.cancel();
        this.bMb.mV();
    }

    @Override
    public void run() {
        if (!(this.bMc.isValid() && this.bMc.hasMetadata(bMd) && ((MetadataValue)this.bMc.getMetadata(bMd).get(0)).asBoolean())) {
            this.cancel();
            return;
        }
        if (!lc.getPassengers(this.bMb.jw()).contains(this.bMc)) {
            lc.mount(this.bMb.jw(), (Entity)this.bMc);
        }
    }

    static {
        bMd = nL.h("1I55pUVsec+JlCC5NXvoCA==", -2136837843);
    }
}

