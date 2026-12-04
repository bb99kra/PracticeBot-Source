/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.cU$com.sheldera.practicebot.x.cV
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.N;
import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cO;
import com.sheldera.practicebot.x.cU;
import com.sheldera.practicebot.x.dh;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

public final class cU<T>
implements ag<T> {
    private final int lw;
    private final cV lx;
    private long[] fj;
    private long[] fk;
    private y fd;
    private final dh<T> ly;
    private t<T> fG;
    private t<T> fH;
    private boolean fI = false;

    public cU(dh<T> dh2, y y2) {
        this.lw = dh2.bn();
        this.fd = y2;
        this.lx = new com.sheldera.practicebot.x.cV(this);
        this.ly = dh2;
        this.fG = new t<Object>(new long[this.lw], null);
        this.fH = new t<Object>(new long[this.lw], null);
    }

    public cU<T> y(long[] lArray, long[] lArray2) {
        this.fj = lArray;
        this.fk = lArray2;
        com.sheldera.practicebot.x.cV.a((com.sheldera.practicebot.x.cV)this.lx, 0);
        this.fI = false;
        if (this.ly.dT() == null) {
            this.fI = true;
            return this;
        }
        this.lx.d(this.ly.dT(), null);
        this.cg();
        return this;
    }

    private void cg() {
        t<T> t2 = this.fG;
        while (!this.lx.isEmpty()) {
            cO<T> cO2 = this.lx.dQ();
            while (cO2.i(t2)) {
                if (t2.ba()) {
                    cO2 = this.lx.d((cF)t2.az(), t2.ae());
                    continue;
                }
                this.fG = this.fH;
                this.fH = t2;
                return;
            }
            this.lx.dR();
        }
        this.fI = true;
    }

    @Override
    public long[] ai() {
        long[] lArray = this.bh().ae();
        long[] lArray2 = new long[lArray.length];
        N.c(lArray, 0, lArray2, 0, lArray.length);
        return lArray2;
    }

    @Override
    public T ak() {
        return this.bh().ag();
    }

    @Override
    public boolean hasNext() {
        return !this.fI;
    }

    public t<T> bg() {
        return new t<T>(this.bh());
    }

    @Override
    public T next() {
        T t2 = this.bh().ag();
        return t2 == aq.h0 ? null : (T)t2;
    }

    @Override
    public t<T> bh() {
        if (this.fI) {
            throw new NoSuchElementException();
        }
        t<T> t2 = this.fH;
        this.cg();
        return t2;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override
    public /* synthetic */ ag f(long[] lArray, long[] lArray2) {
        return this.y(lArray, lArray2);
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }

    static /* synthetic */ int a(cU cU2) {
        return cU2.lw;
    }

    static /* synthetic */ long[] b(cU cU2) {
        return cU2.fj;
    }

    static /* synthetic */ long[] c(cU cU2) {
        return cU2.fk;
    }

    static /* synthetic */ y d(cU cU2) {
        return cU2.fd;
    }
}

