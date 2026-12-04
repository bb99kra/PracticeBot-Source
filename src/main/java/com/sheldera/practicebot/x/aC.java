/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.aC$com.sheldera.practicebot.x.aD
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.Y;
import com.sheldera.practicebot.x.aC;
import com.sheldera.practicebot.x.aM;
import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

public final class aC<T>
implements ag<T> {
    private final int fL;
    private final aD fM;
    private final long[] fN;
    private long[] fj;
    private long[] fk;
    private y fd;
    private final aM<T> fO;
    private t<T> fG;
    private t<T> fH;
    private boolean fI = false;

    public aC(aM<T> aM2, y y2) {
        this.fL = aM2.bn();
        this.fd = y2;
        this.fM = new com.sheldera.practicebot.x.aD(this);
        this.fN = new long[this.fL];
        this.fO = aM2;
        this.fG = new t<Object>(new long[this.fL], null);
        this.fH = new t<Object>(new long[this.fL], null);
    }

    public aC<T> s(long[] lArray, long[] lArray2) {
        this.fj = lArray;
        this.fk = lArray2;
        com.sheldera.practicebot.x.aD.a((com.sheldera.practicebot.x.aD)this.fM, 0);
        this.fI = false;
        if (this.fO.cv() == null) {
            this.fI = true;
            return this;
        }
        this.fM.e(this.fO.cv());
        this.cg();
        return this;
    }

    private void cg() {
        t<T> t2 = this.fG;
        while (!this.fM.isEmpty()) {
            Y<T> y2 = this.fM.ck();
            while (y2.i(t2)) {
                if (t2.ba()) {
                    y2 = this.fM.e((S)t2.az());
                    continue;
                }
                this.fG = this.fH;
                this.fH = t2;
                return;
            }
            this.fM.cl();
        }
        this.fI = true;
    }

    @Override
    public long[] ai() {
        long[] lArray = this.bh().ae();
        long[] lArray2 = new long[lArray.length];
        if (this.fL > 10) {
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
        while (com.sheldera.practicebot.x.aD.a((com.sheldera.practicebot.x.aD)this.fM) > 1 && !this.fM.ck().cb()) {
            this.fM.cl();
        }
        if (this.fd != null) {
            while (!this.fM.isEmpty() && !this.fd.a(this.fM.ck().ca().bM() + 1, this.fN)) {
                this.fM.cl();
            }
        }
        while (!this.fM.isEmpty() && !this.fM.ck().r(this.fj, this.fk)) {
            this.fM.cl();
        }
    }

    @Override
    public /* synthetic */ ag f(long[] lArray, long[] lArray2) {
        return this.s(lArray, lArray2);
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }

    static /* synthetic */ int a(aC aC2) {
        return aC2.fL;
    }

    static /* synthetic */ long[] b(aC aC2) {
        return aC2.fN;
    }

    static /* synthetic */ long[] c(aC aC2) {
        return aC2.fj;
    }

    static /* synthetic */ long[] d(aC aC2) {
        return aC2.fk;
    }

    static /* synthetic */ y e(aC aC2) {
        return aC2.fd;
    }
}

