/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.R;
import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.aM;
import com.sheldera.practicebot.x.aP;
import com.sheldera.practicebot.x.g;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;

public class Y<T> {
    private static final long fv = -1L;
    private final int fw;
    private boolean eL;
    private boolean eT;
    private long eV;
    private S eW;
    private int eX;
    private aP<Object> fm;
    private int fn;
    private int fx = 0;
    private int fb;
    private final long[] fy;
    private long fp;
    private long fq;
    private long[] fj;
    private long[] fk;
    private boolean fr;
    private boolean fz;
    private y fd;

    public Y(int n2, long[] lArray) {
        this.fw = n2;
        this.fy = lArray;
    }

    private void a(S s2, long[] lArray, long[] lArray2, y y2) {
        this.fj = lArray;
        this.fk = lArray2;
        this.eV = -1L;
        this.eX = 0;
        this.fx = 0;
        this.fd = y2;
        this.eW = s2;
        this.eL = s2.bE();
        this.eT = s2.bF();
        this.fn = s2.bG();
        if (!this.eL) {
            this.eX = s2.bJ();
            this.fb = S.aw(this.fw) + this.fw * s2.bM();
        }
        this.fr = false;
        this.fz = false;
        if (this.fw > 6) {
            this.bZ();
        }
        if (this.eT && !this.fz) {
            if (this.fm == null) {
                this.fm = new aP(this.fw);
            }
            this.fm.a(s2.bN(), this.fp, this.fq);
        }
    }

    private void bZ() {
        long l2 = -1L << this.fw ^ 0xFFFFFFFFFFFFFFFFL;
        int n2 = Long.bitCount(this.fp | (this.fq ^ 0xFFFFFFFFFFFFFFFFL) & l2);
        long l3 = 1L << this.fw - n2;
        if (this.eT) {
            int n3;
            boolean bl2;
            int n4 = this.eW.bD();
            boolean bl3 = bl2 = (double)n4 > (double)l3 * (double)(n3 = 64 - Long.numberOfLeadingZeros(n4)) * 2.0;
            this.fz = bl2 && this.fw < 50;
        } else {
            int n5;
            this.fr = this.eL ? l3 * 2L <= l2 : (double)this.fn >= (double)(2L * l3) * (double)(n5 = 64 - Long.numberOfLeadingZeros(this.fn) + 1 + 1);
        }
    }

    boolean i(t<T> t2) {
        return this.p(t2);
    }

    private boolean a(int n2, long l2, t<T> t2) {
        Object object = this.eW.a(n2, l2, this.fy, t2.ae(), this.fj, this.fk);
        if (object == null) {
            return false;
        }
        if (object instanceof S) {
            S s2 = (S)object;
            if (this.fd != null && s2.bM() < 63 && !this.fd.a(s2.bM() + 1, this.fy)) {
                return false;
            }
            t2.i(s2);
            return true;
        }
        if (this.fd != null && !this.fd.j(t2.ae())) {
            return false;
        }
        t2.h(object);
        return true;
    }

    private boolean b(long l2, Object object, t<T> t2) {
        if (!this.eW.a(l2, object, t2, this.fy, this.fj, this.fk)) {
            return false;
        }
        if (object instanceof S) {
            S s2 = (S)object;
            return this.fd == null || s2.bM() >= 63 || this.fd.a(s2.bM() + 1, this.fy);
        }
        return this.fd == null || this.fd.j(t2.ae());
    }

    private boolean o(t<T> t2) {
        int n2;
        long l2 = this.eV;
        do {
            if (l2 == -1L) {
                l2 = this.fp;
                continue;
            }
            if ((l2 = aM.a(l2, this.fp, this.fq)) > this.fp) continue;
            return false;
        } while ((n2 = this.eW.d(l2, this.fw)) < 0 || !this.a(n2, l2, t2));
        this.eV = l2;
        return true;
    }

    private boolean p(t<T> t2) {
        if (this.eT) {
            return this.s(t2);
        }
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
            long l2 = R.g(this.eW.eK, this.eX, S.aw(this.fw));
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

    private boolean s(t<T> t2) {
        return this.fz ? this.u(t2) : this.t(t2);
    }

    private boolean t(t<T> t2) {
        while (this.fm.hasNext()) {
            g<Object> g2 = this.fm.ar();
            System.arraycopy(g2.af(), 0, t2.ae(), 0, this.fw);
            if (!this.b(g2.ao(), g2.value(), t2)) continue;
            this.eV = g2.an();
            return true;
        }
        return false;
    }

    private boolean u(t<T> t2) {
        long l2 = this.eV;
        while (l2 == -1L || l2 < this.fq) {
            if (l2 == -1L) {
                l2 = this.fp;
            } else if ((l2 = aM.a(l2, this.fp, this.fq)) <= this.fp) break;
            Object object = this.eW.a(l2, t2.ae(), this.fy);
            if (object == null) continue;
            this.eV = l2;
            if (!this.b(l2, object, t2)) continue;
            return true;
        }
        return false;
    }

    private boolean k(long l2) {
        return ((l2 | this.fp) & this.fq) == l2;
    }

    public S ca() {
        return this.eW;
    }

    private void q(long[] lArray, long[] lArray2) {
        int n2 = this.eW.bM();
        long l2 = 1L << n2;
        long l3 = -1L << n2;
        long l4 = 0L;
        long l5 = 0L;
        if (l2 >= 0L) {
            for (int i2 = 0; i2 < this.fy.length; ++i2) {
                l4 <<= 1;
                l5 <<= 1;
                long l6 = (this.fy[i2] | l2) & l3;
                if (lArray[i2] >= l6) {
                    l4 |= 1L;
                }
                if (lArray2[i2] < l6) continue;
                l5 |= 1L;
            }
        } else {
            for (int i3 = 0; i3 < this.fy.length; ++i3) {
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
                this.eX = this.eW.bJ();
                this.eV = -1L;
            } else if (this.eT) {
                if (!this.fz) {
                    this.fm.d(this.fp, this.fq);
                } else {
                    this.eV = -1L;
                }
            } else {
                if (this.eV + 50L < this.fp) {
                    int n2 = this.eW.d(this.fp, this.fw);
                    n2 = n2 >= 0 ? n2 : -(n2 + 1);
                    this.eX = this.eW.f(n2, this.eW.bJ(), this.fw);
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

    void a(long[] lArray, long[] lArray2, S s2, y y2) {
        this.eW = s2;
        this.q(lArray, lArray2);
        this.a(s2, lArray, lArray2, y2);
    }

    boolean cb() {
        long l2 = -1L << this.eW.bM() + 1;
        for (int i2 = 0; i2 < this.fy.length; ++i2) {
            if ((this.fy[i2] | l2 ^ 0xFFFFFFFFFFFFFFFFL) >= this.fj[i2] && (this.fy[i2] & l2) <= this.fk[i2]) continue;
            return false;
        }
        return true;
    }
}

