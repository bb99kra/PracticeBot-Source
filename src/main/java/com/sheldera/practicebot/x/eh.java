/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.eb;
import com.sheldera.practicebot.x.ec;
import com.sheldera.practicebot.x.ef;
import com.sheldera.practicebot.x.eg;
import com.sheldera.practicebot.x.es;
import com.sheldera.practicebot.x.et;
import com.sheldera.practicebot.x.wK;
import com.sheldera.practicebot.x.wN;

final class eh {
    private boolean oN;
    private boolean oO;
    private boolean oP;
    private int eU;
    private long eV = -1L;
    private long ot = -1L;
    private long ou = -1L;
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
    private long fp;
    private long fq;
    private boolean pc;
    private boolean pd;
    private boolean oJ;
    private boolean oK;
    final /* synthetic */ ef pe;

    private eh(ef ef2) {
        this.pe = ef2;
    }

    void a(ec<T> ec2, long l2, long l3) {
        this.oy = ec2;
        this.oN = ec2.eW();
        this.oO = ec2.fa();
        this.oP = ec2.eX();
        this.eU = ec2.bM();
        this.eV = -1L;
        this.ot = -1L;
        this.ou = -1L;
        this.oz = 0;
        this.oA = 0;
        this.oB = 0;
        this.pb = null;
        this.oD = ec2.fc();
        this.oE = ec2.fe();
        this.oQ = 0;
        this.oG = -1;
        this.oJ = this.oD <= 0;
        this.oK = this.oE <= 0;
        this.fp = l2;
        this.fq = l3;
        this.oB = ec2.v0(ef.d(this.pe));
        if (this.oO) {
            this.oH = -1;
        } else {
            this.oz = ec2.u1(ef.d(this.pe));
            if (this.oN) {
                this.oH = ef.d(this.pe) * this.eU;
                this.oA = this.oz + (1 << ef.d(this.pe)) * 1;
            } else {
                this.oH = ec.r1(ef.d(this.pe)) + ef.d(this.pe) * this.eU;
                this.oA = this.oz + ec.r1(ef.d(this.pe));
            }
        }
        this.pd = false;
        this.pc = false;
        if (ef.d(this.pe) > 3) {
            int n2;
            long l4 = -1L << ef.d(this.pe) ^ 0xFFFFFFFFFFFFFFFFL;
            int n3 = Long.bitCount(this.fp | (this.fq ^ 0xFFFFFFFFFFFFFFFFL) & l4);
            long l5 = 1L << ef.d(this.pe) - n3;
            if (this.oO) {
                int n4;
                boolean bl2;
                n2 = ec2.fg().size();
                boolean bl3 = bl2 = (double)n2 > (double)l5 * (double)(n4 = 64 - Long.numberOfLeadingZeros(n2)) * 2.0;
                this.pb = bl2 && ef.d(this.pe) < 50 ? null : ec2.fg().am(this.fp, this.fq);
            } else {
                if (this.oN) {
                    this.pc = l5 < l4;
                } else {
                    n2 = 64 - Long.numberOfLeadingZeros(this.oD) + 1;
                    boolean bl4 = this.pc = (double)this.oD > (double)l5 * (double)n2;
                }
                this.pd = this.oP ? l5 < l4 : (double)this.oE > (double)l5 * (double)(n2 = 64 - Long.numberOfLeadingZeros(this.oE) + 1);
            }
        }
        this.eV = this.fm();
        while (this.eV != -1L && ef.e(this.pe).size() < ef.f(this.pe)) {
            this.eV = this.fm();
        }
    }

    private boolean a(et<T> et2) {
        if (ef.g(this.pe) != null && !ef.g(this.pe).j(et2.ae())) {
            return false;
        }
        if (ef.h(this.pe) == null) {
            ef.e(this.pe).add(et2);
        } else {
            ef.e(this.pe).add(ef.h(this.pe).map(et2));
        }
        return true;
    }

    private boolean p(long l2, int n2) {
        long[] lArray = new long[ef.d(this.pe)];
        System.arraycopy(ef.a(this.pe), 0, lArray, 0, ef.d(this.pe));
        aq.a(l2, this.eU, lArray);
        et et2 = this.oy.a(n2, l2, lArray, ef.b(this.pe), ef.c(this.pe));
        if (et2 == null) {
            return false;
        }
        return this.a(et2);
    }

    private boolean b(long l2, et<T> et2) {
        long l3 = this.eU < 63 ? -1L << this.eU + 1 : 0L;
        long[] lArray = et2.ae();
        aq.a(l2, this.eU, lArray);
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            int n2 = i2;
            lArray[n2] = lArray[n2] | ef.a(this.pe)[i2] & l3;
            if (lArray[i2] >= ef.b(this.pe)[i2] && lArray[i2] <= ef.c(this.pe)[i2]) continue;
            return false;
        }
        return this.a(et2);
    }

    private long x(long l2) {
        int n2;
        do {
            if (l2 == -1L) {
                l2 = this.fp;
                continue;
            }
            if ((l2 = es.a(l2, this.fp, this.fq)) > this.fp) continue;
            this.oJ = true;
            return -1L;
        } while (this.oO || (n2 = this.oy.m(l2, ef.d(this.pe))) < 0 || !this.p(l2, n2));
        return l2;
    }

    private long y(long l2) {
        int n2;
        while (true) {
            if (l2 == -1L) {
                l2 = this.fp;
            } else if ((l2 = es.a(l2, this.fp, this.fq)) <= this.fp) {
                this.oK = true;
                return -1L;
            }
            if (this.oP) {
                if (this.oy.v1((int)l2) == null) continue;
                this.a(this.oy.v1((int)l2), l2);
                return l2;
            }
            int n3 = this.oB;
            n2 = eb.a(this.oy.eK, n3, this.oE, (int)l2, ec.s0(ef.d(this.pe)), 0);
            if (n2 >= 0) break;
        }
        this.a(this.oy.v1(n2), l2);
        return l2;
    }

    private long fm() {
        if (this.oy.fa()) {
            this.fn();
            return this.eV;
        }
        if (!this.oJ && this.ot == this.eV) {
            if (this.pc) {
                this.ot = this.x(this.ot);
            } else if (this.oN) {
                this.fx();
            } else {
                this.fy();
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
        if (this.oJ && this.oK) {
            return -1L;
        }
        if (!this.oJ && !this.oK) {
            if (this.ou < this.ot) {
                return this.ou;
            }
            return this.ot;
        }
        if (this.oJ) {
            return this.ou;
        }
        return this.ot;
    }

    private void fx() {
        long l2 = this.eV;
        this.ot = -1L;
        while (!this.oJ) {
            if (l2 >= 0L) {
                ++l2;
            } else {
                l2 = this.fp;
                this.oz += (int)(this.fp * 1L);
            }
            if (l2 >= (long)(1 << ef.d(this.pe))) {
                this.oJ = true;
                break;
            }
            boolean bl2 = eb.d(this.oy.eK, this.oz);
            ++this.oz;
            if (!bl2) continue;
            if (!this.k(l2)) {
                if (l2 <= this.fq) continue;
                this.oJ = true;
                break;
            }
            int n2 = (int)((long)this.oA + l2 * (long)this.oH);
            if (!this.p(l2, n2)) continue;
            this.ot = l2;
            break;
        }
    }

    private void fy() {
        this.ot = -1L;
        while (!this.oJ) {
            if (++this.oQ > this.oD) {
                this.oJ = true;
                break;
            }
            int n2 = this.oz;
            long l2 = eb.g(this.oy.eK, n2, ec.r1(ef.d(this.pe)));
            this.oz += this.oH;
            if (!this.k(l2)) {
                if (l2 <= this.fq) continue;
                this.oJ = true;
                break;
            }
            if (!this.p(l2, n2 + ec.r1(ef.d(this.pe)))) continue;
            this.ot = l2;
            break;
        }
    }

    private void fv() {
        int n2 = (int)this.eV;
        int n3 = 1 << ef.d(this.pe);
        this.ou = -1L;
        while (!this.oK) {
            n2 = n2 < 0 ? (int)this.fp : ++n2;
            if (n2 >= n3) {
                this.oK = true;
                break;
            }
            if (this.oy.v1(n2) == null) continue;
            if (!this.k(n2)) {
                if ((long)n2 <= this.fq) continue;
                this.oK = true;
                break;
            }
            this.ou = n2;
            this.a(this.oy.v1(n2), n2);
            break;
        }
    }

    private void fw() {
        this.ou = -1L;
        while (!this.oK) {
            if (this.oG + 1 >= this.oE) {
                this.oK = true;
                break;
            }
            long l2 = eb.g(this.oy.eK, this.oB, ec.s0(ef.d(this.pe)));
            this.oB += ec.s0(ef.d(this.pe));
            ++this.oG;
            if (!this.k(l2)) {
                if (l2 <= this.fq) continue;
                this.oK = true;
                break;
            }
            this.ou = l2;
            this.a(this.oy.v1(this.oG), l2);
            break;
        }
    }

    private void fn() {
        if (this.pb != null) {
            while (this.pb.hasNext()) {
                wK wK2 = this.pb.Si();
                this.eV = wK2.ao();
                ec ec2 = wK2.value().oy;
                if (ec2 == null) {
                    if (!this.b(wK2.ao(), wK2.value())) {
                        continue;
                    }
                } else {
                    this.a(ec2, wK2.ao());
                }
                return;
            }
            this.eV = -1L;
            return;
        }
        long l2 = this.eV;
        while (l2 == -1L || l2 < this.fq) {
            if (l2 == -1L) {
                l2 = this.fp;
            } else if ((l2 = es.a(l2, this.fp, this.fq)) <= this.fp) break;
            et et2 = this.oy.v(l2);
            if (et2 == null) continue;
            this.eV = l2;
            if (et2.oy != null) {
                this.a(et2.oy, l2);
                return;
            }
            if (!this.b(l2, et2)) continue;
            return;
        }
        this.eV = -1L;
    }

    private boolean k(long l2) {
        return ((l2 | this.fp) & this.fq) == l2;
    }

    private void a(ec<T> ec2, long l2) {
        aq.a(l2, this.oy.bM(), ef.a(this.pe));
        if (!es.a(ec2, ef.a(this.pe), ef.b(this.pe), ef.c(this.pe))) {
            return;
        }
        this.pe.b(ec2);
    }

    /* synthetic */ eh(ef ef2, eg eg2) {
        this(ef2);
    }
}

