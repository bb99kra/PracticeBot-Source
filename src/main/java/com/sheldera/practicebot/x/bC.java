/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aX;
import com.sheldera.practicebot.x.aY;
import com.sheldera.practicebot.x.bA;
import com.sheldera.practicebot.x.bB;
import com.sheldera.practicebot.x.bR;
import com.sheldera.practicebot.x.t;

final class bC {
    private aY hF;
    private int fn;
    private int fo = 0;
    private long fp;
    private long fq;
    private boolean fr;
    final /* synthetic */ bA hM;

    private bC(bA bA2) {
        this.hM = bA2;
    }

    void a(aY aY2, long l2, long l3) {
        this.hF = aY2;
        this.fn = aY2.bG();
        this.fo = 0;
        this.fp = l2;
        this.fq = l3;
        this.fr = false;
        if (bA.a(this.hM) > 6) {
            this.bZ();
        }
        this.bQ();
    }

    private void bZ() {
        int n2;
        long l2 = -1L << bA.a(this.hM) ^ 0xFFFFFFFFFFFFFFFFL;
        int n3 = Long.bitCount(this.fp | (this.fq ^ 0xFFFFFFFFFFFFFFFFL) & l2);
        long l3 = 1L << bA.a(this.hM) - n3;
        this.fr = this.hF.bE() ? l3 < l2 : (double)this.fn > (double)l3 * (double)(n2 = 64 - Long.numberOfLeadingZeros(this.fn) + 1);
    }

    private void n(t<T> t2) {
        bA.b(this.hM).w(t2);
    }

    private void a(aY aY2, t<T> t2) {
        if (t2 != null) {
            bA.b(this.hM).v(t2);
        }
        if (bA.b(this.hM).m(bA.c(this.hM), aY2.bM() + 1)) {
            bA.a(this.hM, aY2);
        }
    }

    private void c(int n2, long l2) {
        t<Object> t2 = bA.b(this.hM).ct();
        long[] lArray = t2.ae();
        Object object = this.hF.a(n2, l2, bA.c(this.hM), lArray, bA.d(this.hM), bA.e(this.hM));
        if (object == null) {
            bA.b(this.hM).v(t2);
            return;
        }
        if (object instanceof aY) {
            this.a((aY)object, t2);
            return;
        }
        t2.c(object);
        this.n(t2);
    }

    private void bP() {
        long l2 = this.fp;
        do {
            int n2;
            if ((n2 = this.hF.d(l2, bA.a(this.hM))) < 0) continue;
            this.c(n2, l2);
        } while ((l2 = bR.a(l2, this.fp, this.fq)) > this.fp && bA.b(this.hM).size() < bA.f(this.hM));
    }

    private void bQ() {
        if (this.fr) {
            this.bP();
        } else if (this.hF.bE()) {
            this.bR();
        } else {
            this.bS();
        }
    }

    private void bR() {
        long l2 = this.fp;
        while (bA.b(this.hM).size() < bA.f(this.hM)) {
            if (this.k(l2)) {
                this.c((int)l2, l2);
            }
            if (++l2 <= this.fq) continue;
            break;
        }
    }

    private void bS() {
        int n2 = this.hF.bJ();
        int n3 = aY.bm(bA.a(this.hM)) + bA.a(this.hM) * this.hF.cP();
        while (bA.b(this.hM).size() < bA.f(this.hM) && ++this.fo <= this.fn) {
            long l2 = aX.g(this.hF.cQ(), n2, aY.bm(bA.a(this.hM)));
            n2 += n3;
            if (!this.k(l2)) {
                if (l2 <= this.fq) continue;
                break;
            }
            this.c(this.fo - 1, l2);
        }
    }

    private boolean k(long l2) {
        return ((l2 | this.fp) & this.fq) == l2;
    }

    /* synthetic */ bC(bA bA2, bB bB2) {
        this(bA2);
    }
}

