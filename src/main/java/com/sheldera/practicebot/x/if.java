/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.practicebot.x.id;
import com.sheldera.practicebot.x.ig;
import java.util.Objects;
import java.util.function.Consumer;

public class if {
    private static id bmX;
    private static SchedulerTask bmY;

    if() {
    }

    public static void a(String string, Consumer<ig> consumer) {
        Objects.requireNonNull(string);
        if (bmX == null) {
            if.qm();
        }
        bmX.a(string, consumer);
    }

    public static void b(String string, Consumer<ig> consumer) {
        Objects.requireNonNull(string);
        if (bmX == null) {
            if.qm();
        }
        bmX.b(string, consumer);
    }

    private static void qm() {
        if (bmY != null) {
            bmY.cancel();
        }
        bmX = new id();
        bmY = NexusCoreAPI.in().b(bmX, 21L, 20L);
    }

    public static void reset() {
        if.qm();
    }

    public static void shutdown() {
        if (bmY != null) {
            bmY.cancel();
            bmY = null;
        }
    }
}

