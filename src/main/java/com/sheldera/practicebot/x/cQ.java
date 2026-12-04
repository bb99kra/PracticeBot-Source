/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cJ;
import com.sheldera.practicebot.x.cP;

class cQ {
    private final cJ<T>[] lp = E.a(cJ.class, 64);
    private int size = 0;
    final /* synthetic */ cP lq;

    cQ(cP cP2) {
        this.lq = cP2;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public cJ<T> a(cF cF2) {
        cJ cJ2;
        if ((cJ2 = this.lp[this.size++]) == null) {
            cJ2 = new cJ();
            this.lp[this.size - 1] = cJ2;
        }
        cJ2.a(cF2, cP.a(this.lq));
        return cJ2;
    }

    public cJ<T> dN() {
        return this.lp[this.size - 1];
    }

    public cJ<T> dO() {
        return this.lp[--this.size];
    }

    static /* synthetic */ int a(cQ cQ2, int n2) {
        cQ2.size = n2;
        return cQ2.size;
    }
}

