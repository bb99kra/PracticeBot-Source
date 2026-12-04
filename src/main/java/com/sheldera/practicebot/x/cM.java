/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cG;
import com.sheldera.practicebot.x.cK;
import com.sheldera.practicebot.x.cL;
import com.sheldera.practicebot.x.dk;
import com.sheldera.practicebot.x.t;

final class cM {
    private final dk lh = new dk();
    private long fp;
    private long fq;
    final /* synthetic */ cK li;

    private cM(cK cK2) {
        this.li = cK2;
    }

    void b(cF cF2, long[] lArray) {
        this.a(cF2, cK.a(this.li), cK.b(this.li), lArray);
        this.lh.a(cF2.dE(), this.fp, this.fq, cF2.bG());
        this.bQ();
    }

    private void c(cF cF2, long[] lArray) {
        if (cK.c(this.li).m(lArray, cF2.bM() + 1)) {
            cK.a(this.li, cF2, lArray);
        }
    }

    private void a(cG cG2) {
        t<Object> t2 = cK.c(this.li).ct();
        t2.h(cG2.af());
        t2.h(cG2.ag());
        cK.c(this.li).w(t2);
    }

    private void b(cG cG2) {
        Object object = cG2.ag();
        if (object instanceof cF) {
            this.c((cF)object, cG2.af());
        } else if (object != null) {
            this.a(cG2);
        }
    }

    private void bQ() {
        this.bT();
    }

    private void bT() {
        this.bU();
    }

    private void bU() {
        while (this.lh.dX() && cK.c(this.li).size() < cK.d(this.li)) {
            cG cG2 = this.lh.dY();
            this.b(cG2);
        }
    }

    private void a(cF cF2, long[] lArray, long[] lArray2, long[] lArray3) {
        long l2 = 1L << cF2.bM();
        long l3 = -1L << cF2.bM();
        long l4 = 0L;
        long l5 = 0L;
        if (l2 >= 0L) {
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                l4 <<= 1;
                l5 <<= 1;
                long l6 = (lArray3[i2] | l2) & l3;
                if (lArray[i2] >= l6) {
                    l4 |= 1L;
                }
                if (lArray2[i2] < l6) continue;
                l5 |= 1L;
            }
        } else {
            for (int i3 = 0; i3 < lArray.length; ++i3) {
                l4 <<= 1;
                l5 <<= 1;
                if (lArray[i3] < 0L) {
                    l5 |= 1L;
                }
                if (lArray2[i3] >= 0L) continue;
                l4 |= 1L;
            }
        }
        this.fp = l4;
        this.fq = l5;
    }

    /* synthetic */ cM(cK cK2, cL cL2) {
        this(cK2);
    }
}

