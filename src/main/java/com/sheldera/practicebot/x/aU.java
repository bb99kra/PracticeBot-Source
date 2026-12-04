/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aN;
import com.sheldera.practicebot.x.aO;
import com.sheldera.practicebot.x.aT;
import com.sheldera.practicebot.x.g;

public class aU<T> {
    private static final long hj = Long.MAX_VALUE;
    private static final long hk = -1L;
    private boolean eL;
    private long eV;
    private aT<T> hl;
    private aT<T> hm;
    private int eX;
    private int fn;
    private int fx = 0;
    private int fb;
    private long hn;
    private long fp;
    private long fq;
    private long ho;
    private long hp;
    private boolean fr;

    private void c(aT<T> aT2, long l2) {
        int n2;
        this.hn = l2;
        this.eV = -1L;
        this.hl = null;
        this.eX = 0;
        this.fx = 0;
        this.hm = aT2;
        this.eL = aT2.bE();
        this.fn = aT2.bG();
        this.eX = aT2.bJ();
        if (!this.eL) {
            this.fb = aT.bf(6) + 6 * aT2.bM();
        }
        this.fr = false;
        long l3 = 63L;
        int n3 = Long.bitCount(this.fp | (this.fq ^ 0xFFFFFFFFFFFFFFFFL) & l3);
        long l4 = 1L << 6 - n3;
        this.fr = this.eL ? l4 < l3 : (double)this.fn > (double)l4 * (double)(n2 = 64 - Long.numberOfLeadingZeros(this.fn) + 1);
    }

    boolean a(g<T> g2) {
        this.c(g2);
        return this.eV != Long.MAX_VALUE;
    }

    boolean cG() {
        return this.hl != null;
    }

    private boolean a(int n2, long l2, g<T> g2) {
        Object object = this.hm.bk(n2);
        if (object == null) {
            return false;
        }
        this.hn = this.hm.b(n2, l2, this.hn);
        if (object instanceof aT) {
            aT aT2 = (aT)object;
            long l3 = -1L << (aT2.bM() + 1) * 6;
            if (((this.hn | this.ho) & this.hp & l3) != (this.hn & l3)) {
                return false;
            }
            this.hl = aT2;
        } else {
            if (((this.hn | this.ho) & this.hp) != this.hn) {
                return false;
            }
            this.hl = null;
            this.hm.g(n2, g2.af());
            g2.c(object == aO.gG ? null : object);
        }
        g2.e(this.hn);
        return true;
    }

    private long b(g<T> g2) {
        int n2;
        long l2 = this.eV;
        do {
            if (l2 == -1L) {
                l2 = this.fp;
                continue;
            }
            if ((l2 = aO.a(l2, this.fp, this.fq)) > this.fp) continue;
            return Long.MAX_VALUE;
        } while ((n2 = this.hm.d(l2, 6)) < 0 || !this.a(n2, l2, g2));
        return l2;
    }

    private void c(g<T> g2) {
        if (this.fr) {
            this.eV = this.b(g2);
        } else if (this.eL) {
            this.d(g2);
        } else {
            this.e(g2);
        }
    }

    private void d(g<T> g2) {
        long l2;
        long l3 = l2 = this.eV == -1L ? this.fp : this.eV + 1L;
        while (l2 <= this.fq) {
            if (this.k(l2) && this.a((int)l2, l2, g2)) {
                this.eV = l2;
                return;
            }
            ++l2;
        }
        this.eV = Long.MAX_VALUE;
    }

    private void e(g<T> g2) {
        while (++this.fx <= this.fn) {
            long l2 = aN.g(this.hm.eK, this.eX, aT.bf(6));
            this.eX += this.fb;
            if (this.k(l2)) {
                if (!this.a(this.fx - 1, l2, g2)) continue;
                this.eV = l2;
                return;
            }
            if (l2 <= this.fq) continue;
            break;
        }
        this.eV = Long.MAX_VALUE;
    }

    private boolean k(long l2) {
        return ((l2 | this.fp) & this.fq) == l2;
    }

    public aT<T> cH() {
        return this.hl;
    }

    public aT<T> cI() {
        return this.hm;
    }

    private void f(long l2, long l3) {
        int n2 = this.hm.bM();
        this.fp = aT.e(l2, n2);
        this.fq = aT.e(l3, n2);
        this.ho = l2;
        this.hp = l3;
    }

    boolean g(long l2, long l3) {
        this.f(l2, l3);
        if (this.eV >= this.fq) {
            return false;
        }
        if (this.eV < this.fp) {
            this.eV = -1L;
            return true;
        }
        if (this.fr && !this.k(this.eV)) {
            long l4;
            for (l4 = this.eV - 1L; !this.k(l4) && l4 > -1L; --l4) {
            }
            this.eV = l4;
        }
        return true;
    }

    void a(long l2, long l3, long l4, aT<T> aT2) {
        this.hm = aT2;
        this.f(l2, l3);
        this.c(aT2, l4);
    }

    boolean h(long l2, long l3) {
        long l4 = -1L << this.hm.bM() + 1;
        return (this.hn | l4 ^ 0xFFFFFFFFFFFFFFFFL) >= l2 && (this.hn & l4) <= l3;
    }

    public long cJ() {
        return this.hn;
    }
}

