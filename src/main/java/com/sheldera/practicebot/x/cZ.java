/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cG;
import com.sheldera.practicebot.x.db;
import com.sheldera.practicebot.x.dh;
import com.sheldera.practicebot.x.dj;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

public class cZ<T>
implements af<T> {
    private static final db lH = new db(null);
    private final int lI;
    private dh<T> lo;
    private k fT;
    private long[] gn;
    private final ArrayList<v<T>> lJ = new ArrayList();
    private final ArrayList<v<Object>> lK = new ArrayList();
    private final PriorityQueue<v<Object>> lL = new PriorityQueue(lH);
    private final PriorityQueue<v<Object>> lM = new PriorityQueue(lH);
    private final dj lN = new dj();
    private Iterator<v<T>> jC;
    private static final double lO = 0.999999999;

    public cZ(dh<T> dh2) {
        this.lI = dh2.bn();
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
        this.lL.clear();
        this.lM.clear();
        this.lJ.clear();
        if (n2 <= 0 || this.lo.size() == 0) {
            this.jC = Collections.emptyIterator();
            return this;
        }
        v<Object> v2 = this.b(new long[this.lI], this.lo.dT(), 0.0);
        this.lM.add(v2);
        this.bu(n2);
        this.jC = this.lJ.iterator();
        return this;
    }

    private void bz(int n2) {
        while (!this.lL.isEmpty() && (this.lM.isEmpty() || this.lL.peek().bb() <= this.lM.peek().bb())) {
            v<Object> v2 = this.lL.poll();
            v2.b(this.b(v2));
            this.lM.add(v2);
        }
    }

    private void bu(int n2) {
        while (!this.lM.isEmpty() || !this.lL.isEmpty()) {
            this.bz(n2);
            v<Object> v2 = this.lM.poll();
            Object t2 = v2.ag();
            if (!(t2 instanceof cF)) {
                this.lJ.add(v2);
                if (this.lJ.size() < n2) continue;
                return;
            }
            cF cF2 = (cF)t2;
            this.lN.c(cF2.dE());
            if (cF2.bG() > 4) {
                double d2 = this.lM.isEmpty() ? Double.POSITIVE_INFINITY : this.lM.peek().bb();
                double[] dArray = new double[this.lI];
                this.fT.a(this.gn, v2.ae(), cF2.bM() + 1, dArray);
                long l2 = v2.bb() <= 0.0 ? aq.a(this.gn, cF2.bM()) : this.e(cF2, v2.ae());
                while (this.lN.dX()) {
                    cG cG2 = this.lN.dY();
                    double d3 = this.a(cG2, l2, dArray);
                    if (d3 <= d2) {
                        v<Object> v3 = this.c(cG2);
                        this.lM.add(v3);
                        d2 = d2 < v3.bb() ? d2 : v3.bb();
                        continue;
                    }
                    this.lL.add(this.b(cG2.af(), cG2.ag(), d3));
                }
            } else {
                while (this.lN.dX()) {
                    cG cG3 = this.lN.dY();
                    v<Object> v4 = this.c(cG3);
                    this.lM.add(v4);
                }
            }
            this.lK.add(v2);
        }
    }

    private double b(v<Object> v2) {
        double d2;
        if (v2.ag() instanceof cF) {
            cF cF2 = (cF)v2.ag();
            d2 = this.n(v2.ae(), cF2.bM() + 1);
        } else {
            d2 = this.fT.a(this.gn, v2.ae());
        }
        return d2;
    }

    private v<Object> c(cG cG2) {
        double d2;
        if (cG2.ag() instanceof cF) {
            cF cF2 = (cF)cG2.ag();
            d2 = this.n(cG2.af(), cF2.bM() + 1);
        } else {
            d2 = this.fT.a(this.gn, cG2.af());
        }
        return this.b(cG2.af(), cG2.ag(), d2);
    }

    private v<Object> b(long[] lArray, Object object, double d2) {
        if (this.lK.isEmpty()) {
            return new v<Object>(lArray, object, d2);
        }
        v<Object> v2 = this.lK.remove(this.lK.size() - 1);
        v2.h(lArray);
        v2.a(object, d2);
        return v2;
    }

    private double a(cG cG2, long l2, double[] dArray) {
        int n2 = Long.bitCount(l2 ^ cG2.an());
        return n2 == 0 ? 0.0 : dArray[n2 - 1] * 0.999999999;
    }

    private long e(cF cF2, long[] lArray) {
        long[] lArray2 = this.gn;
        long l2 = 0L;
        long l3 = -1L << cF2.bM() + 1;
        long l4 = 1L << cF2.bM();
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            l2 <<= 1;
            long l5 = lArray[i2] & l3 | l4;
            l2 |= lArray2[i2] >= l5 ? 1L : 0L;
        }
        return l2;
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

