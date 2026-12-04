/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.dB;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.dv;

class dC {
    private final dv<T>[] mX = E.a(dv.class, 64);
    private int size = 0;
    final /* synthetic */ dB mY;

    dC(dB dB2) {
        this.mY = dB2;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public dv<T> a(dr dr2) {
        dv dv2;
        if ((dv2 = this.mX[this.size++]) == null) {
            dv2 = new dv();
            this.mX[this.size - 1] = dv2;
        }
        dv2.a(dr2, dB.a(this.mY));
        return dv2;
    }

    public dv<T> eA() {
        return this.mX[this.size - 1];
    }

    public dv<T> eB() {
        return this.mX[--this.size];
    }

    static /* synthetic */ int a(dC dC2, int n2) {
        dC2.size = n2;
        return dC2.size;
    }
}

