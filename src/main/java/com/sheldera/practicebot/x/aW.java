/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.aT;
import com.sheldera.practicebot.x.aq;

public class aW {
    private static final aT<?>[] hw = E.a(aT.class, aq.h1);
    private static int eB;
    private static int fB;

    private aW() {
    }

    static synchronized aT<?> cL() {
        ++fB;
        if (eB == 0) {
            return aT.cE();
        }
        return hw[--eB];
    }

    public static synchronized void b(aT<?> aT2) {
        --fB;
        if (eB < hw.length) {
            aW.hw[aW.eB++] = aT2;
        }
    }

    public static int ce() {
        return fB;
    }

    static {
        fB = 0;
    }
}

