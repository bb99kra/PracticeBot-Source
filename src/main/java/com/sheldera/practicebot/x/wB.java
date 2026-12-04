/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wA;
import com.sheldera.practicebot.x.wC;
import com.sheldera.practicebot.x.wx;
import com.sheldera.practicebot.x.wy;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class wB<V>
implements Iterator<V> {
    private final long[] dLj;
    private long[] dLk = null;
    private V dLl = null;
    private final wC<V>[] dLm;
    private static final byte dLn = 0;
    private static final byte dLo = 1;
    private static final byte dLp = 2;
    private final byte[] dLq;
    private int dLb = -1;

    public wB(wy<V> wy2, int n2) {
        this.dLm = (wC[])new Object[n2];
        this.dLq = new byte[n2];
        int n3 = n2 + 63 >>> 6;
        this.dLj = new long[n3];
        if (wy.a(wy2) != null) {
            this.m(wy.a(wy2), wy.b(wy2));
            return;
        }
        if (wy.c(wy2) == null) {
            return;
        }
        wC wC2 = wy.c(wy2);
        wy.a(wC2, this.dLj);
        this.dLm[++this.dLb] = wy.c(wy2);
        this.l1();
    }

    private void l1() {
        while (this.dLb >= 0) {
            wC<V> wC2 = this.dLm[this.dLb];
            if (this.dLq[this.dLb] == 0) {
                this.dLq[this.dLb] = 1;
                wx.a(this.dLj, wC2.dLz, false);
                if (wC2.dLv != null) {
                    wy.an(wC2.dLv, this.dLj);
                    this.m(this.dLj, wC2.dLr);
                    return;
                }
                wy.a(wC2.dLt, this.dLj);
                this.dLm[++this.dLb] = wC2.dLt;
                this.dLq[this.dLb] = 0;
                continue;
            }
            if (this.dLq[this.dLb] == 1) {
                this.dLq[this.dLb] = 2;
                wx.a(this.dLj, wC2.dLz, true);
                if (wC2.dLw != null) {
                    wy.an(wC2.dLw, this.dLj);
                    this.m(this.dLj, wC2.dLs);
                    --this.dLb;
                    return;
                }
                wy.a(wC2.dLu, this.dLj);
                this.dLm[++this.dLb] = wC2.dLu;
                this.dLq[this.dLb] = 0;
                continue;
            }
            --this.dLb;
        }
        this.dLl = null;
        this.dLk = null;
    }

    private void m(long[] lArray, V v2) {
        this.dLl = v2;
        this.dLk = wy.ap(lArray);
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

