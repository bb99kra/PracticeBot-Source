/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.cP$com.sheldera.practicebot.x.cQ
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.N;
import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cJ;
import com.sheldera.practicebot.x.cP;
import com.sheldera.practicebot.x.dh;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

public final class cP<T>
implements ad<T> {
    private final cQ ln;
    private y fd;
    private final dh<T> lo;
    private t<T> fG;
    private t<T> fH;
    private boolean fI = false;

    public cP(dh<T> dh2, y y2) {
        this.fd = y2;
        this.ln = new com.sheldera.practicebot.x.cQ(this);
        this.lo = dh2;
        this.fG = new t<Object>(new long[dh2.bn()], null);
        this.fH = new t<Object>(new long[dh2.bn()], null);
    }

    public cP<T> dM() {
        com.sheldera.practicebot.x.cQ.a((com.sheldera.practicebot.x.cQ)this.ln, 0);
        this.fI = false;
        if (this.lo.dT() == null) {
            this.fI = true;
            return this;
        }
        this.ln.a(this.lo.dT());
        this.cg();
        return this;
    }

    private void cg() {
        t<T> t2 = this.fG;
        while (!this.ln.isEmpty()) {
            cJ<T> cJ2 = this.ln.dN();
            while (cJ2.i(t2)) {
                if (t2.ba()) {
                    cJ2 = this.ln.a((cF)t2.az());
                    continue;
                }
                this.fG = this.fH;
                this.fH = t2;
                return;
            }
            this.ln.dO();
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
        return this.dM();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }

    static /* synthetic */ y a(cP cP2) {
        return cP2.fd;
    }
}

