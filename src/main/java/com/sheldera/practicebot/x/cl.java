/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.cl$com.sheldera.practicebot.x.cm
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.bU;
import com.sheldera.practicebot.x.bW;
import com.sheldera.practicebot.x.cl;
import com.sheldera.practicebot.x.cs;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.v;
import com.sheldera.practicebot.x.z;
import java.util.Arrays;
import java.util.NoSuchElementException;

public class cl<T>
implements af<T> {
    private final int jM;
    private int fS;
    private cs<T> jn;
    private k fT;
    private int db = -1;
    private final long[] jN;
    private final long[] jO;
    private final bW<T, v<T>> jP;
    private final z jQ;
    private final cm jR;
    private final bU<T> jS;
    private final long[] jT;

    public cl(cs<T> cs2) {
        this.jM = cs2.bn();
        this.jN = new long[this.jM];
        this.jO = new long[this.jM];
        this.jn = cs2;
        this.jQ = new z();
        this.jR = new com.sheldera.practicebot.x.cm(this, this.jM);
        this.jP = new bW(this.jM, this.jR);
        this.jT = new long[this.jM];
        this.jS = new bU(this.jM, this.jT);
    }

    @Override
    public long[] ai() {
        return this.cn().ae();
    }

    @Override
    public T ak() {
        return this.cn().ag();
    }

    public v<T> cm() {
        return new v<T>(this.cn());
    }

    public v<T> cn() {
        if (this.db >= this.jR.size()) {
            throw new NoSuchElementException();
        }
        return this.jR.bb(this.db++);
    }

    @Override
    public boolean hasNext() {
        return this.db < this.jR.size();
    }

    @Override
    public T next() {
        return this.ak();
    }

    @Override
    public af<T> a(int n2, k k2, long ... lArray) {
        this.fT = k2 == null ? this.fT : k2;
        this.fS = n2;
        if (n2 > 0) {
            this.jR.e(n2, lArray);
            this.l(lArray, n2);
        } else {
            this.jR.clear();
        }
        this.db = 0;
        return this;
    }

    private double a(long[] lArray, bT bT2) {
        Object object = bT2.a(lArray, true, null, null, null, this.jn);
        if (object == null) {
            return this.b(lArray, bT2);
        }
        if (object instanceof bT) {
            return this.a(lArray, (bT)object);
        }
        if (this.fS == 1) {
            return 0.0;
        }
        return this.b(lArray, bT2);
    }

    private double b(long[] lArray, bT bT2) {
        if (bT2.bM() <= 52) {
            return this.c(lArray, bT2);
        }
        long l2 = -1L << bT2.bM() + 1;
        for (int i2 = 0; i2 < this.jM; ++i2) {
            this.jT[i2] = lArray[i2] & l2;
        }
        t<Object> t2 = new t<Object>(this.jT, null);
        this.jS.b(bT2, null);
        while (this.jS.i(t2)) {
            if (t2.ba()) {
                this.jS.b((bT)t2.az(), null);
                continue;
            }
            if (this.fS > 1 && Arrays.equals(lArray, t2.ae())) continue;
            double d2 = this.fT.a(lArray, this.jT);
            if (d2 > 0.0) {
                return d2;
            }
            return this.c(lArray, bT2);
        }
        throw new IllegalStateException();
    }

    private double c(long[] lArray, bT bT2) {
        long[] lArray2 = new long[this.jM];
        long[] lArray3 = new long[this.jM];
        long l2 = -1L << bT2.bM() + 1;
        long l3 = l2 ^ 0xFFFFFFFFFFFFFFFFL;
        for (int i2 = 0; i2 < this.jM; ++i2) {
            lArray2[i2] = lArray[i2] & l2;
            lArray3[i2] = lArray[i2] & l2 | l3;
        }
        double d2 = this.fT.a(lArray2, lArray3);
        if (d2 <= 0.0 || Double.isNaN(d2)) {
            return 1.0;
        }
        return d2 * 0.5;
    }

    private void l(long[] lArray, int n2) {
        if (n2 == 1 && this.jn.c(lArray)) {
            v<T> v2 = this.jR.cr();
            v2.a(lArray, this.jn.d(lArray), 0.0);
            this.jQ.a(lArray, this.fT, Double.MAX_VALUE);
            this.jR.w(v2);
            return;
        }
        if (this.jn.size() <= n2) {
            ad<T> ad2 = this.jn.bm();
            while (ad2.hasNext()) {
                t t2 = ad2.bh();
                v v3 = this.jR.cr();
                v3.a(t2, this.fT.a(lArray, t2.ae()));
                this.jQ.a(lArray, this.fT, Double.MAX_VALUE);
                this.jR.w(v3);
            }
            return;
        }
        double d2 = this.a(lArray, this.jn.du());
        while (!this.d(d2, n2, lArray)) {
            d2 *= 10.0;
        }
    }

    private final boolean d(double d2, int n2, long[] lArray) {
        com.sheldera.practicebot.x.cm.a((com.sheldera.practicebot.x.cm)this.jR, d2);
        this.jQ.a(lArray, this.fT, d2);
        this.fT.a(d2, lArray, this.jN, this.jO);
        this.jP.a(this.jn.du(), this.jN, this.jO, Integer.MAX_VALUE);
        return this.jR.size() >= n2;
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.cn();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.cm();
    }

    static /* synthetic */ k a(cl cl2) {
        return cl2.fT;
    }

    static /* synthetic */ z b(cl cl2) {
        return cl2.jQ;
    }

    static /* synthetic */ long[] c(cl cl2) {
        return cl2.jN;
    }

    static /* synthetic */ long[] d(cl cl2) {
        return cl2.jO;
    }
}

