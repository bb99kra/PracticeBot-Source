/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.aA$com.sheldera.practicebot.x.aB
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.T;
import com.sheldera.practicebot.x.aA;
import com.sheldera.practicebot.x.aM;
import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

public final class aA<T>
implements ad<T> {
    private final int fC;
    private final aB fD;
    private final long[] fE;
    private y fd;
    private final aM<T> fF;
    private t<T> fG;
    private t<T> fH;
    private boolean fI = false;

    public aA(aM<T> aM2, y y2) {
        this.fC = aM2.bn();
        this.fd = y2;
        this.fD = new com.sheldera.practicebot.x.aB(this);
        this.fE = new long[this.fC];
        this.fF = aM2;
        this.fG = new t<Object>(new long[this.fC], null);
        this.fH = new t<Object>(new long[this.fC], null);
    }

    public aA<T> cf() {
        com.sheldera.practicebot.x.aB.a((com.sheldera.practicebot.x.aB)this.fD, 0);
        this.fI = false;
        if (this.fF.cv() == null) {
            this.fI = true;
            return this;
        }
        this.fD.d(this.fF.cv());
        this.cg();
        return this;
    }

    private void cg() {
        t<T> t2 = this.fG;
        while (!this.fD.isEmpty()) {
            T<T> t3 = this.fD.ch();
            while (t3.i(t2)) {
                if (t2.ba()) {
                    t3 = this.fD.d((S)t2.az());
                    continue;
                }
                this.fG = this.fH;
                this.fH = t2;
                return;
            }
            this.fD.ci();
        }
        this.fI = true;
    }

    @Override
    public long[] ai() {
        long[] lArray = this.bh().ae();
        long[] lArray2 = new long[lArray.length];
        if (this.fC > 10) {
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
        return this.cf();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }

    static /* synthetic */ int a(aA aA2) {
        return aA2.fC;
    }

    static /* synthetic */ long[] b(aA aA2) {
        return aA2.fE;
    }

    static /* synthetic */ y c(aA aA2) {
        return aA2.fd;
    }
}

