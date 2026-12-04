/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.io.File;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.function.Supplier;

final class eX {
    boolean Qe;
    File Nb;
    ScheduledFuture<?> Qf;
    Supplier<Map<String, Object>> Qg;

    eX(File file, Supplier<Map<String, Object>> supplier) {
        this.Nb = file;
        this.Qg = supplier;
    }

    synchronized void cancel() {
        if (this.Qf != null) {
            this.Qf.cancel(false);
            this.Qf = null;
        }
    }

    synchronized void a(File file, Supplier<Map<String, Object>> supplier) {
        this.Nb = file;
        this.Qg = supplier;
    }
}

