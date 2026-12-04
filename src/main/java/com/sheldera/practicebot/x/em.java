/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.em$com.sheldera.practicebot.x.en
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.ej;
import com.sheldera.practicebot.x.em;
import com.sheldera.practicebot.x.es;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

public final class em<T>
implements ag<T> {
    private final int pA;
    private final en pB;
    private final long[] pC;
    private long[] fj;
    private long[] fk;
    private y fd;
    private final es<T> pD;
    private t<T> px;
    boolean fI = false;

    public em(es<T> es2, y y2) {
        this.pA = es2.bn();
        this.fd = y2;
        this.pB = new com.sheldera.practicebot.x.en(this);
        this.pC = new long[this.pA];
        this.pD = es2;
    }

    public em<T> ah(long[] lArray, long[] lArray2) {
        this.fj = lArray;
        this.fk = lArray2;
        com.sheldera.practicebot.x.en.a((com.sheldera.practicebot.x.en)this.pB, 0);
        this.fI = false;
        if (this.pD.fG() == null) {
            this.fI = true;
            return this;
        }
        if (this.pB.d(this.pD.fG())) {
            this.cg();
        } else {
            this.fI = true;
        }
        return this;
    }

    private void cg() {
        block0: while (!this.pB.isEmpty()) {
            ej ej2 = this.pB.fD();
            while (ej2.ft()) {
                if (ej2.cG()) {
                    aq.a(ej2.cK(), ej2.fs().bM(), this.pC);
                    if (!this.pB.d(ej2.fr())) continue;
                    continue block0;
                }
                this.px = ej2.fu();
                return;
            }
            this.pB.fE();
        }
        this.fI = true;
    }

    @Override
    public long[] ai() {
        long[] lArray = this.bh().ae();
        long[] lArray2 = new long[lArray.length];
        if (this.pA > 10) {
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
        t<T> t2 = this.px;
        this.cg();
        return t2;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override
    public /* synthetic */ ag f(long[] lArray, long[] lArray2) {
        return this.ah(lArray, lArray2);
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }

    static /* synthetic */ long[] a(em em2) {
        return em2.pC;
    }

    static /* synthetic */ long[] b(em em2) {
        return em2.fj;
    }

    static /* synthetic */ long[] c(em em2) {
        return em2.fk;
    }

    static /* synthetic */ y d(em em2) {
        return em2.fd;
    }

    static /* synthetic */ int e(em em2) {
        return em2.pA;
    }
}

