/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.ek$com.sheldera.practicebot.x.el
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.ee;
import com.sheldera.practicebot.x.ek;
import com.sheldera.practicebot.x.es;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

public final class ek<T>
implements ad<T> {
    public static int pm = 0;
    public static int pn = 0;
    public static int po = 0;
    public static int pp = 0;
    public static int pq = 0;
    public static int pr = 0;
    public static long ps = 0L;
    private final int pt;
    private final el pu;
    private final long[] pv;
    private y fd;
    private final es<T> pw;
    private t<T> px;
    boolean fI = false;

    public ek(es<T> es2, y y2) {
        this.pt = es2.bn();
        this.fd = y2;
        this.pu = new com.sheldera.practicebot.x.el(this);
        this.pv = new long[this.pt];
        this.pw = es2;
    }

    public ek<T> fA() {
        com.sheldera.practicebot.x.el.a((com.sheldera.practicebot.x.el)this.pu, 0);
        this.fI = false;
        if (this.pw.fG() == null) {
            this.fI = true;
            return this;
        }
        if (this.pu.d(this.pw.fG())) {
            this.cg();
        } else {
            this.fI = true;
        }
        return this;
    }

    private void cg() {
        block0: while (!this.pu.isEmpty()) {
            ee ee2 = this.pu.fB();
            while (ee2.ft()) {
                if (ee2.cG()) {
                    aq.a(ee2.cK(), ee2.fs().bM(), this.pv);
                    if (!this.pu.d(ee2.fr())) continue;
                    continue block0;
                }
                this.px = ee2.fu();
                return;
            }
            this.pu.fC();
        }
        this.fI = true;
    }

    @Override
    public long[] ai() {
        long[] lArray = this.bh().ae();
        long[] lArray2 = new long[lArray.length];
        if (this.pt > 10) {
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
    public /* synthetic */ ad bp() {
        return this.fA();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }

    static /* synthetic */ long[] a(ek ek2) {
        return ek2.pv;
    }

    static /* synthetic */ int b(ek ek2) {
        return ek2.pt;
    }

    static /* synthetic */ y c(ek ek2) {
        return ek2.fd;
    }
}

