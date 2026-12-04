/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ct;
import com.sheldera.practicebot.x.cu;
import com.sheldera.practicebot.x.cz;
import com.sheldera.practicebot.x.g;

public class cC<T> {
    private static final long kM = Long.MAX_VALUE;
    private static final long kN = -1L;
    private boolean eL;
    private long eV;
    private cz<T> kH;
    private cz<T> kI;
    private int eX;
    private int fn;
    private int fx = 0;
    private int fb;
    private long hn;
    private long hs;
    private long ht;
    private long hu;
    private long hv;

    private void a(cz<T> cz2, long l2, long l3, long l4) {
        this.hn = l2;
        this.hu = l3;
        this.hv = l4;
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
    }

    boolean a(g<T> g2) {
        this.c(g2);
        return this.eV != Long.MAX_VALUE;
    }

    long cK() {
        return this.eV;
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
            if (this.hn < (this.hu & l3) || (this.hn & l3) > this.hv) {
                return false;
            }
            this.kH = cz2;
        } else {
            if (this.hn < this.hu || this.hn > this.hv) {
                return false;
            }
            this.kH = null;
            this.kI.g(n2, g2.af());
            g2.c(object == cu.kl ? null : object);
        }
        g2.e(this.hn);
        return true;
    }

    private void c(g<T> g2) {
        if (this.eL) {
            this.d(g2);
        } else {
            this.e(g2);
        }
    }

    private void d(g<T> g2) {
        long l2;
        long l3 = l2 = this.eV == -1L ? this.hs : this.eV + 1L;
        while (l2 <= this.ht) {
            if (this.a((int)l2, l2, g2)) {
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
            if (l2 > this.ht) break;
            if (!this.a(this.fx - 1, l2, g2)) continue;
            this.eV = l2;
            return;
        }
        this.eV = Long.MAX_VALUE;
    }

    public cz<T> dB() {
        return this.kH;
    }

    public cz<T> dC() {
        return this.kI;
    }

    boolean a(long l2, long l3, long l4, boolean bl2) {
        int n2 = this.kI.bM();
        if (bl2) {
            this.hs = 0L;
            this.ht = 255L;
        } else {
            this.hs = (l2 ^ l4) >> n2 == 0L ? cz.e(l2, n2) : 0L;
            this.ht = (l3 ^ l4) >> n2 == 0L ? cz.e(l3, n2) : 255L;
        }
        if (this.hs > this.ht) {
            throw new IllegalStateException("localMin=" + this.hs + " / " + this.ht);
        }
        return true;
    }

    void a(long l2, long l3, long l4, cz<T> cz2, boolean bl2) {
        this.kI = cz2;
        this.a(l2, l3, l4, bl2);
        this.a(cz2, l4, l2, l3);
    }

    public long cJ() {
        return this.hn;
    }
}

