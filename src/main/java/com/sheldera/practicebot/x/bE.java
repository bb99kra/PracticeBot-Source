/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aX;
import com.sheldera.practicebot.x.aY;
import com.sheldera.practicebot.x.bR;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;

public class bE<T> {
    private static final long hP = -1L;
    private final int hQ;
    private boolean eL;
    private long eV;
    private aY hF;
    private int eX;
    private int fn;
    private int fx = 0;
    private int fb;
    private final long[] hR;
    private long fp;
    private long fq;
    private long[] fj;
    private long[] fk;
    private boolean fr;
    private boolean fz;
    private y fd;

    public bE(int n2, long[] lArray) {
        this.hQ = n2;
        this.hR = lArray;
    }

    private void a(aY aY2, long[] lArray, long[] lArray2, y y2) {
        this.fj = lArray;
        this.fk = lArray2;
        this.eV = -1L;
        this.eX = 0;
        this.fx = 0;
        this.fd = y2;
        this.hF = aY2;
        this.eL = aY2.bE();
        this.fn = aY2.bG();
        if (!this.eL) {
            this.eX = aY2.bJ();
            this.fb = aY.bm(this.hQ) + this.hQ * aY2.cP();
        }
        this.fr = false;
        this.fz = false;
        if (this.hQ > 6) {
            this.bZ();
        }
    }

    private void bZ() {
        int n2;
        long l2 = -1L << this.hQ ^ 0xFFFFFFFFFFFFFFFFL;
        int n3 = Long.bitCount(this.fp | (this.fq ^ 0xFFFFFFFFFFFFFFFFL) & l2);
        long l3 = 1L << this.hQ - n3;
        this.fr = this.eL ? l3 * 2L <= l2 : (double)this.fn >= (double)(2L * l3) * (double)(n2 = 64 - Long.numberOfLeadingZeros(this.fn) + 1 + 1);
    }

    boolean i(t<T> t2) {
        return this.p(t2);
    }

    private boolean a(int n2, long l2, t<T> t2) {
        Object object = this.hF.a(n2, l2, this.hR, t2.ae(), this.fj, this.fk);
        if (object == null) {
            return false;
        }
        if (object instanceof aY) {
            aY aY2 = (aY)object;
            if (this.fd != null && aY2.bM() < 63 && !this.fd.a(aY2.bM() + 1, this.hR)) {
                return false;
            }
            t2.i(aY2);
            return true;
        }
        if (this.fd != null && !this.fd.j(t2.ae())) {
            return false;
        }
        t2.h(object);
        return true;
    }

    private boolean o(t<T> t2) {
        int n2;
        long l2 = this.eV;
        do {
            if (l2 == -1L) {
                l2 = this.fp;
                continue;
            }
            if ((l2 = bR.a(l2, this.fp, this.fq)) > this.fp) continue;
            return false;
        } while ((n2 = this.hF.d(l2, this.hQ)) < 0 || !this.a(n2, l2, t2));
        this.eV = l2;
        return true;
    }

    private boolean p(t<T> t2) {
        if (this.fr) {
            return this.o(t2);
        }
        if (this.eL) {
            return this.q(t2);
        }
        return this.r(t2);
    }

    private boolean q(t<T> t2) {
        long l2;
        long l3 = l2 = this.eV == -1L ? this.fp - 1L : this.eV;
        do {
            if (++l2 <= this.fq) continue;
            return false;
        } while (!this.k(l2) || !this.a((int)l2, l2, t2));
        this.eV = l2;
        return true;
    }

    private boolean r(t<T> t2) {
        while (true) {
            if (++this.fx > this.fn) {
                return false;
            }
            long l2 = aX.g(this.hF.cQ(), this.eX, aY.bm(this.hQ));
            this.eX += this.fb;
            if (this.k(l2)) {
                if (!this.a(this.fx - 1, l2, t2)) continue;
                this.eV = l2;
                return true;
            }
            if (l2 > this.fq) break;
        }
        return false;
    }

    private boolean k(long l2) {
        return ((l2 | this.fp) & this.fq) == l2;
    }

    public aY cU() {
        return this.hF;
    }

    private void q(long[] lArray, long[] lArray2) {
        int n2 = this.hF.bM();
        long l2 = 1L << n2;
        long l3 = -1L << n2;
        long l4 = 0L;
        long l5 = 0L;
        if (l2 >= 0L) {
            for (int i2 = 0; i2 < this.hR.length; ++i2) {
                l4 <<= 1;
                l5 <<= 1;
                long l6 = (this.hR[i2] | l2) & l3;
                if (lArray[i2] >= l6) {
                    l4 |= 1L;
                }
                if (lArray2[i2] < l6) continue;
                l5 |= 1L;
            }
        } else {
            for (int i3 = 0; i3 < this.hR.length; ++i3) {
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

    boolean r(long[] lArray, long[] lArray2) {
        this.q(lArray, lArray2);
        if (this.eV >= this.fq) {
            return false;
        }
        if (this.eV < this.fp) {
            if (this.eL) {
                this.eX = this.hF.bJ();
                this.eV = -1L;
            } else {
                if (this.eV + 50L < this.fp) {
                    int n2 = this.hF.d(this.fp, this.hQ);
                    n2 = n2 >= 0 ? n2 : -(n2 + 1);
                    this.eX = this.hF.f(n2, this.hF.bJ(), this.hQ);
                    this.fx = n2;
                }
                this.eV = -1L;
            }
            return true;
        }
        if ((this.fr || this.fz) && !this.k(this.eV)) {
            long l2;
            for (l2 = this.eV - 1L; !this.k(l2) && l2 > -1L; --l2) {
            }
            this.eV = l2;
        }
        return true;
    }

    void a(long[] lArray, long[] lArray2, aY aY2, y y2) {
        this.hF = aY2;
        this.q(lArray, lArray2);
        this.a(aY2, lArray, lArray2, y2);
    }

    boolean cb() {
        long l2 = -1L << this.hF.bM() + 1;
        for (int i2 = 0; i2 < this.hR.length; ++i2) {
            if ((this.hR[i2] | l2 ^ 0xFFFFFFFFFFFFFFFFL) >= this.fj[i2] && (this.hR[i2] & l2) <= this.fk[i2]) continue;
            return false;
        }
        return true;
    }
}

