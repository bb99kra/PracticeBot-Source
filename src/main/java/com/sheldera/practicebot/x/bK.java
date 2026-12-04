/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.bK$com.sheldera.practicebot.x.bL
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aY;
import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.bE;
import com.sheldera.practicebot.x.bK;
import com.sheldera.practicebot.x.bR;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

public final class bK<T>
implements ag<T> {
    private final int in;
    private final bL io;
    private final long[] ip;
    private long[] fj;
    private long[] fk;
    private y fd;
    private final bR<T> iq;
    private t<T> fG;
    private t<T> fH;
    private boolean fI = false;

    public bK(bR<T> bR2, y y2) {
        this.in = bR2.bn();
        this.fd = y2;
        this.io = new com.sheldera.practicebot.x.bL(this);
        this.ip = new long[this.in];
        this.iq = bR2;
        this.fG = new t<Object>(new long[this.in], null);
        this.fH = new t<Object>(new long[this.in], null);
    }

    public bK<T> u(long[] lArray, long[] lArray2) {
        this.fj = lArray;
        this.fk = lArray2;
        com.sheldera.practicebot.x.bL.a((com.sheldera.practicebot.x.bL)this.io, 0);
        this.fI = false;
        if (this.iq.dd() == null) {
            this.fI = true;
            return this;
        }
        this.io.c(this.iq.dd());
        this.cg();
        return this;
    }

    private void cg() {
        t<T> t2 = this.fG;
        while (!this.io.isEmpty()) {
            bE<T> bE2 = this.io.da();
            while (bE2.i(t2)) {
                if (t2.ba()) {
                    bE2 = this.io.c((aY)t2.az());
                    continue;
                }
                this.fG = this.fH;
                this.fH = t2;
                return;
            }
            this.io.db();
        }
        this.fI = true;
    }

    @Override
    public long[] ai() {
        long[] lArray = this.bh().ae();
        long[] lArray2 = new long[lArray.length];
        if (this.in > 10) {
            System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
        } else {
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                lArray2[i2] = lArray[i2];
            }
        }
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

    public void cj() {
        while (com.sheldera.practicebot.x.bL.a((com.sheldera.practicebot.x.bL)this.io) > 1 && !this.io.da().cb()) {
            this.io.db();
        }
        if (this.fd != null) {
            while (!this.io.isEmpty() && !this.fd.a(this.io.da().cU().bM() + 1, this.ip)) {
                this.io.db();
            }
        }
        while (!this.io.isEmpty() && !this.io.da().r(this.fj, this.fk)) {
            this.io.db();
        }
    }

    @Override
    public /* synthetic */ ag f(long[] lArray, long[] lArray2) {
        return this.u(lArray, lArray2);
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }

    static /* synthetic */ int a(bK bK2) {
        return bK2.in;
    }

    static /* synthetic */ long[] b(bK bK2) {
        return bK2.ip;
    }

    static /* synthetic */ long[] c(bK bK2) {
        return bK2.fj;
    }

    static /* synthetic */ long[] d(bK bK2) {
        return bK2.fk;
    }

    static /* synthetic */ y e(bK bK2) {
        return bK2.fd;
    }
}

