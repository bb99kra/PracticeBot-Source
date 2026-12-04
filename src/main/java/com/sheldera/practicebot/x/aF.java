/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.aF$com.sheldera.practicebot.x.aG
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.T;
import com.sheldera.practicebot.x.U;
import com.sheldera.practicebot.x.aF;
import com.sheldera.practicebot.x.aM;
import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.v;
import com.sheldera.practicebot.x.z;
import java.util.Arrays;
import java.util.NoSuchElementException;

public class aF<T>
implements af<T> {
    private final int ga;
    private int fS;
    private aM<T> fF;
    private k fT;
    private int db = -1;
    private final long[] gb;
    private final long[] gc;
    private final U<T, v<T>> gd;
    private final z ge;
    private final aG gf;
    private final T<T> gg;
    private final long[] gh;

    public aF(aM<T> aM2) {
        this.ga = aM2.bn();
        this.gb = new long[this.ga];
        this.gc = new long[this.ga];
        this.fF = aM2;
        this.ge = new z();
        this.gf = new com.sheldera.practicebot.x.aG(this, this.ga);
        this.gd = new U(this.ga, this.gf);
        this.gh = new long[this.ga];
        this.gg = new T(this.ga, this.gh);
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
        if (this.db >= this.gf.size()) {
            throw new NoSuchElementException();
        }
        return this.gf.bb(this.db++);
    }

    @Override
    public boolean hasNext() {
        return this.db < this.gf.size();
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
            this.gf.e(n2, lArray);
            this.l(lArray, n2);
        } else {
            this.gf.clear();
        }
        this.db = 0;
        return this;
    }

    private double b(long[] lArray, S s2) {
        Object object = s2.a(lArray, true, null, null, null, this.fF);
        if (object == null) {
            return this.c(lArray, s2);
        }
        if (object instanceof S) {
            return this.b(lArray, (S)object);
        }
        if (this.fS == 1) {
            return 0.0;
        }
        return this.c(lArray, s2);
    }

    private double c(long[] lArray, S s2) {
        if (s2.bM() <= 52) {
            return this.d(lArray, s2);
        }
        long l2 = -1L << s2.bM() + 1;
        for (int i2 = 0; i2 < this.ga; ++i2) {
            this.gh[i2] = lArray[i2] & l2;
        }
        t<Object> t2 = new t<Object>(this.gh, null);
        this.gg.b(s2, null);
        while (this.gg.i(t2)) {
            if (t2.ba()) {
                this.gg.b((S)t2.az(), null);
                continue;
            }
            if (this.fS > 1 && Arrays.equals(lArray, t2.ae())) continue;
            double d2 = this.fT.a(lArray, this.gh);
            if (d2 > 0.0) {
                return d2;
            }
            return this.d(lArray, s2);
        }
        throw new IllegalStateException();
    }

    private double d(long[] lArray, S s2) {
        long[] lArray2 = new long[this.ga];
        long[] lArray3 = new long[this.ga];
        long l2 = -1L << s2.bM() + 1;
        long l3 = l2 ^ 0xFFFFFFFFFFFFFFFFL;
        for (int i2 = 0; i2 < this.ga; ++i2) {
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
        if (n2 == 1 && this.fF.c(lArray)) {
            v<T> v2 = this.gf.cr();
            v2.a(lArray, this.fF.d(lArray), 0.0);
            this.ge.a(lArray, this.fT, Double.MAX_VALUE);
            this.gf.w(v2);
            return;
        }
        if (this.fF.size() <= n2) {
            ad<T> ad2 = this.fF.bm();
            while (ad2.hasNext()) {
                t t2 = ad2.bh();
                v v3 = this.gf.cr();
                v3.a(t2, this.fT.a(lArray, t2.ae()));
                this.ge.a(lArray, this.fT, Double.MAX_VALUE);
                this.gf.w(v3);
            }
            return;
        }
        double d2 = this.b(lArray, this.fF.cv());
        while (!this.b(d2, n2, lArray)) {
            d2 *= 10.0;
        }
    }

    private final boolean b(double d2, int n2, long[] lArray) {
        com.sheldera.practicebot.x.aG.a((com.sheldera.practicebot.x.aG)this.gf, d2);
        this.ge.a(lArray, this.fT, d2);
        this.fT.a(d2, lArray, this.gb, this.gc);
        this.gd.a(this.fF.cv(), this.gb, this.gc, Integer.MAX_VALUE);
        return this.gf.size() >= n2;
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.cn();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.cm();
    }

    static /* synthetic */ k a(aF aF2) {
        return aF2.fT;
    }

    static /* synthetic */ z b(aF aF2) {
        return aF2.ge;
    }

    static /* synthetic */ long[] c(aF aF2) {
        return aF2.gb;
    }

    static /* synthetic */ long[] d(aF aF2) {
        return aF2.gc;
    }
}

