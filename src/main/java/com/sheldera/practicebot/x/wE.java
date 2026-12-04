/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wA;
import com.sheldera.practicebot.x.wC;
import com.sheldera.practicebot.x.wy;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class wE<V>
implements Iterator<V> {
    private final long[] dLJ;
    private final long[] dLK;
    private final long[] dLL;
    private final int dLM;
    private final int dLN;
    private final int dLO;
    private final int dLP;
    private V dLl = null;
    private long[] dLk = null;
    private final wC<V>[] dLQ;
    private static final byte dLR = 0;
    private static final byte dLS = 1;
    private static final byte dLT = 2;
    private final byte[] dLU;
    private int dLb = -1;

    public wE(wy<V> wy2, long[] lArray, long[] lArray2, int n2, int n3) {
        this.dLQ = (wC[])new Object[n2 * n3];
        this.dLU = new byte[n2 * n3];
        this.dLJ = new long[n2];
        this.dLK = lArray;
        this.dLL = lArray2;
        this.dLM = n2;
        this.dLN = 1 + 65537 / n2;
        this.dLO = n3;
        this.dLP = 64 - n3;
        if (wy.a(wy2) != null) {
            this.h(wy.a(wy2), 0, this.dLJ);
            this.n(this.dLJ, wy.b(wy2));
            return;
        }
        if (wy.c(wy2) == null) {
            return;
        }
        wC wC2 = wy.c(wy2);
        this.b(wC2, this.dLJ);
        if (wC2.dLz > 0 && !this.v(this.dLJ, wC2.dLz - 1)) {
            return;
        }
        this.dLQ[++this.dLb] = wy.c(wy2);
        this.l1();
    }

    private void l1() {
        while (this.dLb >= 0) {
            wC<V> wC2 = this.dLQ[this.dLb];
            if (this.dLU[this.dLb] == 0) {
                this.dLU[this.dLb] = 1;
                this.u(this.dLJ, wC2.dLz);
                if (this.v(this.dLJ, wC2.dLz)) {
                    if (wC2.dLv != null) {
                        this.h(wC2.dLv, wC2.dLz + 1, this.dLJ);
                        if (this.n(this.dLJ, wC2.dLr)) {
                            return;
                        }
                    } else {
                        this.b(wC2.dLt, this.dLJ);
                        this.dLQ[++this.dLb] = wC2.dLt;
                        this.dLU[this.dLb] = 0;
                        continue;
                    }
                }
            }
            if (this.dLU[this.dLb] == 1) {
                this.dLU[this.dLb] = 2;
                this.t(this.dLJ, wC2.dLz);
                if (this.v(this.dLJ, wC2.dLz)) {
                    if (wC2.dLw != null) {
                        this.h(wC2.dLw, wC2.dLz + 1, this.dLJ);
                        if (this.n(this.dLJ, wC2.dLs)) {
                            --this.dLb;
                            return;
                        }
                    } else {
                        this.b(wC2.dLu, this.dLJ);
                        this.dLQ[++this.dLb] = wC2.dLu;
                        this.dLU[this.dLb] = 0;
                        continue;
                    }
                }
            }
            --this.dLb;
        }
        this.dLk = null;
        this.dLl = null;
    }

    private void t(long[] lArray, int n2) {
        int n3 = n2 % this.dLM;
        long l2 = Long.MIN_VALUE >>> n2 / this.dLM + this.dLP;
        int n4 = n3;
        lArray[n4] = lArray[n4] | l2;
    }

    private void u(long[] lArray, int n2) {
        int n3 = n2 % this.dLM;
        long l2 = Long.MIN_VALUE >>> n2 / this.dLM + this.dLP;
        int n4 = n3;
        lArray[n4] = lArray[n4] & (l2 ^ 0xFFFFFFFFFFFFFFFFL);
    }

    private boolean n(long[] lArray, V v2) {
        for (int i2 = 0; i2 < this.dLM; ++i2) {
            if (this.dLK[i2] <= lArray[i2] && lArray[i2] <= this.dLL[i2]) continue;
            return false;
        }
        this.dLk = wy.ap(lArray);
        this.dLl = v2;
        return true;
    }

    private boolean v(long[] lArray, int n2) {
        int n3;
        int n4 = (n2 + 1) / this.dLM;
        int n5 = this.dLO - n4;
        long l2 = -1L << n5;
        long l3 = l2 ^ 0xFFFFFFFFFFFFFFFFL;
        int n6 = n2 + 1 - this.dLM * n4;
        if (n6 == 0) {
            for (int i2 = 0; i2 < this.dLM; ++i2) {
                if (this.dLK[i2] <= (lArray[i2] | l3) && (lArray[i2] & l2) <= this.dLL[i2]) continue;
                return false;
            }
            return true;
        }
        for (n3 = n6; n3 < this.dLM; ++n3) {
            if (this.dLK[n3] <= (lArray[n3] | l3) && (lArray[n3] & l2) <= this.dLL[n3]) continue;
            return false;
        }
        l2 = (l3 >>>= 1) ^ 0xFFFFFFFFFFFFFFFFL;
        for (n3 = 0; n3 < n6; ++n3) {
            if (this.dLK[n3] <= (lArray[n3] | l3) && (lArray[n3] & l2) <= this.dLL[n3]) continue;
            return false;
        }
        return true;
    }

    private <T> void b(wC<T> wC2, long[] lArray) {
        if (wC2.dLx == null) {
            return;
        }
        this.a(wC2.dLx, wC2.dLy, wC2.dLz, lArray);
    }

    private void h(long[] lArray, int n2, long[] lArray2) {
        int n3 = this.dLM * this.dLO;
        this.a(lArray, n2, n3, lArray2);
    }

    private void a(long[] lArray, int n2, long l2, long[] lArray2) {
        long l3 = Long.MIN_VALUE >>> (n2 & 0x3F);
        int n3 = n2 % this.dLM;
        long l4 = Long.MIN_VALUE >>> this.dN(n2) + this.dLP;
        int n4 = 0;
        int n5 = n2;
        while ((long)n5 < l2) {
            if ((lArray[n4] & l3) == 0L) {
                int n6 = n3;
                lArray2[n6] = lArray2[n6] & (l4 ^ 0xFFFFFFFFFFFFFFFFL);
            } else {
                int n7 = n3;
                lArray2[n7] = lArray2[n7] | l4;
            }
            if (++n3 >= this.dLM) {
                n3 = 0;
                l4 >>>= 1;
            }
            if ((l3 >>>= 1) == 0L) {
                ++n4;
                l3 = Long.MIN_VALUE;
            }
            ++n5;
        }
    }

    private int dN(int n2) {
        int n3 = n2 * this.dLN >>> 16;
        return n3;
    }

    @Override
    public boolean hasNext() {
        return this.dLk != null;
    }

    @Override
    public V next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        V v2 = this.dLl;
        this.l1();
        return v2;
    }

    public long[] ai() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        long[] lArray = this.dLk;
        this.l1();
        return lArray;
    }

    public wA<V> Se() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        wA<V> wA2 = new wA<V>(this.dLk, this.dLl);
        this.l1();
        return wA2;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}

