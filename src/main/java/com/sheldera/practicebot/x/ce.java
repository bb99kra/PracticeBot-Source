/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.ce$com.sheldera.practicebot.x.cf
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.ca;
import com.sheldera.practicebot.x.ce;
import com.sheldera.practicebot.x.cs;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

public final class ce<T>
implements ag<T> {
    private final int jq;
    private final cf jr;
    private final long[] js;
    private long[] fj;
    private long[] fk;
    private y fd;
    private final cs<T> jt;
    private t<T> fG;
    private t<T> fH;
    private boolean fI = false;

    public ce(cs<T> cs2, y y2) {
        this.jq = cs2.bn();
        this.fd = y2;
        this.jr = new com.sheldera.practicebot.x.cf(this);
        this.js = new long[this.jq];
        this.jt = cs2;
        this.fG = new t<Object>(new long[this.jq], null);
        this.fH = new t<Object>(new long[this.jq], null);
    }

    public ce<T> v(long[] lArray, long[] lArray2) {
        this.fj = lArray;
        this.fk = lArray2;
        com.sheldera.practicebot.x.cf.a((com.sheldera.practicebot.x.cf)this.jr, 0);
        this.fI = false;
        if (this.jt.du() == null) {
            this.fI = true;
            return this;
        }
        this.jr.e(this.jt.du());
        this.cg();
        return this;
    }

    private void cg() {
        t<T> t2 = this.fG;
        while (!this.jr.isEmpty()) {
            ca<T> ca2 = this.jr.dr();
            while (ca2.i(t2)) {
                if (t2.ba()) {
                    ca2 = this.jr.e((bT)t2.az());
                    continue;
                }
                this.fG = this.fH;
                this.fH = t2;
                return;
            }
            this.jr.ds();
        }
        this.fI = true;
    }

    @Override
    public long[] ai() {
        long[] lArray = this.bh().ae();
        long[] lArray2 = new long[lArray.length];
        if (this.jq > 10) {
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
        while (com.sheldera.practicebot.x.cf.a((com.sheldera.practicebot.x.cf)this.jr) > 1 && !this.jr.dr().cb()) {
            this.jr.ds();
        }
        if (this.fd != null) {
            while (!this.jr.isEmpty() && !this.fd.a(this.jr.dr().dm().bM() + 1, this.js)) {
                this.jr.ds();
            }
        }
        while (!this.jr.isEmpty() && !this.jr.dr().r(this.fj, this.fk)) {
            this.jr.ds();
        }
    }

    @Override
    public /* synthetic */ ag f(long[] lArray, long[] lArray2) {
        return this.v(lArray, lArray2);
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }

    static /* synthetic */ int a(ce ce2) {
        return ce2.jq;
    }

    static /* synthetic */ long[] b(ce ce2) {
        return ce2.js;
    }

    static /* synthetic */ long[] c(ce ce2) {
        return ce2.fj;
    }

    static /* synthetic */ long[] d(ce ce2) {
        return ce2.fk;
    }

    static /* synthetic */ y e(ce ce2) {
        return ce2.fd;
    }
}

