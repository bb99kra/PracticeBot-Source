/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.bS;
import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.cx;
import com.sheldera.practicebot.x.g;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;

public class bU<T> {
    private static final long iQ = Long.MAX_VALUE;
    private final int iR;
    private boolean eL;
    private boolean eT;
    private long eV = -1L;
    private bT iS;
    private int eX;
    private cx<Object> iT;
    private int eZ;
    private int fa = 0;
    private int fb;
    private final long[] iU;
    private y fd;
    private final long iV;

    public bU(int n2, long[] lArray) {
        this.iR = n2;
        this.iV = (1L << n2) - 1L;
        this.iU = lArray;
    }

    private void a(bT bT2, y y2) {
        this.eV = -1L;
        this.fa = 0;
        this.fd = y2;
        this.iS = bT2;
        this.eL = bT2.bE();
        this.eT = bT2.bF();
        this.eZ = bT2.bG();
        if (this.eT) {
            if (this.iT == null) {
                this.iT = new cx(this.iR);
            }
            this.iT.b(bT2.dj(), 0L, Long.MAX_VALUE);
        } else {
            this.eX = bT2.bJ();
            this.fb = bT.bs(this.iR) + this.iR * bT2.cP();
        }
    }

    boolean i(t<T> t2) {
        this.j(t2);
        return this.eV != Long.MAX_VALUE;
    }

    private boolean a(int n2, long l2, t<T> t2) {
        long[] lArray = t2.ae();
        Object object = this.iS.a(n2, l2, this.iU, lArray);
        if (object == null) {
            return false;
        }
        if (object instanceof bT) {
            t2.i(object);
        } else {
            if (this.fd != null && !this.fd.j(lArray)) {
                return false;
            }
            t2.h(object);
        }
        this.eV = l2;
        return true;
    }

    private boolean a(long l2, long[] lArray, Object object, t<T> t2) {
        if (object instanceof bT) {
            bT bT2 = (bT)object;
            if (this.fd != null && !this.fd.a(bT2.cP() + 1, lArray)) {
                return false;
            }
            System.arraycopy(lArray, 0, this.iU, 0, lArray.length);
            t2.i(bT2);
        } else {
            if (this.fd != null && !this.fd.j(lArray)) {
                return false;
            }
            System.arraycopy(lArray, 0, t2.ae(), 0, lArray.length);
            t2.h(object);
        }
        return true;
    }

    private void j(t<T> t2) {
        if (this.eT) {
            this.m(t2);
            return;
        }
        if (this.eL) {
            this.k(t2);
        } else {
            this.l(t2);
        }
    }

    private void k(t<T> t2) {
        long l2 = this.eV;
        do {
            if (++l2 <= this.iV) continue;
            this.eV = Long.MAX_VALUE;
            break;
        } while (!this.a((int)l2, l2, t2));
    }

    private void l(t<T> t2) {
        long l2;
        do {
            if (++this.fa > this.eZ) {
                this.eV = Long.MAX_VALUE;
                break;
            }
            l2 = bS.g(this.iS.cQ(), this.eX, bT.bs(this.iR));
            this.eX += this.fb;
        } while (!this.a(this.fa - 1, l2, t2));
    }

    private void m(t<T> t2) {
        while (this.iT.hasNext()) {
            g<Object> g2 = this.iT.ar();
            if (!this.a(g2.ao(), g2.af(), g2.value(), t2)) continue;
            this.eV = g2.ao();
            return;
        }
        this.eV = Long.MAX_VALUE;
    }

    void b(bT bT2, y y2) {
        this.a(bT2, y2);
    }
}

