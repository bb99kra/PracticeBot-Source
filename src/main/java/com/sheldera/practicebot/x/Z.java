/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.aq;

public class Z {
    private static final S[] fA = new S[aq.h1];
    private static int eB;
    private static int fB;

    private Z() {
    }

    static synchronized S cd() {
        ++fB;
        if (eB == 0) {
            return S.aZ();
        }
        return fA[--eB];
    }

    static synchronized void c(S s2) {
        --fB;
        if (eB < fA.length) {
            Z.fA[Z.eB++] = s2;
        }
    }

    public static int ce() {
        return fB;
    }

    static {
        fB = 0;
    }
}

