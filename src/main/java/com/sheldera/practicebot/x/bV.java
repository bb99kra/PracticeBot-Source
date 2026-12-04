/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.bS;
import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.ci;
import com.sheldera.practicebot.x.cx;
import com.sheldera.practicebot.x.g;
import com.sheldera.practicebot.x.v;

public class bV<T> {
    private final int iW;
    private bT iS;
    private cx<Object> iT;
    private long[] im;
    private final long iX;

    public bV(int n2) {
        this.iW = n2;
        this.iX = (1L << n2) - 1L;
    }

    private void a(bT bT2, ci<T> ci2, long[] lArray) {
        this.iS = bT2;
        this.im = lArray;
        this.a(ci2);
    }

    private void a(int n2, long l2, ci<T> ci2) {
        if (this.iS.bO()[n2] == null) {
            return;
        }
        v<Object> v2 = ci2.cs();
        long[] lArray = v2.ae();
        System.arraycopy(this.im, 0, lArray, 0, this.im.length);
        Object object = this.iS.a(n2, l2, lArray, lArray);
        if (object == null) {
            throw new IllegalStateException();
        }
        if (object instanceof bT) {
            v2.i(object);
        } else {
            v2.h(object);
        }
        ci2.w(v2);
    }

    private void a(long[] lArray, Object object, ci<T> ci2) {
        v<Object> v2 = ci2.cs();
        if (object instanceof bT) {
            bT bT2 = (bT)object;
            System.arraycopy(lArray, 0, v2.ae(), 0, lArray.length);
            v2.i(bT2);
        } else {
            System.arraycopy(lArray, 0, v2.ae(), 0, lArray.length);
            v2.h(object);
        }
        ci2.w(v2);
    }

    private void a(ci<T> ci2) {
        if (this.iS.bF()) {
            this.d(ci2);
        } else if (this.iS.bE()) {
            this.b(ci2);
        } else {
            this.c(ci2);
        }
    }

    private void b(ci<T> ci2) {
        long l2 = 0L;
        do {
            this.a((int)l2, l2, ci2);
        } while (++l2 <= this.iX);
    }

    private void c(ci<T> ci2) {
        int n2 = this.iS.bJ();
        int n3 = bT.bs(this.iW) + this.iW * this.iS.cP();
        int n4 = 0;
        int n5 = this.iS.bG();
        while (n4 < n5) {
            long l2 = bS.g(this.iS.cQ(), n2, bT.bs(this.iW));
            n2 += n3;
            this.a(++n4 - 1, l2, ci2);
        }
    }

    private void d(ci<T> ci2) {
        if (this.iT == null) {
            this.iT = new cx(this.iW);
        }
        this.iT.b(this.iS.dj(), 0L, Long.MAX_VALUE);
        while (this.iT.hasNext()) {
            g<Object> g2 = this.iT.ar();
            this.a(g2.af(), g2.value(), ci2);
        }
    }

    void b(bT bT2, ci<T> ci2, long[] lArray) {
        this.a(bT2, ci2, lArray);
    }
}

