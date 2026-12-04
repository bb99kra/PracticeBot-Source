/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cG;
import com.sheldera.practicebot.x.cY;
import com.sheldera.practicebot.x.dh;
import com.sheldera.practicebot.x.dj;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

public class cW<T>
implements af<T> {
    private static final cY lB = new cY(null);
    private final int lC;
    private dh<T> lo;
    private k fT;
    private long[] gn;
    private final ArrayList<v<T>> lD = new ArrayList();
    private final ArrayList<v<Object>> lE = new ArrayList();
    private final PriorityQueue<v<Object>> lF = new PriorityQueue(lB);
    private final dj lG = new dj();
    private Iterator<v<T>> jC;

    public cW(dh<T> dh2) {
        this.lC = dh2.bn();
        this.lo = dh2;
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
        this.lF.clear();
        this.lD.clear();
        if (n2 <= 0 || this.lo.size() == 0) {
            this.jC = Collections.emptyIterator();
            return this;
        }
        v<Object> v2 = this.b(new long[this.lC], this.lo.dT(), 0.0);
        this.lF.add(v2);
        this.bu(n2);
        this.jC = this.lD.iterator();
        return this;
    }

    private void bu(int n2) {
        while (!this.lF.isEmpty()) {
            v<Object> v2 = this.lF.poll();
            Object t2 = v2.ag();
            if (!(t2 instanceof cF)) {
                this.lD.add(v2);
                if (this.lD.size() < n2) continue;
                return;
            }
            cF cF2 = (cF)t2;
            this.lG.c(cF2.dE());
            while (this.lG.dX()) {
                cG cG2 = this.lG.dY();
                if (cG2.ag() instanceof cF) {
                    cF cF3 = (cF)cG2.ag();
                    double d2 = this.n(cG2.af(), cF3.bM() + 1);
                    this.lF.add(this.b(cG2.af(), cG2.ag(), d2));
                    continue;
                }
                double d3 = this.fT.a(this.gn, cG2.af());
                this.lF.add(this.b(cG2.af(), cG2.ag(), d3));
            }
            this.lE.add(v2);
        }
    }

    private v<Object> b(long[] lArray, Object object, double d2) {
        if (this.lE.isEmpty()) {
            return new v<Object>(lArray, object, d2);
        }
        v<Object> v2 = this.lE.remove(this.lE.size() - 1);
        v2.h(lArray);
        v2.a(object, d2);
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
}

