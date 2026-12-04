/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.T;
import com.sheldera.practicebot.x.aC;
import com.sheldera.practicebot.x.aM;
import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.v;
import com.sheldera.practicebot.x.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;

public class aE<T>
implements af<T> {
    private final int fR;
    private int fS;
    private aM<T> fF;
    private k fT;
    private final ArrayList<v<T>> fU = new ArrayList();
    private int fV = 0;
    private int db = -1;
    private final long[] fW;
    private final long[] fX;
    private final aC<T> fY;
    private final z fZ;

    public aE(aM<T> aM2) {
        this.fR = aM2.bn();
        this.fW = new long[this.fR];
        this.fX = new long[this.fR];
        this.fF = aM2;
        this.fZ = new z();
        this.fY = new aC<T>(aM2, this.fZ);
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
        if (this.db >= this.fV) {
            throw new NoSuchElementException();
        }
        return this.fU.get(this.db++);
    }

    @Override
    public boolean hasNext() {
        return this.db < this.fV;
    }

    @Override
    public T next() {
        return this.ak();
    }

    @Override
    public af<T> a(int n2, k k2, long ... lArray) {
        this.fT = k2 == null ? this.fT : k2;
        this.fS = n2;
        this.co();
        if (n2 > 0) {
            this.l(lArray, n2);
        }
        this.db = 0;
        return this;
    }

    private void t(long[] lArray, long[] lArray2) {
        this.a(lArray, this.fF.cv(), lArray2);
    }

    private long[] a(long[] lArray, S s2, long[] lArray2) {
        Object object = s2.a(lArray, true, null, null, null, this.fF);
        if (object == null) {
            return this.a(lArray2, lArray, s2);
        }
        if (object instanceof S) {
            return this.a(lArray, (S)object, lArray2);
        }
        if (this.fS == 1) {
            System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
            return lArray2;
        }
        return this.a(lArray2, lArray, s2);
    }

    private long[] a(long[] lArray, long[] lArray2, S s2) {
        long l2 = -1L << s2.bM() + 1;
        for (int i2 = 0; i2 < this.fR; ++i2) {
            lArray[i2] = lArray2[i2] & l2;
        }
        T<Object> t2 = new T<Object>(this.fR, lArray);
        t<Object> t3 = new t<Object>(lArray, null);
        t2.b(s2, null);
        while (t2.i(t3)) {
            if (t3.ba()) {
                t2.b((S)t3.az(), null);
                continue;
            }
            if (this.fS > 1 && Arrays.equals(lArray2, t3.ae())) continue;
            return lArray;
        }
        throw new IllegalStateException();
    }

    private void l(long[] lArray, int n2) {
        if (n2 == 1 && this.fF.c(lArray)) {
            this.a(new t<T>(lArray, this.fF.d(lArray)), lArray);
            return;
        }
        if (this.fF.size() <= n2) {
            ad<T> ad2 = this.fF.bm();
            while (ad2.hasNext()) {
                t t2 = ad2.bh();
                this.a(t2, lArray);
            }
            this.cp();
            return;
        }
        long[] lArray2 = new long[this.fR];
        this.t(lArray, lArray2);
        double d2 = this.fT.a(lArray, lArray2);
        while (!this.a(d2, n2, lArray)) {
            d2 *= 10.0;
        }
    }

    private final boolean a(double d2, int n2, long[] lArray) {
        double d3 = (double)this.fR * d2 / 2.251799813685248E15;
        int n3 = 10;
        this.co();
        this.fZ.a(lArray, this.fT, d2);
        this.fT.a(d2, lArray, this.fW, this.fX);
        this.fY.s(this.fW, this.fX);
        while (this.fY.hasNext() && this.fV < n2) {
            t<T> t2 = this.fY.bh();
            this.a(t2, lArray);
        }
        this.cp();
        if (this.fV < n2) {
            return false;
        }
        if (!this.fY.hasNext()) {
            return true;
        }
        d2 = this.fU.get(n2 - 1).bb();
        this.fZ.a(lArray, this.fT, d2);
        this.fT.a(d2, lArray, this.fW, this.fX);
        this.fY.cj();
        int n4 = 0;
        while (this.fY.hasNext()) {
            t<T> t3 = this.fY.bh();
            this.a(t3, lArray);
            if (++n4 % 10 != 0) continue;
            d2 = this.a(n2, d3, d2);
            this.fZ.a(lArray, this.fT, d2);
            this.fT.a(d2, lArray, this.fW, this.fX);
            this.fY.cj();
        }
        this.a(n2, d3, d2);
        return true;
    }

    private double a(int n2, double d2, double d3) {
        this.cp();
        double d4 = this.fU.get(n2 - 1).bb();
        if (d4 < d3 + d2) {
            d3 = d4;
            for (int i2 = n2; i2 < this.fV; ++i2) {
                if (!(this.fU.get(i2).bb() + d2 > d3)) continue;
                this.fV = i2;
                break;
            }
        }
        return d3;
    }

    private void a(t<T> t2, long[] lArray) {
        double d2 = this.fT.a(lArray, t2.ae());
        if (this.fV < this.fU.size()) {
            this.fU.get(this.fV).a(t2, d2);
        } else {
            v<T> v2 = new v<T>(t2, d2);
            this.fU.add(v2);
        }
        ++this.fV;
    }

    private void co() {
        this.fV = 0;
        for (int i2 = 0; i2 < this.fU.size(); ++i2) {
            this.fU.get(i2).clear();
        }
    }

    private void cp() {
        this.fU.sort(v.aq);
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.cn();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.cm();
    }
}

