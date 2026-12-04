/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.practicebot.x.hT;
import com.sheldera.practicebot.x.hX;
import com.sheldera.practicebot.x.hY;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.HashSet;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

class hV
extends SchedulerRunnable {
    final /* synthetic */ hT bmy;
    private static final /* synthetic */ String bmz;

    hV(hT hT2) {
        this.bmy = hT2;
    }

    @Override
    public void run() {
        if (this.bmy.bmg.isEmpty() || this.bmy.bmh.isEmpty()) {
            return;
        }
        ArrayList<hZ> arrayList = new ArrayList<hZ>(10);
        HashSet hashSet = Sets.newHashSet();
        for (Player player : Bukkit.getOnlinePlayers()) {
            hashSet.add(player.getUniqueId());
            if (player.hasMetadata(bmz)) continue;
            this.bmy.a(player, arrayList);
            for (hZ hZ2 : arrayList) {
                hX hX2 = this.bmy.a(player, false);
                hX2.bmB.add(hZ2);
                this.bmy.bmi.bmA.offer(new hY(player, hZ2));
            }
            arrayList.clear();
        }
        this.bmy.bmh.keySet().removeIf(uUID -> !hashSet.contains(uUID));
    }

    static {
        bmz = nL.h("nbfg", 141012961);
    }
}

