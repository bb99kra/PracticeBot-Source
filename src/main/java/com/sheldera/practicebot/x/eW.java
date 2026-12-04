/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.eV;
import com.sheldera.practicebot.x.nL;
import java.util.concurrent.ThreadFactory;

class eW
implements ThreadFactory {
    private static final /* synthetic */ String Qd;

    eW(eV eV2) {
    }

    @Override
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, Qd);
        thread.setDaemon(true);
        return thread;
    }

    static {
        Qd = nL.h("IN4rcLV2S9onZF+Qb6d2PxXd3g==", 333430703);
    }
}

