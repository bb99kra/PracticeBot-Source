/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.aY;
import com.sheldera.practicebot.x.bE;
import com.sheldera.practicebot.x.bK;

class bL {
    private final bE<T>[] ir = E.a(bE.class, 64);
    private int size = 0;
    final /* synthetic */ bK is;

    bL(bK bK2) {
        this.is = bK2;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public bE<T> c(aY aY2) {
        bE bE2;
        if ((bE2 = this.ir[this.size++]) == null) {
            bE2 = new bE(bK.a(this.is), bK.b(this.is));
            this.ir[this.size - 1] = bE2;
        }
        bE2.a(bK.c(this.is), bK.d(this.is), aY2, bK.e(this.is));
        return bE2;
    }

    public bE<T> da() {
        return this.ir[this.size - 1];
    }

    public bE<T> db() {
        return this.ir[--this.size];
    }

    static /* synthetic */ int a(bL bL2, int n2) {
        bL2.size = n2;
        return bL2.size;
    }

    static /* synthetic */ int a(bL bL2) {
        return bL2.size;
    }
}

