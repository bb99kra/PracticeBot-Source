/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.dA;
import com.sheldera.practicebot.x.dG;
import com.sheldera.practicebot.x.dr;

class dH {
    private final dA<T>[] nh = E.a(dA.class, 64);
    private int size = 0;
    final /* synthetic */ dG ni;

    dH(dG dG2) {
        this.ni = dG2;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public dA<T> d(dr dr2, long[] lArray) {
        dA dA2;
        if ((dA2 = this.nh[this.size++]) == null) {
            dA2 = new dA(dG.a(this.ni));
            this.nh[this.size - 1] = dA2;
        }
        dA2.a(dG.b(this.ni), dG.c(this.ni), dr2, dG.d(this.ni), lArray);
        return dA2;
    }

    public dA<T> eD() {
        return this.nh[this.size - 1];
    }

    public dA<T> eE() {
        return this.nh[--this.size];
    }

    static /* synthetic */ int a(dH dH2, int n2) {
        dH2.size = n2;
        return dH2.size;
    }
}

