/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aX;
import com.sheldera.practicebot.x.aY;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;

public class aZ<T> {
    private static final long hD = Long.MAX_VALUE;
    private final int hE;
    private boolean eL;
    private long eV = -1L;
    private aY hF;
    private int eX;
    private int eZ;
    private int fa = 0;
    private int fb;
    private final long[] hG;
    private y fd;
    private final long hH;

    public aZ(int n2, long[] lArray) {
        this.hE = n2;
        this.hH = (1L << n2) - 1L;
        this.hG = lArray;
    }

    private void a(aY aY2, y y2) {
        this.eV = -1L;
        this.fa = 0;
        this.fd = y2;
        this.hF = aY2;
        this.eL = aY2.bE();
        this.eZ = aY2.bG();
        this.eX = aY2.bJ();
        this.fb = aY.bm(this.hE) + this.hE * aY2.cP();
    }

    boolean i(t<T> t2) {
        this.j(t2);
        return this.eV != Long.MAX_VALUE;
    }

    private boolean a(int n2, long l2, t<T> t2) {
        long[] lArray = t2.ae();
        Object object = this.hF.a(n2, l2, this.hG, lArray);
        if (object == null) {
            return false;
        }
        if (object instanceof aY) {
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
        if (object instanceof aY) {
            aY aY2 = (aY)object;
            if (this.fd != null && !this.fd.a(aY2.cP() + 1, lArray)) {
                return false;
            }
            System.arraycopy(lArray, 0, this.hG, 0, lArray.length);
            t2.i(aY2);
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
        if (this.eL) {
            this.k(t2);
        } else {
            this.l(t2);
        }
    }

    private void k(t<T> t2) {
        long l2 = this.eV;
        do {
            if (++l2 <= this.hH) continue;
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
            l2 = aX.g(this.hF.cQ(), this.eX, aY.bm(this.hE));
            this.eX += this.fb;
        } while (!this.a(this.fa - 1, l2, t2));
    }

    void b(aY aY2, y y2) {
        this.a(aY2, y2);
    }

    long[] cR() {
        return this.hG;
    }

    void t(long[] lArray) {
        System.arraycopy(lArray, 0, this.hG, 0, this.hG.length);
    }
}

