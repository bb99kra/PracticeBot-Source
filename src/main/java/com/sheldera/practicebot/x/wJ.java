/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.wH;
import com.sheldera.practicebot.x.wI;
import com.sheldera.practicebot.x.wK;
import com.sheldera.practicebot.x.wL;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class wJ<V>
implements Iterator<V> {
    private long dMj = 0L;
    private V dLl = null;
    private boolean dMk = true;
    private final wL<V>[] dMl = E.a(wL.class, 64);
    private static final byte dMm = 0;
    private static final byte dMn = 1;
    private static final byte dMo = 2;
    private final byte[] dMp = new byte[64];
    private int dLb = -1;

    public wJ<V> a(wH<V> wH2) {
        this.dLb = -1;
        this.dMk = true;
        this.dMp[0] = 0;
        wI wI2 = wH2.dMg;
        if (wI2.size == 0) {
            this.dMk = false;
            return this;
        }
        if (wI2.size == 1) {
            this.dLl = wI2.dKO;
            this.dMj = wI2.dMi;
            return this;
        }
        this.dMl[++this.dLb] = wI2.dMh;
        this.l1();
        return this;
    }

    private void l1() {
        while (this.dLb >= 0) {
            wL<V> wL2 = this.dMl[this.dLb];
            if (this.dMp[this.dLb] == 0) {
                this.dMp[this.dLb] = 1;
                if (wL2.dMs == null) {
                    this.dLl = wL2.dLr;
                    this.dMj = wL2.dMu;
                    return;
                }
                this.dMl[++this.dLb] = wL2.dMs;
                this.dMp[this.dLb] = 0;
                continue;
            }
            if (this.dMp[this.dLb] == 1) {
                this.dMp[this.dLb] = 2;
                if (wL2.dMt == null) {
                    this.dLl = wL2.dLs;
                    this.dMj = wL2.dMv;
                    --this.dLb;
                    return;
                }
                this.dMl[++this.dLb] = wL2.dMt;
                this.dMp[this.dLb] = 0;
                continue;
            }
            --this.dLb;
        }
        this.dLl = null;
        this.dMj = 0L;
        this.dMk = false;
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

