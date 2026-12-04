/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cO;
import com.sheldera.practicebot.x.cU;

class cV {
    private final cO<T>[] lz = E.a(cO.class, 64);
    private int size = 0;
    final /* synthetic */ cU lA;

    cV(cU cU2) {
        this.lA = cU2;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public cO<T> d(cF cF2, long[] lArray) {
        cO cO2;
        if ((cO2 = this.lz[this.size++]) == null) {
            cO2 = new cO(cU.a(this.lA));
            this.lz[this.size - 1] = cO2;
        }
        cO2.a(cU.b(this.lA), cU.c(this.lA), cF2, cU.d(this.lA), lArray);
        return cO2;
    }

    public cO<T> dQ() {
        return this.lz[this.size - 1];
    }

    public cO<T> dR() {
        return this.lz[--this.size];
    }

    static /* synthetic */ int a(cV cV2, int n2) {
        cV2.size = n2;
        return cV2.size;
    }
}

