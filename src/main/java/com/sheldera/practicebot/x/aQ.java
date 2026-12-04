/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.aP;
import com.sheldera.practicebot.x.aT;
import com.sheldera.practicebot.x.aU;

class aQ {
    private final aU<T>[] gR;
    private int size = 0;
    final /* synthetic */ aP gS;

    public aQ(aP aP2, int n2) {
        this.gS = aP2;
        this.gR = E.a(aU.class, n2);
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public aU<T> a(aT<T> aT2, long l2) {
        aU aU2;
        if ((aU2 = this.gR[this.size++]) == null) {
            aU2 = new aU();
            this.gR[this.size - 1] = aU2;
        }
        aU2.a(aP.a(this.gS), aP.b(this.gS), l2, aT2);
        return aU2;
    }

    public aU<T> cA() {
        return this.gR[this.size - 1];
    }

    public aU<T> cB() {
        return this.gR[--this.size];
    }

    static /* synthetic */ int a(aQ aQ2, int n2) {
        aQ2.size = n2;
        return aQ2.size;
    }

    static /* synthetic */ int a(aQ aQ2) {
        return aQ2.size;
    }
}

