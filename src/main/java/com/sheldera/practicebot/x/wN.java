/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.wH;
import com.sheldera.practicebot.x.wI;
import com.sheldera.practicebot.x.wK;
import com.sheldera.practicebot.x.wL;
import com.sheldera.practicebot.x.wx;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class wN<V>
implements Iterator<V> {
    private long dMx;
    private long dMy;
    private long dMj = 0L;
    private V dLl = null;
    boolean dMk = true;
    private final wL<V>[] dMF = E.a(wL.class, 64);
    private static final byte dMG = 0;
    private static final byte dMH = 1;
    private static final byte dMI = 2;
    private final byte[] dMJ = new byte[64];
    private final long[] dMK = new long[64];
    private int dLb = -1;

    public wN<V> b(wH<V> wH2, long l2, long l3) {
        this.dLb = -1;
        this.dMk = true;
        this.dMJ[0] = 0;
        wI wI2 = wH2.dMg;
        this.dMx = l2;
        this.dMy = l3;
        if (wI2.size == 0) {
            this.dMk = false;
            return this;
        }
        if (wI2.size == 1) {
            this.dMk = this.b(wI2.dMi, wI2.dKO);
            return this;
        }
        wL wL2 = wI2.dMh;
        if (!this.u(wI2.dMi, wL2.dMw - 1)) {
            this.dMk = false;
            return this;
        }
        this.dMF[++this.dLb] = wI2.dMh;
        this.dMK[this.dLb] = wI2.dMi;
        this.l1();
        return this;
    }

    private void l1() {
        while (this.dLb >= 0) {
            long l2;
            wL<V> wL2 = this.dMF[this.dLb];
            if (this.dMJ[this.dLb] == 0) {
                this.dMJ[this.dLb] = 1;
                l2 = wx.s(this.dMK[this.dLb], wL2.dMw);
                if (this.u(l2, wL2.dMw)) {
                    if (wL2.dMs == null) {
                        if (this.b(wL2.dMu, wL2.dLr)) {
                            return;
                        }
                    } else {
                        this.dMF[++this.dLb] = wL2.dMs;
                        this.dMK[this.dLb] = wL2.dMu;
                        this.dMJ[this.dLb] = 0;
                        continue;
                    }
                }
            }
            if (this.dMJ[this.dLb] == 1) {
                this.dMJ[this.dLb] = 2;
                l2 = wx.r(this.dMK[this.dLb], wL2.dMw);
                if (this.u(l2, wL2.dMw)) {
                    if (wL2.dMt == null) {
                        if (this.b(wL2.dMv, wL2.dLs)) {
                            --this.dLb;
                            return;
                        }
                    } else {
                        this.dMF[++this.dLb] = wL2.dMt;
                        this.dMK[this.dLb] = wL2.dMv;
                        this.dMJ[this.dLb] = 0;
                        continue;
                    }
                }
            }
            --this.dLb;
        }
        this.dLl = null;
        this.dMj = 0L;
        this.dMk = false;
    }

    private boolean b(long l2, V v2) {
        if (((l2 | this.dMx) & this.dMy) != l2) {
            return false;
        }
        this.dLl = v2;
        this.dMj = l2;
        return true;
    }

    private boolean u(long l2, int n2) {
        int n3 = 63 - n2;
        return ((l2 | this.dMx) & this.dMy ^ l2) >>> n3 == 0L;
    }

    @Override
    public boolean hasNext() {
        return this.dMk;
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

    public long ap() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        long l2 = this.dMj;
        this.l1();
        return l2;
    }

    public wK<V> Si() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        wK<V> wK2 = new wK<V>(this.dMj, this.dLl);
        this.l1();
        return wK2;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}

