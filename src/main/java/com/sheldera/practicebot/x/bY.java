/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.bS;
import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.bW;
import com.sheldera.practicebot.x.bX;
import com.sheldera.practicebot.x.cs;
import com.sheldera.practicebot.x.cv;
import com.sheldera.practicebot.x.g;
import com.sheldera.practicebot.x.t;

final class bY {
    private bT iS;
    private cv<Object> jc;
    private int fn;
    private int fo = 0;
    private long fp;
    private long fq;
    private boolean fr;
    final /* synthetic */ bW jd;

    private bY(bW bW2) {
        this.jd = bW2;
    }

    void a(bT bT2, long l2, long l3) {
        this.iS = bT2;
        boolean bl2 = bT2.bF();
        this.fn = bT2.bG();
        this.fo = 0;
        this.fp = l2;
        this.fq = l3;
        this.fr = false;
        if (bl2) {
            if (this.jc == null) {
                this.jc = bT2.c(bW.a(this.jd), this.fp, this.fq);
            } else {
                this.jc.a(bT2.dj(), this.fp, this.fq);
            }
        }
        if (bW.a(this.jd) > 6) {
            this.h(bl2);
        }
        this.bQ();
    }

    private void h(boolean bl2) {
        long l2 = -1L << bW.a(this.jd) ^ 0xFFFFFFFFFFFFFFFFL;
        int n2 = Long.bitCount(this.fp | (this.fq ^ 0xFFFFFFFFFFFFFFFFL) & l2);
        long l3 = 1L << bW.a(this.jd) - n2;
        if (bl2) {
            int n3 = this.iS.bD();
            int n4 = 64 - Long.numberOfLeadingZeros(n3);
            boolean bl3 = this.fr = bW.a(this.jd) < 50 && (double)n3 > (double)l3 * (double)n4 * 2.0;
            if (!this.fr) {
                this.jc.a(this.iS.dj(), this.fp, this.fq);
            }
        } else {
            int n5;
            this.fr = this.iS.bE() ? l3 < l2 : (double)this.fn > (double)l3 * (double)(n5 = 64 - Long.numberOfLeadingZeros(this.fn) + 1);
        }
    }

    private void n(t<T> t2) {
        bW.b(this.jd).w(t2);
    }

    private void a(bT bT2, t<T> t2) {
        if (t2 != null) {
            bW.b(this.jd).v(t2);
        }
        if (bW.b(this.jd).m(bW.c(this.jd), bT2.bM() + 1)) {
            bW.a(this.jd, bT2);
        }
    }

    private void c(int n2, long l2) {
        t<Object> t2 = bW.b(this.jd).ct();
        long[] lArray = t2.ae();
        Object object = this.iS.a(n2, l2, bW.c(this.jd), lArray, bW.d(this.jd), bW.e(this.jd));
        if (object == null) {
            bW.b(this.jd).v(t2);
            return;
        }
        if (object instanceof bT) {
            this.a((bT)object, t2);
            return;
        }
        t2.c(object);
        this.n(t2);
    }

    private void a(long l2, Object object, t<T> t2) {
        if (!this.iS.a(l2, object, t2, bW.c(this.jd), bW.d(this.jd), bW.e(this.jd))) {
            return;
        }
        this.n(t2);
    }

    private void bP() {
        long l2 = this.fp;
        do {
            int n2;
            if ((n2 = this.iS.d(l2, bW.a(this.jd))) < 0) continue;
            this.c(n2, l2);
        } while ((l2 = cs.a(l2, this.fp, this.fq)) > this.fp && bW.b(this.jd).size() < bW.f(this.jd));
    }

    private void bQ() {
        if (this.iS.bF()) {
            this.bT();
            return;
        }
        if (this.fr) {
            this.bP();
        } else if (this.iS.bE()) {
            this.bR();
        } else {
            this.bS();
        }
    }

    private void bR() {
        long l2 = this.fp;
        while (bW.b(this.jd).size() < bW.f(this.jd)) {
            if (this.k(l2)) {
                this.c((int)l2, l2);
            }
            if (++l2 <= this.fq) continue;
            break;
        }
    }

    private void bS() {
        int n2 = this.iS.bJ();
        int n3 = bT.bs(bW.a(this.jd)) + bW.a(this.jd) * this.iS.cP();
        while (bW.b(this.jd).size() < bW.f(this.jd) && ++this.fo <= this.fn) {
            long l2 = bS.g(this.iS.cQ(), n2, bT.bs(bW.a(this.jd)));
            n2 += n3;
            if (!this.k(l2)) {
                if (l2 <= this.fq) continue;
                break;
            }
            this.c(this.fo - 1, l2);
        }
    }

    private void bT() {
        if (this.fr) {
            this.bV();
        } else {
            this.bU();
        }
    }

    private void bU() {
        while (this.jc.hasNext() && bW.b(this.jd).size() < bW.f(this.jd)) {
            Object object;
            g<Object> g2 = this.jc.ar();
            Object object2 = g2.value();
            if (object2 instanceof bT) {
                object = (bT)object2;
                if (!this.iS.a(((bT)object).bL(), g2.af(), bW.c(this.jd), bW.d(this.jd), bW.e(this.jd))) continue;
                this.a((bT)object, null);
                continue;
            }
            object = bW.b(this.jd).ct();
            System.arraycopy(g2.af(), 0, ((t)object).ae(), 0, bW.a(this.jd));
            this.a(g2.ao(), object2, (t)object);
        }
    }

    private void bV() {
        long l2 = this.fp;
        while (bW.b(this.jd).size() < bW.f(this.jd)) {
            t t2 = bW.b(this.jd).ct();
            Object object = this.iS.a(l2, t2.ae(), bW.c(this.jd));
            if (object instanceof bT) {
                bT bT2 = (bT)object;
                if (this.iS.a(bT2.bL(), t2.ae(), bW.c(this.jd), bW.d(this.jd), bW.e(this.jd))) {
                    this.a(bT2, t2);
                }
            } else if (object != null) {
                this.a(l2, object, t2);
            }
            if ((l2 = cs.a(l2, this.fp, this.fq)) > this.fp) continue;
            break;
        }
    }

    private boolean k(long l2) {
        return ((l2 | this.fp) & this.fq) == l2;
    }

    /* synthetic */ bY(bW bW2, bX bX2) {
        this(bW2);
    }
}

