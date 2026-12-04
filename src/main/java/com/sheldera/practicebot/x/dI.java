/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.dK;
import com.sheldera.practicebot.x.dT;
import com.sheldera.practicebot.x.dV;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.ds;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

public class dI<T>
implements af<T> {
    private static final dK nj = new dK(null);
    private final int nk;
    private dT<T> mW;
    private k fT;
    private long[] gn;
    private final ArrayList<v<T>> nl = new ArrayList();
    private final ArrayList<v<Object>> nm = new ArrayList();
    private final PriorityQueue<v<Object>> nn = new PriorityQueue(nj);
    private final dV no = new dV();
    private Iterator<v<T>> jC;

    public dI(dT<T> dT2) {
        this.nk = dT2.bn();
        this.mW = dT2;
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
        this.nn.clear();
        this.nl.clear();
        if (n2 <= 0 || this.mW.size() == 0) {
            this.jC = Collections.emptyIterator();
            return this;
        }
        v<Object> v2 = this.b(new long[this.nk], this.mW.eG(), 0.0);
        this.nn.add(v2);
        this.bu(n2);
        this.jC = this.nl.iterator();
        return this;
    }

    private void bu(int n2) {
        while (!this.nn.isEmpty()) {
            v<Object> v2 = this.nn.poll();
            Object t2 = v2.ag();
            if (!(t2 instanceof dr)) {
                this.nl.add(v2);
                if (this.nl.size() < n2) continue;
                return;
            }
            dr dr2 = (dr)t2;
            this.no.b(dr2.et());
            while (this.no.dX()) {
                ds ds2 = this.no.eI();
                if (ds2.ag() instanceof dr) {
                    dr dr3 = (dr)ds2.ag();
                    double d2 = this.n(ds2.af(), dr3.bM() + 1);
                    this.nn.add(this.b(ds2.af(), ds2.ag(), d2));
                    continue;
                }
                double d3 = this.fT.a(this.gn, ds2.af());
                this.nn.add(this.b(ds2.af(), ds2.ag(), d3));
            }
            this.nm.add(v2);
        }
    }

    private v<Object> b(long[] lArray, Object object, double d2) {
        if (this.nm.isEmpty()) {
            return new v<Object>(lArray, object, d2);
        }
        v<Object> v2 = this.nm.remove(this.nm.size() - 1);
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

