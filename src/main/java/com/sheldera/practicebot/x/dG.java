/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.dG$com.sheldera.practicebot.x.dH
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.N;
import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.dA;
import com.sheldera.practicebot.x.dG;
import com.sheldera.practicebot.x.dT;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

public final class dG<T>
implements ag<T> {
    private final int ne;
    private final dH nf;
    private long[] fj;
    private long[] fk;
    private y fd;
    private final dT<T> ng;
    private t<T> fG;
    private t<T> fH;
    private boolean fI = false;

    public dG(dT<T> dT2, y y2) {
        this.ne = dT2.bn();
        this.fd = y2;
        this.nf = new com.sheldera.practicebot.x.dH(this);
        this.ng = dT2;
        this.fG = new t<Object>(new long[this.ne], null);
        this.fH = new t<Object>(new long[this.ne], null);
    }

    public dG<T> ae(long[] lArray, long[] lArray2) {
        this.fj = lArray;
        this.fk = lArray2;
        com.sheldera.practicebot.x.dH.a((com.sheldera.practicebot.x.dH)this.nf, 0);
        this.fI = false;
        if (this.ng.eG() == null) {
            this.fI = true;
            return this;
        }
        this.nf.d(this.ng.eG(), null);
        this.cg();
        return this;
    }

    private void cg() {
        t<T> t2 = this.fG;
        while (!this.nf.isEmpty()) {
            dA<T> dA2 = this.nf.eD();
            while (dA2.i(t2)) {
                if (t2.ba()) {
                    dA2 = this.nf.d((dr)t2.az(), t2.ae());
                    continue;
                }
                this.fG = this.fH;
                this.fH = t2;
                return;
            }
            this.nf.eE();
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
        return this.ae(lArray, lArray2);
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }

    static /* synthetic */ int a(dG dG2) {
        return dG2.ne;
    }

    static /* synthetic */ long[] b(dG dG2) {
        return dG2.fj;
    }

    static /* synthetic */ long[] c(dG dG2) {
        return dG2.fk;
    }

    static /* synthetic */ y d(dG dG2) {
        return dG2.fd;
    }
}

