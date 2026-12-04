/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.Y;
import com.sheldera.practicebot.x.aC;

class aD {
    private final Y<T>[] fP = E.a(Y.class, 64);
    private int size = 0;
    final /* synthetic */ aC fQ;

    public aD(aC aC2) {
        this.fQ = aC2;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public Y<T> e(S s2) {
        Y y2;
        if ((y2 = this.fP[this.size++]) == null) {
            y2 = new Y(aC.a(this.fQ), aC.b(this.fQ));
            this.fP[this.size - 1] = y2;
        }
        y2.a(aC.c(this.fQ), aC.d(this.fQ), s2, aC.e(this.fQ));
        return y2;
    }

    public Y<T> ck() {
        return this.fP[this.size - 1];
    }

    public Y<T> cl() {
        return this.fP[--this.size];
    }

    static /* synthetic */ int a(aD aD2, int n2) {
        aD2.size = n2;
        return aD2.size;
    }

    static /* synthetic */ int a(aD aD2) {
        return aD2.size;
    }
}

