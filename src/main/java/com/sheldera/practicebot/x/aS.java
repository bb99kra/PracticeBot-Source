/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.aR;
import com.sheldera.practicebot.x.aT;
import com.sheldera.practicebot.x.aV;

class aS {
    private final aV<T>[] gZ;
    private int size = 0;
    final /* synthetic */ aR ha;

    public aS(aR aR2, int n2) {
        this.ha = aR2;
        this.gZ = E.a(aV.class, n2);
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public aV<T> b(aT<T> aT2, long l2) {
        aV aV2;
        if ((aV2 = this.gZ[this.size++]) == null) {
            aV2 = new aV();
            this.gZ[this.size - 1] = aV2;
        }
        aV2.a(aR.a(this.ha), aR.b(this.ha), l2, aT2, aR.c(this.ha) && this.size == 1);
        return aV2;
    }

    public aV<T> cC() {
        return this.gZ[this.size - 1];
    }

    public aV<T> cD() {
        return this.gZ[--this.size];
    }

    static /* synthetic */ int a(aS aS2, int n2) {
        aS2.size = n2;
        return aS2.size;
    }
}

