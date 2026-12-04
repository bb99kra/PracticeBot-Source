/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.R;
import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.aR;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.g;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;

public class T<T> {
    private static final long eR = Long.MAX_VALUE;
    private final int eS;
    private boolean eL;
    private boolean eT;
    private int eU;
    private long eV = -1L;
    private S eW;
    private int eX;
    private aR<Object> eY;
    private int eZ;
    private int fa = 0;
    private int fb;
    private final long[] fc;
    private y fd;
    private final long fe;

    public T(int n2, long[] lArray) {
        this.eS = n2;
        this.fe = (1L << n2) - 1L;
        this.fc = lArray;
    }

    private void a(S s2, y y2) {
        this.eV = -1L;
        this.fa = 0;
        this.fd = y2;
        this.eW = s2;
        this.eL = s2.bE();
        this.eT = s2.bF();
        this.eU = s2.bM();
        this.eZ = s2.bG();
        if (this.eT) {
            if (this.eY == null) {
                this.eY = new aR(this.eS);
            }
            this.eY.b(s2.bN(), 0L, Long.MAX_VALUE);
        } else {
            this.eX = s2.bJ();
            this.fb = S.aw(this.eS) + this.eS * this.eU;
        }
    }

    boolean i(t<T> t2) {
        this.j(t2);
        return this.eV != Long.MAX_VALUE;
    }

    private boolean a(int n2, long l2, t<T> t2) {
        long[] lArray = t2.ae();
        Object object = this.eW.a(n2, l2, this.fc, lArray);
        if (object == null) {
            return false;
        }
        if (object instanceof S) {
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
        aq.a(l2, this.eU, this.fc);
        if (object instanceof S) {
            S s2 = (S)object;
            this.eW.p(lArray, this.fc);
            if (this.fd != null && !this.fd.a(s2.bM() + 1, this.fc)) {
                return false;
            }
            t2.i(s2);
        } else {
            long[] lArray2 = t2.ae();
            long l3 = -1L << this.eU;
            for (int i2 = 0; i2 < lArray2.length; ++i2) {
                lArray2[i2] = this.fc[i2] & l3 | lArray[i2];
            }
            if (this.fd != null && !this.fd.j(lArray2)) {
                return false;
            }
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
            if (++l2 <= this.fe) continue;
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
            l2 = R.g(this.eW.eK, this.eX, S.aw(this.eS));
            this.eX += this.fb;
        } while (!this.a(this.fa - 1, l2, t2));
    }

    private void m(t<T> t2) {
        while (this.eY.hasNext()) {
            g<Object> g2 = this.eY.ar();
            if (!this.a(g2.ao(), g2.af(), g2.value(), t2)) continue;
            this.eV = g2.ao();
            return;
        }
        this.eV = Long.MAX_VALUE;
    }

    void b(S s2, y y2) {
        this.a(s2, y2);
    }
}

