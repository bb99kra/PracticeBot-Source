/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.R;
import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.U;
import com.sheldera.practicebot.x.V;
import com.sheldera.practicebot.x.aM;
import com.sheldera.practicebot.x.aP;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.g;
import com.sheldera.practicebot.x.t;

final class W {
    private S eW;
    private aP<Object> fm;
    private int fn;
    private int fo = 0;
    private long fp;
    private long fq;
    private boolean fr;
    final /* synthetic */ U fs;

    private W(U u2) {
        this.fs = u2;
    }

    void a(S s2, long l2, long l3) {
        this.eW = s2;
        boolean bl2 = s2.bF();
        this.fm = null;
        this.fn = s2.bG();
        this.fo = 0;
        this.fp = l2;
        this.fq = l3;
        this.fr = false;
        if (bl2 && this.fm == null) {
            this.fm = s2.a(U.a(this.fs), this.fp, this.fq);
        }
        if (U.a(this.fs) > 6) {
            this.h(bl2);
        }
        this.bQ();
    }

    private void h(boolean bl2) {
        long l2 = -1L << U.a(this.fs) ^ 0xFFFFFFFFFFFFFFFFL;
        int n2 = Long.bitCount(this.fp | (this.fq ^ 0xFFFFFFFFFFFFFFFFL) & l2);
        long l3 = 1L << U.a(this.fs) - n2;
        if (bl2) {
            int n3 = this.eW.bD();
            int n4 = 64 - Long.numberOfLeadingZeros(n3);
            boolean bl3 = this.fr = U.a(this.fs) < 50 && (double)n3 > (double)l3 * (double)n4 * 2.0;
            if (!this.fr) {
                this.fm.a(this.eW.bN(), this.fp, this.fq);
            }
        } else {
            int n5;
            this.fr = this.eW.bE() ? l3 < l2 : (double)this.fn > (double)l3 * (double)(n5 = 64 - Long.numberOfLeadingZeros(this.fn) + 1);
        }
    }

    private void n(t<T> t2) {
        U.b(this.fs).w(t2);
    }

    private void a(S s2, t<T> t2) {
        if (t2 != null) {
            U.b(this.fs).v(t2);
        }
        if (U.b(this.fs).m(U.c(this.fs), s2.bM() + 1)) {
            this.fs.b(s2);
        }
    }

    private void c(int n2, long l2) {
        t<Object> t2 = U.b(this.fs).ct();
        long[] lArray = t2.ae();
        Object object = this.eW.a(n2, l2, U.c(this.fs), lArray, U.d(this.fs), U.e(this.fs));
        if (object == null) {
            U.b(this.fs).v(t2);
            return;
        }
        if (object instanceof S) {
            this.a((S)object, t2);
            return;
        }
        t2.c(object);
        this.n(t2);
    }

    private void a(long l2, Object object, t<T> t2) {
        if (!this.eW.a(l2, object, t2, U.c(this.fs), U.d(this.fs), U.e(this.fs))) {
            return;
        }
        this.n(t2);
    }

    private void bP() {
        long l2 = this.fp;
        do {
            int n2;
            if ((n2 = this.eW.d(l2, U.a(this.fs))) < 0) continue;
            this.c(n2, l2);
        } while ((l2 = aM.a(l2, this.fp, this.fq)) > this.fp && U.b(this.fs).size() < U.f(this.fs));
    }

    private void bQ() {
        if (this.eW.bF()) {
            this.bT();
            return;
        }
        if (this.fr) {
            this.bP();
        } else if (this.eW.bE()) {
            this.bR();
        } else {
            this.bS();
        }
    }

    private void bR() {
        long l2 = this.fp;
        while (U.b(this.fs).size() < U.f(this.fs)) {
            if (this.k(l2)) {
                this.c((int)l2, l2);
            }
            if (++l2 <= this.fq) continue;
            break;
        }
    }

    private void bS() {
        int n2 = this.eW.bJ();
        int n3 = S.aw(U.a(this.fs)) + U.a(this.fs) * this.eW.bM();
        while (U.b(this.fs).size() < U.f(this.fs) && ++this.fo <= this.fn) {
            long l2 = R.g(this.eW.eK, n2, S.aw(U.a(this.fs)));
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
        while (this.fm.hasNext() && U.b(this.fs).size() < U.f(this.fs)) {
            Object object;
            g<Object> g2 = this.fm.ar();
            Object object2 = g2.value();
            if (object2 instanceof S) {
                object = (S)object2;
                aq.a(g2.ao(), this.eW.bM(), U.c(this.fs));
                if (!this.eW.a(((S)object).bL(), g2.af(), U.c(this.fs), U.d(this.fs), U.e(this.fs))) continue;
                this.a((S)object, null);
                continue;
            }
            object = U.b(this.fs).ct();
            System.arraycopy(g2.af(), 0, ((t)object).ae(), 0, U.a(this.fs));
            this.a(g2.ao(), object2, (t)object);
        }
    }

    private void bV() {
        long l2 = this.fp;
        while (U.b(this.fs).size() < U.f(this.fs)) {
            t t2 = U.b(this.fs).ct();
            Object object = this.eW.a(l2, t2.ae(), U.c(this.fs));
            if (object instanceof S) {
                S s2 = (S)object;
                aq.a(l2, this.eW.bM(), U.c(this.fs));
                if (this.eW.a(s2.bL(), t2.ae(), U.c(this.fs), U.d(this.fs), U.e(this.fs))) {
                    this.a(s2, t2);
                }
            } else if (object != null) {
                this.a(l2, object, t2);
            }
            if ((l2 = aM.a(l2, this.fp, this.fq)) > this.fp) continue;
            break;
        }
    }

    private boolean k(long l2) {
        return ((l2 | this.fp) & this.fq) == l2;
    }

    /* synthetic */ W(U u2, V v2) {
        this(u2);
    }
}

