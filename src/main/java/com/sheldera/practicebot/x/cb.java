/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.bT;

public class cb {
    private static final bT[] jj = new bT[aq.h1];
    private static int eB;
    private static int fB;

    private cb() {
    }

    static synchronized bT dn() {
        ++fB;
        if (eB == 0) {
            return bT.di();
        }
        return jj[--eB];
    }

    static synchronized void c(bT bT2) {
        --fB;
        if (eB < jj.length) {
            cb.jj[cb.eB++] = bT2;
        }
    }

    public static int ce() {
        return fB;
    }

    static {
        fB = 0;
    }
}

