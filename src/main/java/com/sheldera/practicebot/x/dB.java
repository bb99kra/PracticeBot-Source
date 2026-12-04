/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.dB$com.sheldera.practicebot.x.dC
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.N;
import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.dB;
import com.sheldera.practicebot.x.dT;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.dv;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

public final class dB<T>
implements ad<T> {
    private final dC mV;
    private y fd;
    private final dT<T> mW;
    private t<T> fG;
    private t<T> fH;
    private boolean fI = false;

    public dB(dT<T> dT2, y y2) {
        int n2 = dT2.bn();
        this.fd = y2;
        this.mV = new com.sheldera.practicebot.x.dC(this);
        this.mW = dT2;
        this.fG = new t<Object>(new long[n2], null);
        this.fH = new t<Object>(new long[n2], null);
    }

    public dB<T> ez() {
        com.sheldera.practicebot.x.dC.a((com.sheldera.practicebot.x.dC)this.mV, 0);
        this.fI = false;
        if (this.mW.eG() == null) {
            this.fI = true;
            return this;
        }
        this.mV.a(this.mW.eG());
        this.cg();
        return this;
    }

    private void cg() {
        t<T> t2 = this.fG;
        while (!this.mV.isEmpty()) {
            dv<T> dv2 = this.mV.eA();
            while (dv2.i(t2)) {
                if (t2.ba()) {
                    dv2 = this.mV.a((dr)t2.az());
                    continue;
                }
                this.fG = this.fH;
                this.fH = t2;
                return;
            }
            this.mV.eB();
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
        return this.bh().ag();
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
    public /* synthetic */ ad bp() {
        return this.ez();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }

    static /* synthetic */ y a(dB dB2) {
        return dB2.fd;
    }
}

