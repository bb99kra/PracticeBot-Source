/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.cz;

public class cD {
    private static final cz<?>[] kO = E.a(cz.class, aq.h1);
    private static int eB;
    private static int fB;

    private cD() {
    }

    static synchronized cz<?> dD() {
        ++fB;
        if (eB == 0) {
            return cz.dA();
        }
        return kO[--eB];
    }

    public static synchronized void b(cz<?> cz2) {
        --fB;
        if (eB < kO.length) {
            cD.kO[cD.eB++] = cz2;
        }
    }

    public static int ce() {
        return fB;
    }

    static {
        fB = 0;
    }
}

