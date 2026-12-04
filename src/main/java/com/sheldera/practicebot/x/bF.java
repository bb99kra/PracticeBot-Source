/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.bF$com.sheldera.practicebot.x.bG
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aY;
import com.sheldera.practicebot.x.aZ;
import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.bF;
import com.sheldera.practicebot.x.bR;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

public final class bF<T>
implements ad<T> {
    private final int hS;
    private final bG hT;
    private final long[] hU;
    private y fd;
    private final bR<T> hV;
    private t<T> fG;
    private t<T> fH;
    private boolean fI = false;

    public bF(bR<T> bR2, y y2) {
        this.hS = bR2.bn();
        this.fd = y2;
        this.hT = new com.sheldera.practicebot.x.bG(this);
        this.hU = new long[this.hS];
        this.hV = bR2;
        this.fG = new t<Object>(new long[this.hS], null);
        this.fH = new t<Object>(new long[this.hS], null);
    }

    public bF<T> cV() {
        com.sheldera.practicebot.x.bG.a((com.sheldera.practicebot.x.bG)this.hT, 0);
        this.fI = false;
        if (this.hV.dd() == null) {
            this.fI = true;
            return this;
        }
        this.hT.b(this.hV.dd());
        this.cg();
        return this;
    }

    private void cg() {
        t<T> t2 = this.fG;
        while (!this.hT.isEmpty()) {
            aZ<T> aZ2 = this.hT.cX();
            while (aZ2.i(t2)) {
                if (t2.ba()) {
                    aZ2 = this.hT.b((aY)t2.az());
                    continue;
                }
                this.fG = this.fH;
                this.fH = t2;
                return;
            }
            this.hT.cY();
        }
        this.fI = true;
    }

    @Override
    public long[] ai() {
        long[] lArray = this.bh().ae();
        long[] lArray2 = new long[lArray.length];
        if (this.hS > 10) {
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
        return this.cV();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }

    static /* synthetic */ int a(bF bF2) {
        return bF2.hS;
    }

    static /* synthetic */ long[] b(bF bF2) {
        return bF2.hU;
    }

    static /* synthetic */ y c(bF bF2) {
        return bF2.fd;
    }
}

