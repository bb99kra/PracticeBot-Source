/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.cc$com.sheldera.practicebot.x.cd
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.bU;
import com.sheldera.practicebot.x.cc;
import com.sheldera.practicebot.x.cs;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class cc<T>
implements ad<T> {
    private final int jk;
    private final cd jl;
    private final long[] jm;
    private y fd;
    private final cs<T> jn;
    private t<T> fG;
    private t<T> fH;
    private boolean fI = false;

    public cc(cs<T> cs2, y y2) {
        this.jk = cs2.bn();
        this.fd = y2;
        this.jl = new com.sheldera.practicebot.x.cd(this);
        this.jm = new long[this.jk];
        this.jn = cs2;
        this.fG = new t<Object>(new long[this.jk], null);
        this.fH = new t<Object>(new long[this.jk], null);
    }

    public cc<T> do() {
        com.sheldera.practicebot.x.cd.a((com.sheldera.practicebot.x.cd)this.jl, 0);
        this.fI = false;
        if (this.jn.du() == null) {
            this.fI = true;
            return this;
        }
        this.jl.d(this.jn.du());
        this.cg();
        return this;
    }

    private void cg() {
        t<T> t2 = this.fG;
        while (!this.jl.isEmpty()) {
            bU<T> bU2 = this.jl.dp();
            while (bU2.i(t2)) {
                if (t2.ba()) {
                    bU2 = this.jl.d((bT)t2.az());
                    continue;
                }
                this.fG = this.fH;
                this.fH = t2;
                return;
            }
            this.jl.dq();
        }
        this.fI = true;
    }

    @Override
    public long[] ai() {
        long[] lArray = this.bh().ae();
        long[] lArray2 = new long[lArray.length];
        if (this.jk > 10) {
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
        return this.do();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }

    static /* synthetic */ int a(cc cc2) {
        return cc2.jk;
    }

    static /* synthetic */ long[] b(cc cc2) {
        return cc2.jm;
    }

    static /* synthetic */ y c(cc cc2) {
        return cc2.fd;
    }
}

