/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ct;
import com.sheldera.practicebot.x.cu;
import com.sheldera.practicebot.x.cz;
import com.sheldera.practicebot.x.g;

public class cA<T> {
    private static final long kF = Long.MAX_VALUE;
    private static final long kG = -1L;
    private boolean eL;
    private long eV;
    private cz<T> kH;
    private cz<T> kI;
    private int eX;
    private int fn;
    private int fx = 0;
    private int fb;
    private long hn;
    private final long kJ;

    public cA() {
        this.kJ = 255L;
    }

    private void c(cz<T> cz2, long l2) {
        this.kI = cz2;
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
            cz cz2;
            this.kH = cz2 = (cz)object;
        } else {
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
        long l3 = l2 = this.eV == -1L ? 0L : this.eV + 1L;
        while (l2 <= this.kJ) {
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
            if (l2 > this.kJ) break;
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

    void a(long l2, cz<T> cz2) {
        this.c(cz2, l2);
    }

    public long cJ() {
        return this.hn;
    }
}

