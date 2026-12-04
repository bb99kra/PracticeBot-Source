/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.bV;
import com.sheldera.practicebot.x.ci;
import com.sheldera.practicebot.x.cj;
import com.sheldera.practicebot.x.cs;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

public class cg<T>
implements af<T> {
    private static final cj jw = new cj(null);
    private final int jx;
    private cs<T> jn;
    private k fT;
    private long[] gn;
    private final ArrayList<v<T>> jy = new ArrayList();
    private final ArrayList<v<T>> jz = new ArrayList();
    private final PriorityQueue<v<T>> jA = new PriorityQueue(jw);
    private final bV<T> jB;
    private Iterator<v<T>> jC;
    private final ci<T> jD;

    public cg(cs<T> cs2) {
        this.jx = cs2.bn();
        this.jn = cs2;
        this.jD = new ci<T>(this.jx, this.jz);
        this.jB = new bV(this.jx);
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
        return this.jC.next();
    }

    public v<T> cn() {
        return this.jC.next();
    }

    @Override
    public boolean hasNext() {
        return this.jC.hasNext();
    }

    @Override
    public T next() {
        return this.ak();
    }

    @Override
    public af<T> a(int n2, k k2, long ... lArray) {
        this.fT = k2 == null ? this.fT : k2;
        this.gn = lArray;
        this.jA.clear();
        this.jy.clear();
        if (n2 <= 0 || this.jn.size() == 0) {
            this.jC = Collections.emptyIterator();
            return this;
        }
        v<Object> v2 = cg.a(this.jz, new long[this.jx], null, 0.0);
        v2.i(this.jn.du());
        this.jA.add(v2);
        this.bu(n2);
        this.jC = this.jy.iterator();
        return this;
    }

    private void bu(int n2) {
        while (!this.jA.isEmpty()) {
            v<T> v2 = this.jA.poll();
            if (!v2.ba()) {
                this.jy.add(v2);
                if (this.jy.size() < n2) continue;
                return;
            }
            bT bT2 = (bT)v2.az();
            this.jD.clear();
            this.jB.b(bT2, this.jD, v2.ae());
            for (int i2 = 0; i2 < this.jD.size(); ++i2) {
                v<T> v3 = this.jD.bb(i2);
                if (v3.ba()) {
                    bT bT3 = (bT)v3.az();
                    double d2 = this.n(v3.ae(), bT3.bM() + 1);
                    v3.b(d2);
                } else {
                    double d3 = this.fT.a(this.gn, v3.ae());
                    v3.b(d3);
                }
                this.jA.add(v3);
            }
            this.jz.add(v2);
        }
    }

    private static <T> v<T> a(ArrayList<v<T>> arrayList, long[] lArray, T t2, double d2) {
        if (arrayList.isEmpty()) {
            return new v<T>(lArray, t2, d2);
        }
        v<T> v2 = arrayList.remove(arrayList.size() - 1);
        v2.h(lArray);
        v2.a(t2, d2);
        return v2;
    }

    private double n(long[] lArray, int n2) {
        long l2 = -1L << n2;
        long l3 = l2 ^ 0xFFFFFFFFFFFFFFFFL;
        long[] lArray2 = new long[lArray.length];
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            long l4 = lArray[i2] & l2;
            long l5 = lArray[i2] | l3;
            lArray2[i2] = l4 > this.gn[i2] ? l4 : (l5 < this.gn[i2] ? l5 : this.gn[i2]);
        }
        return this.fT.a(this.gn, lArray2);
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.cn();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.cm();
    }

    static /* synthetic */ v b(ArrayList arrayList, long[] lArray, Object object, double d2) {
        return cg.a(arrayList, lArray, object, d2);
    }
}

