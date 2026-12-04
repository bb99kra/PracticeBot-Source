/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.eb;
import com.sheldera.practicebot.x.ec;
import com.sheldera.practicebot.x.es;
import com.sheldera.practicebot.x.et;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.wK;
import com.sheldera.practicebot.x.wN;
import com.sheldera.practicebot.x.y;

public class ej<T> {
    private static final long ph = Long.MAX_VALUE;
    private final int pi;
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
    private wN<et<T>> pb;
    private int oD;
    private int oE;
    private int oQ = 0;
    private int oG = -1;
    private int oH;
    private final long[] pj;
    private long fp;
    private long fq;
    private long[] fj;
    private long[] fk;
    private boolean pc;
    private boolean pd;
    private boolean fz;
    private boolean oJ;
    private boolean oK;
    private y fd;
    private final t<T> pk;
    private final t<T> pl;
    private boolean oU;

    public ej(int n2, long[] lArray) {
        this.pi = n2;
        this.pj = lArray;
        this.pk = new t<Object>(new long[n2], null);
        this.pl = new t<Object>(new long[n2], null);
    }

    private void a(ec<T> ec2, long[] lArray, long[] lArray2, long l2, long l3, y y2) {
        this.fj = lArray;
        this.fk = lArray2;
        this.eV = -1L;
        this.ot = -1L;
        this.ou = -1L;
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
        this.oJ = this.oD <= 0;
        boolean bl2 = this.oK = this.oE <= 0;
        if (this.oJ) {
            this.ot = Long.MAX_VALUE;
        }
        if (this.oK) {
            this.ou = Long.MAX_VALUE;
        }
        this.fp = l2;
        this.fq = l3;
        this.oB = ec2.v0(this.pi);
        if (this.oO) {
            this.oH = -1;
        } else {
            this.oz = ec2.u1(this.pi);
            if (this.oN) {
                this.oH = this.pi * this.eU;
                this.oA = this.oz + (1 << this.pi) * 1;
            } else {
                this.oH = ec.r1(this.pi) + this.pi * this.eU;
                this.oA = this.oz + ec.r1(this.pi);
            }
        }
        this.pd = false;
        this.pc = false;
        this.fz = false;
        if (this.pi > 3) {
            long l4 = -1L << this.pi ^ 0xFFFFFFFFFFFFFFFFL;
            int n2 = Long.bitCount(this.fp | (this.fq ^ 0xFFFFFFFFFFFFFFFFL) & l4);
            long l5 = 1L << this.pi - n2;
            if (this.oO) {
                int n3;
                boolean bl3;
                int n4 = ec2.fg().size();
                boolean bl4 = bl3 = (double)n4 > (double)l5 * (double)(n3 = 64 - Long.numberOfLeadingZeros(n4)) * 2.0;
                this.fz = bl3 && this.pi < 50;
            } else {
                int n5;
                if (this.oN) {
                    this.pc = l5 < l4;
                } else {
                    n5 = 64 - Long.numberOfLeadingZeros(this.oD) + 1;
                    boolean bl5 = this.pc = (double)this.oD > (double)l5 * (double)n5;
                }
                if (this.oP) {
                    this.pd = l5 < l4;
                } else {
                    n5 = 64 - Long.numberOfLeadingZeros(this.oE) + 1;
                    boolean bl6 = this.pd = (double)this.oE > (double)l5 * (double)n5;
                }
            }
        }
        if (this.oO && !this.fz) {
            if (this.pb == null) {
                this.pb = new wN();
            }
            this.pb.b(ec2.fg(), this.fp, this.fq);
        }
    }

    boolean hasNext() {
        return !this.oJ || !this.oK;
    }

    boolean ft() {
        this.eV = this.y(this.oU ? this.pk : this.pl);
        return this.eV != Long.MAX_VALUE;
    }

    long cK() {
        return this.oO ? this.eV : this.ou;
    }

    t<T> fu() {
        return this.oU ? this.pl : this.pk;
    }

    boolean cG() {
        return this.oO ? this.ox != null : this.eV == this.ou;
    }

    private boolean a(long l2, int n2, t<T> t2) {
        long[] lArray = t2.ae();
        System.arraycopy(this.pj, 0, lArray, 0, this.pi);
        aq.a(l2, this.eU, lArray);
        if (!this.oy.a(n2, l2, t2, this.fj, this.fk)) {
            return false;
        }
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
            lArray[n2] = lArray[n2] | this.pj[i2] & l3;
            if (lArray[i2] >= this.fj[i2] && lArray[i2] <= this.fk[i2]) continue;
            return false;
        }
        if (this.fd != null && !this.fd.j(lArray)) {
            return false;
        }
        System.arraycopy(lArray, 0, t2.ae(), 0, this.pi);
        t2.c(et2.ag());
        this.ox = null;
        this.oU = !this.oU;
        return true;
    }

    private long a(long l2, t<T> t2) {
        int n2;
        do {
            if (l2 == -1L) {
                l2 = this.fp;
                continue;
            }
            if ((l2 = es.a(l2, this.fp, this.fq)) > this.fp) continue;
            this.oJ = true;
            return Long.MAX_VALUE;
        } while (this.oO || (n2 = this.oy.m(l2, this.pi)) < 0 || !this.a(l2, n2, t2));
        return l2;
    }

    private long y(long l2) {
        int n2;
        while (true) {
            if (l2 == -1L) {
                l2 = this.fp;
            } else if ((l2 = es.a(l2, this.fp, this.fq)) <= this.fp) {
                this.oK = true;
                return Long.MAX_VALUE;
            }
            if (this.oP) {
                if (this.oy.v1((int)l2) == null) continue;
                this.oG = (int)l2;
                this.ox = this.oy.v1((int)l2);
                return l2;
            }
            int n3 = this.oB;
            n2 = eb.a(this.oy.eK, n3, this.oE, (int)l2, ec.s0(this.pi), 0);
            if (n2 >= 0) break;
        }
        this.oG = n2;
        this.ox = this.oy.v1(n2);
        return l2;
    }

    private long y(t<T> t2) {
        if (this.oy.fa()) {
            this.m(t2);
            return this.eV;
        }
        if (!this.oJ && this.ot == this.eV) {
            if (this.pc) {
                this.ot = this.a(this.ot, t2);
            } else if (this.oN) {
                this.z(t2);
            } else {
                this.aa(t2);
            }
        }
        if (!this.oK && this.ou == this.eV) {
            if (this.pd) {
                this.ou = this.y(this.ou);
            } else if (this.oP) {
                this.fv();
            } else {
                this.fw();
            }
        }
        return this.ou < this.ot ? this.ou : this.ot;
    }

    private void z(t<T> t2) {
        long l2 = this.ot;
        while (!this.oJ) {
            if (l2 >= 0L) {
                ++l2;
            } else {
                l2 = this.fp;
                this.oz += (int)(this.fp * 1L);
            }
            if (l2 >= (long)(1 << this.pi)) {
                this.oJ = true;
                this.ot = Long.MAX_VALUE;
                break;
            }
            boolean bl2 = eb.d(this.oy.eK, this.oz);
            ++this.oz;
            if (!bl2) continue;
            if (!this.k(l2)) {
                if (l2 <= this.fq) continue;
                this.oJ = true;
                this.ot = Long.MAX_VALUE;
                break;
            }
            int n2 = (int)((long)this.oA + l2 * (long)this.oH);
            if (!this.a(l2, n2, t2)) continue;
            this.ot = l2;
            break;
        }
    }

    private void aa(t<T> t2) {
        while (!this.oJ) {
            if (++this.oQ > this.oD) {
                this.oJ = true;
                this.ot = Long.MAX_VALUE;
                break;
            }
            int n2 = this.oz;
            long l2 = eb.g(this.oy.eK, n2, ec.r1(this.pi));
            this.oz += this.oH;
            if (!this.k(l2)) {
                if (l2 <= this.fq) continue;
                this.oJ = true;
                this.ot = Long.MAX_VALUE;
                break;
            }
            if (!this.a(l2, n2 + ec.r1(this.pi), t2)) continue;
            this.ot = l2;
            break;
        }
    }

    private void fv() {
        int n2 = (int)this.ou;
        int n3 = 1 << this.pi;
        while (!this.oK) {
            n2 = n2 < 0 ? (int)this.fp : ++n2;
            if (n2 >= n3) {
                this.oK = true;
                this.ou = Long.MAX_VALUE;
                break;
            }
            if (this.oy.v1(n2) == null) continue;
            if (!this.k(n2)) {
                if ((long)n2 <= this.fq) continue;
                this.oK = true;
                this.ou = Long.MAX_VALUE;
                break;
            }
            this.ou = n2;
            this.ox = this.oy.v1(n2);
            break;
        }
    }

    private void fw() {
        while (!this.oK) {
            if (this.oG + 1 >= this.oE) {
                this.oK = true;
                this.ou = Long.MAX_VALUE;
                break;
            }
            long l2 = eb.g(this.oy.eK, this.oB, ec.s0(this.pi));
            this.oB += ec.s0(this.pi);
            ++this.oG;
            if (!this.k(l2)) {
                if (l2 <= this.fq) continue;
                this.oK = true;
                this.ou = Long.MAX_VALUE;
                break;
            }
            this.ou = l2;
            this.ox = this.oy.v1(this.oG);
            break;
        }
    }

    private void m(t<T> t2) {
        if (!this.fz) {
            while (this.pb.hasNext()) {
                wK<et<T>> wK2 = this.pb.Si();
                this.eV = wK2.ao();
                this.ox = wK2.value().oy;
                if (this.ox == null && !this.a(wK2.ao(), wK2.value(), t2)) continue;
                return;
            }
            this.eV = Long.MAX_VALUE;
            return;
        }
        long l2 = this.eV;
        while (l2 == -1L || l2 < this.fq) {
            if (l2 == -1L) {
                l2 = this.fp;
            } else if ((l2 = es.a(l2, this.fp, this.fq)) <= this.fp) break;
            et<T> et2 = this.oy.v(l2);
            if (et2 == null) continue;
            this.eV = l2;
            this.ox = et2.oy;
            if (et2.oy != null) {
                return;
            }
            if (!this.a(l2, et2, t2)) continue;
            return;
        }
        this.eV = Long.MAX_VALUE;
    }

    private boolean k(long l2) {
        return ((l2 | this.fp) & this.fq) == l2;
    }

    public ec<T> fr() {
        return this.ox;
    }

    public ec<T> fs() {
        return this.oy;
    }

    void a(long[] lArray, long[] lArray2, long[] lArray3, ec<T> ec2, y y2) {
        long l2 = 1L << ec2.bM();
        long l3 = -1L << ec2.bM();
        long l4 = 0L;
        long l5 = 0L;
        if (l2 >= 0L) {
            for (int i2 = 0; i2 < lArray3.length; ++i2) {
                l4 <<= 1;
                l5 <<= 1;
                long l6 = (lArray3[i2] | l2) & l3;
                if (lArray[i2] >= l6) {
                    l4 |= 1L;
                }
                if (lArray2[i2] < l6) continue;
                l5 |= 1L;
            }
        } else {
            for (int i3 = 0; i3 < lArray3.length; ++i3) {
                l4 <<= 1;
                l5 <<= 1;
                if (lArray[i3] < 0L) {
                    l5 |= 1L;
                }
                if (lArray2[i3] >= 0L) continue;
                l4 |= 1L;
            }
        }
        this.a(ec2, lArray, lArray2, l4, l5, y2);
    }
}

