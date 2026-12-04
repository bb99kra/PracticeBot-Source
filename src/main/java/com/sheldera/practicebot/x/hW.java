/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.practicebot.x.hY;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

class hW
extends SchedulerRunnable {
    final Queue<hY> bmA = new ConcurrentLinkedQueue<hY>();

    hW() {
    }

    @Override
    public void run() {
        hY hY2;
        while ((hY2 = this.bmA.poll()) != null) {
            hY2.bmH.getSkinTracker().v(hY2.bmI);
        }
    }
}

