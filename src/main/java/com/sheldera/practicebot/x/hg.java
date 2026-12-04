/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.practicebot.x.he;
import java.util.function.Consumer;

class hg
extends SchedulerRunnable {
    final /* synthetic */ Consumer bho;

    hg(he he2, Consumer consumer) {
        this.bho = consumer;
    }

    @Override
    public void run() {
        this.bho.accept(this::cancel);
    }
}

