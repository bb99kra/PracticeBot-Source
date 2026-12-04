/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.bU;
import com.sheldera.practicebot.x.ce;
import com.sheldera.practicebot.x.cs;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.v;
import com.sheldera.practicebot.x.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;

public class ck<T>
implements af<T> {
    private final int jG;
    private int fS;
    private cs<T> jn;
    private k fT;
    private final ArrayList<v<T>> jH = new ArrayList();
    private int fV = 0;
    private int db = -1;
    private final long[] jI;
    private final long[] jJ;
    private final ce<T> jK;
    private final z jL;

    public ck(cs<T> cs2) {
        this.jG = cs2.bn();
        this.jI = new long[this.jG];
        this.jJ = new long[this.jG];
        this.jn = cs2;
        this.jL = new z();
        this.jK = new ce<T>(cs2, this.jL);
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
        return this.jH.get(this.db++);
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
        this.a(lArray, this.jn.du(), lArray2);
    }

    private long[] a(long[] lArray, bT bT2, long[] lArray2) {
        Object object = bT2.a(lArray, true, null, null, null, this.jn);
        if (object == null) {
            return this.a(lArray2, lArray, bT2);
        }
        if (object instanceof bT) {
            return this.a(lArray, (bT)object, lArray2);
        }
        if (this.fS == 1) {
            System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
            return lArray2;
        }
        return this.a(lArray2, lArray, bT2);
    }

    private long[] a(long[] lArray, long[] lArray2, bT bT2) {
        long l2 = -1L << bT2.bM() + 1;
        for (int i2 = 0; i2 < this.jG; ++i2) {
            lArray[i2] = lArray2[i2] & l2;
        }
        bU<Object> bU2 = new bU<Object>(this.jG, lArray);
        t<Object> t2 = new t<Object>(lArray, null);
        bU2.b(bT2, null);
        while (bU2.i(t2)) {
            if (t2.ba()) {
                bU2.b((bT)t2.az(), null);
                continue;
            }
            if (this.fS > 1 && Arrays.equals(lArray2, t2.ae())) continue;
            return lArray;
        }
        throw new IllegalStateException();
    }

    private void l(long[] lArray, int n2) {
        if (n2 == 1 && this.jn.c(lArray)) {
            this.a(new t<T>(lArray, this.jn.d(lArray)), lArray);
            return;
        }
        if (this.jn.size() <= n2) {
            ad<T> ad2 = this.jn.bm();
            while (ad2.hasNext()) {
                t t2 = ad2.bh();
                this.a(t2, lArray);
            }
            this.cp();
            return;
        }
        long[] lArray2 = new long[this.jG];
        this.t(lArray, lArray2);
        double d2 = this.fT.a(lArray, lArray2);
        while (!this.c(d2, n2, lArray)) {
            d2 *= 10.0;
        }
    }

    private final boolean c(double d2, int n2, long[] lArray) {
        double d3 = (double)this.jG * d2 / 2.251799813685248E15;
        int n3 = 10;
        this.co();
        this.jL.a(lArray, this.fT, d2);
        this.fT.a(d2, lArray, this.jI, this.jJ);
        this.jK.v(this.jI, this.jJ);
        while (this.jK.hasNext() && this.fV < n2) {
            t<T> t2 = this.jK.bh();
            this.a(t2, lArray);
        }
        this.cp();
        if (this.fV < n2) {
            return false;
        }
        if (!this.jK.hasNext()) {
            return true;
        }
        d2 = this.jH.get(n2 - 1).bb();
        this.jL.a(lArray, this.fT, d2);
        this.fT.a(d2, lArray, this.jI, this.jJ);
        this.jK.cj();
        int n4 = 0;
        while (this.jK.hasNext()) {
            t<T> t3 = this.jK.bh();
            this.a(t3, lArray);
            if (++n4 % 10 != 0) continue;
            d2 = this.a(n2, d3, d2);
            this.jL.a(lArray, this.fT, d2);
            this.fT.a(d2, lArray, this.jI, this.jJ);
            this.jK.cj();
        }
        this.a(n2, d3, d2);
        return true;
    }

    private double a(int n2, double d2, double d3) {
        this.cp();
        double d4 = this.jH.get(n2 - 1).bb();
        if (d4 < d3 + d2) {
            d3 = d4;
            for (int i2 = n2; i2 < this.fV; ++i2) {
                if (!(this.jH.get(i2).bb() + d2 > d3)) continue;
                this.fV = i2;
                break;
            }
        }
        return d3;
    }

    private void a(t<T> t2, long[] lArray) {
        double d2 = this.fT.a(lArray, t2.ae());
        if (this.fV < this.jH.size()) {
            this.jH.get(this.fV).a(t2, d2);
        } else {
            v<T> v2 = new v<T>(t2, d2);
            this.jH.add(v2);
        }
        ++this.fV;
    }

    private void co() {
        this.fV = 0;
        for (int i2 = 0; i2 < this.jH.size(); ++i2) {
            this.jH.get(i2).clear();
        }
    }

    private void cp() {
        this.jH.sort(v.aq);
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

