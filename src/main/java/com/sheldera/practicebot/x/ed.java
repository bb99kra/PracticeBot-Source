/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.eb;
import com.sheldera.practicebot.x.ec;
import com.sheldera.practicebot.x.et;
import com.sheldera.practicebot.x.wJ;
import com.sheldera.practicebot.x.wK;
import java.util.NoSuchElementException;

class ed<T> {
    private final int or;
    private final int os;
    private long eV = -1L;
    private long ot = -1L;
    private long ou = -1L;
    private long[] ov;
    private T ow;
    private ec<T> ox;
    private final ec<T> oy;
    private int oz;
    private int oA;
    private int oB;
    private wJ<et<T>> oC;
    private final int oD;
    private final int oE;
    private int oF = 0;
    private int oG = -1;
    private final int oH;
    private final long[] oI;
    private boolean oJ;
    private boolean oK;

    public ed(ec<T> ec2, int n2, long[] lArray) {
        this.or = n2;
        this.oy = ec2;
        this.oI = lArray;
        this.os = ec2.bM();
        this.oD = ec2.fc();
        this.oE = ec2.fe();
        this.oJ = this.oD <= 0;
        this.oK = this.oE <= 0;
        this.oB = ec2.v0(n2);
        this.oB -= ec2.eX() ? 0 : ec.s0(n2);
        if (ec2.fa()) {
            this.oC = ec2.fg().Sg();
            this.oH = -1;
        } else {
            this.oz = ec2.u1(n2);
            if (ec2.eW()) {
                this.oH = n2 * this.os;
                this.oA = this.oz + (1 << n2) * 1;
                --this.oz;
            } else {
                this.oH = ec.r1(n2) + n2 * this.os;
                this.oA = this.oz + ec.r1(n2);
                this.oz -= this.oH;
            }
        }
        if (lArray != null) {
            ec2.ae(lArray);
        }
        this.eV = this.fm();
    }

    boolean hasNext() {
        return this.eV != -1L;
    }

    void fk() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        this.eV = this.fm();
    }

    long cK() {
        return this.eV;
    }

    boolean cG() {
        return this.oy.fa() ? this.ox != null : this.eV == this.ou;
    }

    private void o(long l2, int n2) {
        if (this.oI != null) {
            long[] lArray = new long[this.or];
            System.arraycopy(this.oI, 0, lArray, 0, this.or);
            aq.a(l2, this.os, lArray);
            this.ow = this.oy.f(n2, l2, lArray);
            this.ov = lArray;
        }
    }

    private void a(long l2, et<T> et2) {
        if (this.oI != null) {
            long[] lArray = new long[this.or];
            System.arraycopy(this.oI, 0, lArray, 0, this.oI.length);
            aq.a(l2, this.os, lArray);
            long l3 = -1L << this.os;
            long[] lArray2 = et2.ae();
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                int n2 = i2;
                lArray[n2] = lArray[n2] & l3;
                int n3 = i2;
                lArray[n3] = lArray[n3] | lArray2[i2];
            }
            this.ov = et2.ae();
        }
        this.ow = et2.ag();
        this.ox = null;
    }

    private long fm() {
        long l2;
        if (this.oy.fa()) {
            this.fn();
            return this.eV;
        }
        if (!this.oJ && this.ot == this.eV) {
            if (this.oy.eW()) {
                l2 = this.eV;
                this.ot = -1L;
                while (!this.oJ) {
                    l2 = l2 >= 0L ? ++l2 : 0L;
                    if (l2 >= (long)(1 << this.or)) {
                        this.oJ = true;
                    } else {
                        ++this.oz;
                        if (!eb.d(this.oy.eK, this.oz)) continue;
                        int n2 = (int)((long)this.oA + l2 * (long)this.oH);
                        this.o(l2, n2);
                        this.ot = l2;
                    }
                    break;
                }
            } else {
                this.ot = -1L;
                if (this.oF >= this.oD) {
                    this.oJ = true;
                } else {
                    this.oz += this.oH;
                    l2 = eb.g(this.oy.eK, this.oz, ec.r1(this.or));
                    this.o(l2, this.oz + ec.r1(this.or));
                    this.ot = l2;
                    ++this.oF;
                }
            }
        }
        if (!this.oK && this.ou == this.eV) {
            if (this.oy.eX()) {
                int n3 = (int)this.eV;
                int n4 = 1 << this.or;
                this.ou = -1L;
                while (!this.oK) {
                    if (++n3 >= n4) {
                        this.oK = true;
                    } else {
                        if (this.oy.v1(n3) == null) continue;
                        this.ou = n3;
                        this.ox = this.oy.v1(n3);
                    }
                    break;
                }
            } else {
                this.ou = -1L;
                if (this.oG + 1 >= this.oE) {
                    this.oK = true;
                } else {
                    this.oB += ec.s0(this.or);
                    l2 = eb.g(this.oy.eK, this.oB, ec.s0(this.or));
                    ++this.oG;
                    this.ou = l2;
                    this.ox = this.oy.v1(this.oG);
                }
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

    private void fn() {
        if (this.oC.hasNext()) {
            long l2;
            wK<et<T>> wK2 = this.oC.Si();
            this.eV = l2 = wK2.ao();
            this.ox = wK2.value().oy;
            if (this.ox == null) {
                this.a(wK2.ao(), wK2.value());
            } else {
                this.ow = null;
                this.ov = null;
            }
        } else {
            this.eV = -1L;
        }
    }

    public int fo() {
        return this.oG;
    }

    public long[] fp() {
        return this.ov;
    }

    public T fq() {
        return this.ow;
    }

    public ec<T> fr() {
        return this.ox;
    }

    public ec<T> fs() {
        return this.oy;
    }
}

