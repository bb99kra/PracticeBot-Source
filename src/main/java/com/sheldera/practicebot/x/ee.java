/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.eb;
import com.sheldera.practicebot.x.ec;
import com.sheldera.practicebot.x.et;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.wJ;
import com.sheldera.practicebot.x.wK;
import com.sheldera.practicebot.x.y;

public class ee<T> {
    private static final long oL = Long.MAX_VALUE;
    private final int oM;
    private boolean oN;
    private boolean oO;
    private boolean oP;
    private int eU;
    private long eV = -1L;
    private long ot = -1L;
    private long ou = -1L;
    private ec<T> ox;
    private ec<T> oy;
    private int oz;
    private int oA;
    private int oB;
    private wJ<et<T>> oC;
    private int oD;
    private int oE;
    private int oQ = 0;
    private int oG = -1;
    private int oH;
    private final long[] oR;
    private y fd;
    private final t<T> oS;
    private final t<T> oT;
    private boolean oU;
    private final long oV;

    public ee(int n2, long[] lArray) {
        this.oM = n2;
        this.oV = (1L << n2) - 1L;
        this.oR = lArray;
        this.oS = new t<Object>(new long[n2], null);
        this.oT = new t<Object>(new long[n2], null);
    }

    private void a(ec<T> ec2, y y2) {
        this.eV = -1L;
        this.ox = null;
        this.oz = 0;
        this.oA = 0;
        this.oB = 0;
        this.oQ = 0;
        this.oG = -1;
        this.fd = y2;
        this.oy = ec2;
        this.oN = ec2.eW();
        this.oO = ec2.fa();
        this.oP = ec2.eX();
        this.eU = ec2.bM();
        this.oD = ec2.fc();
        this.oE = ec2.fe();
        this.ot = this.oD > 0 ? -1L : Long.MAX_VALUE;
        this.ou = this.oE > 0 ? -1L : Long.MAX_VALUE;
        this.oB = ec2.v0(this.oM);
        if (this.oO) {
            this.oH = -1;
            if (this.oC == null) {
                this.oC = new wJ();
            }
            this.oC.a(ec2.fg());
        } else {
            this.oz = ec2.u1(this.oM);
            if (this.oN) {
                this.oH = this.oM * this.eU;
                this.oA = this.oz + (1 << this.oM) * 1;
            } else {
                this.oH = ec.r1(this.oM) + this.oM * this.eU;
                this.oA = this.oz + ec.r1(this.oM);
            }
        }
    }

    boolean ft() {
        this.eV = this.y(this.oU ? this.oS : this.oT);
        return this.eV != Long.MAX_VALUE;
    }

    long cK() {
        return this.oO ? this.eV : this.ou;
    }

    t<T> fu() {
        return this.oU ? this.oT : this.oS;
    }

    boolean cG() {
        return this.oO ? this.ox != null : this.eV == this.ou;
    }

    private boolean a(long l2, int n2, t<T> t2) {
        long[] lArray = t2.ae();
        System.arraycopy(this.oR, 0, lArray, 0, this.oM);
        aq.a(l2, this.eU, lArray);
        t2.c(this.oy.f(n2, l2, lArray));
        if (this.fd != null && !this.fd.j(lArray)) {
            return false;
        }
        this.oU = !this.oU;
        return true;
    }

    private boolean a(long l2, et<T> et2, t<T> t2) {
        long l3 = this.eU < 63 ? -1L << this.eU + 1 : 0L;
        long[] lArray = et2.ae();
        aq.a(l2, this.eU, lArray);
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            int n2 = i2;
            lArray[n2] = lArray[n2] | this.oR[i2] & l3;
        }
        if (this.fd != null && !this.fd.j(lArray)) {
            return false;
        }
        System.arraycopy(lArray, 0, t2.ae(), 0, this.oM);
        t2.c(et2.ag());
        this.ox = null;
        this.oU = !this.oU;
        return true;
    }

    private boolean b(long l2, ec<T> ec2) {
        aq.a(l2, this.eU, this.oR);
        ec2.ae(this.oR);
        return this.fd == null || this.fd.a(ec2.bM() + 1, this.oR);
    }

    private long y(t<T> t2) {
        if (this.oy.fa()) {
            this.m(t2);
            return this.eV;
        }
        if (this.ot != Long.MAX_VALUE && this.ot == this.eV) {
            if (this.oN) {
                this.z(t2);
            } else {
                this.aa(t2);
            }
        }
        if (this.ou != Long.MAX_VALUE && this.ou == this.eV) {
            if (this.oP) {
                this.fv();
            } else {
                this.fw();
            }
        }
        return this.ou < this.ot ? this.ou : this.ot;
    }

    private void z(t<T> t2) {
        block2: {
            int n2;
            boolean bl2;
            long l2 = this.ot;
            do {
                if (++l2 > this.oV) {
                    this.ot = Long.MAX_VALUE;
                    break block2;
                }
                bl2 = eb.d(this.oy.eK, this.oz);
                ++this.oz;
            } while (!bl2 || !this.a(l2, n2 = (int)((long)this.oA + l2 * (long)this.oH), t2));
            this.ot = l2;
        }
    }

    private void aa(t<T> t2) {
        block2: {
            int n2;
            long l2;
            do {
                if (++this.oQ > this.oD) {
                    this.ot = Long.MAX_VALUE;
                    break block2;
                }
                n2 = this.oz;
                l2 = eb.g(this.oy.eK, n2, ec.r1(this.oM));
                this.oz += this.oH;
            } while (!this.a(l2, n2 + ec.r1(this.oM), t2));
            this.ot = l2;
        }
    }

    private void fv() {
        block1: {
            ec<T> ec2;
            int n2 = (int)this.ou;
            do {
                if ((long)(++n2) <= this.oV) continue;
                this.ou = Long.MAX_VALUE;
                break block1;
            } while ((ec2 = this.oy.v1(n2)) == null || !this.b(n2, ec2));
            this.ou = n2;
            this.ox = ec2;
        }
    }

    private void fw() {
        block2: {
            ec<T> ec2;
            long l2;
            do {
                if (this.oG + 1 >= this.oE) {
                    this.ou = Long.MAX_VALUE;
                    break block2;
                }
                l2 = eb.g(this.oy.eK, this.oB, ec.s0(this.oM));
                this.oB += ec.s0(this.oM);
                ++this.oG;
            } while (!this.b(l2, ec2 = this.oy.v1(this.oG)));
            this.ou = l2;
            this.ox = ec2;
        }
    }

    private void m(t<T> t2) {
        while (this.oC.hasNext()) {
            wK<et<T>> wK2 = this.oC.Si();
            this.eV = wK2.ao();
            this.ox = wK2.value().oy;
            if (this.ox == null ? !this.a(wK2.ao(), wK2.value(), t2) : !this.b(wK2.ao(), this.ox)) continue;
            return;
        }
        this.eV = Long.MAX_VALUE;
    }

    public ec<T> fr() {
        return this.ox;
    }

    public ec<T> fs() {
        return this.oy;
    }

    void b(ec<T> ec2, y y2) {
        this.a(ec2, y2);
    }
}

