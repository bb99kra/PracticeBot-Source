/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ct;
import com.sheldera.practicebot.x.cu;
import com.sheldera.practicebot.x.cz;
import com.sheldera.practicebot.x.g;

public class cB<T> {
    private static final long kK = Long.MAX_VALUE;
    private static final long kL = -1L;
    private boolean eL;
    private long eV;
    private cz<T> kH;
    private cz<T> kI;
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

    private void c(cz<T> cz2, long l2) {
        int n2;
        this.hn = l2;
        this.eV = -1L;
        this.kH = null;
        this.eX = 0;
        this.fx = 0;
        this.kI = cz2;
        this.eL = cz2.bE();
        this.fn = cz2.bG();
        this.eX = cz2.bJ();
        if (!this.eL) {
            this.fb = cz.bw(8) + 8 * cz2.bM();
        }
        this.fr = false;
        long l3 = 255L;
        int n3 = Long.bitCount(this.fp | (this.fq ^ 0xFFFFFFFFFFFFFFFFL) & l3);
        long l4 = 1L << 8 - n3;
        this.fr = this.eL ? l4 < l3 : (double)this.fn > (double)l4 * (double)(n2 = 64 - Long.numberOfLeadingZeros(this.fn) + 1);
    }

    boolean a(g<T> g2) {
        this.c(g2);
        return this.eV != Long.MAX_VALUE;
    }

    boolean cG() {
        return this.kH != null;
    }

    private boolean a(int n2, long l2, g<T> g2) {
        Object object = this.kI.bk(n2);
        if (object == null) {
            return false;
        }
        this.hn = this.kI.b(n2, l2, this.hn);
        if (object instanceof cz) {
            cz cz2 = (cz)object;
            long l3 = -1L << (cz2.bM() + 1) * 8;
            if (((this.hn | this.ho) & this.hp & l3) != (this.hn & l3)) {
                return false;
            }
            this.kH = cz2;
        } else {
            if (((this.hn | this.ho) & this.hp) != this.hn) {
                return false;
            }
            this.kH = null;
            this.kI.g(n2, g2.af());
            g2.c(object == cu.kl ? null : object);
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
            if ((l2 = cu.a(l2, this.fp, this.fq)) > this.fp) continue;
            return Long.MAX_VALUE;
        } while ((n2 = this.kI.d(l2, 8)) < 0 || !this.a(n2, l2, g2));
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
            long l2 = ct.g(this.kI.eK, this.eX, cz.bw(8));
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

    public cz<T> dB() {
        return this.kH;
    }

    public cz<T> dC() {
        return this.kI;
    }

    private void f(long l2, long l3) {
        int n2 = this.kI.bM();
        this.fp = cz.e(l2, n2);
        this.fq = cz.e(l3, n2);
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

    void a(long l2, long l3, long l4, cz<T> cz2) {
        this.kI = cz2;
        this.f(l2, l3);
        this.c(cz2, l4);
    }

    boolean h(long l2, long l3) {
        long l4 = -1L << this.kI.bM() + 1;
        return (this.hn | l4 ^ 0xFFFFFFFFFFFFFFFFL) >= l2 && (this.hn & l4) <= l3;
    }

    public long cJ() {
        return this.hn;
    }
}

