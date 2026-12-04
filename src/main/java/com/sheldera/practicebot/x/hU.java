/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.practicebot.x.hT;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.nL;
import java.util.List;
import org.bukkit.entity.Player;

class hU
extends SchedulerRunnable {
    final /* synthetic */ Player bmp;
    final /* synthetic */ boolean bmq;
    final /* synthetic */ long bmr;
    final /* synthetic */ hT bms;
    private static final /* synthetic */ String bmt;
    private static final /* synthetic */ String bmu;
    private static final /* synthetic */ String bmv;
    private static final /* synthetic */ String bmw;
    private static final /* synthetic */ String bmx;

    hU(hT hT2, Player player, boolean bl2, long l2) {
        this.bmp = player;
        this.bmq = bl2;
        this.bmr = l2;
        this.bms = hT2;
    }

    @Override
    public void run() {
        List<hZ> list = this.bms.a(this.bmp, this.bmq, false);
        for (hZ hZ2 : list) {
            if (Messaging.ow()) {
                Messaging.d(bmt, hZ2.getBukkitEntity(), bmu, this.bmp, bmv + this.bmr + bmw, this.bmq + bmx);
            }
            hZ2.getSkinTracker().v(this.bmp);
        }
    }

    static {
        bmt = nL.h("fNzraDP51Y/6lU8xP/6iME8=", 1156909916);
        bmu = nL.h("RsM=", 1742927475);
        bmv = nL.h("Rg==", 920845242);
        bmw = nL.h("F/35ODCTgWGlbnfQmHw=", 1503682278);
        bmx = nL.h("8w==", 1425040018);
    }
}

