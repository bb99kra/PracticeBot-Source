/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.ar;
import com.sheldera.practicebot.x.dN;
import com.sheldera.practicebot.x.dT;
import com.sheldera.practicebot.x.dV;
import com.sheldera.practicebot.x.dq;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.ds;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

public class dL<T>
implements af<T> {
    private static final dN np = new dN(null);
    private final int nq;
    private dT<T> mW;
    private k fT;
    private long[] gn;
    private final ArrayList<v<T>> nr = new ArrayList();
    private final ArrayList<v<Object>> ns = new ArrayList();
    private final PriorityQueue<v<Object>> nt = new PriorityQueue(np);
    private final PriorityQueue<v<Object>> nu = new PriorityQueue(np);
    private final dV nv = new dV();
    private Iterator<v<T>> jC;
    private final long[] nw;
    private static final double nx = 0.999999999;

    public dL(dT<T> dT2) {
        this.nq = dT2.bn();
        this.mW = dT2;
        this.nw = dq.m1(this.nq);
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
        this.nt.clear();
        this.nu.clear();
        this.nr.clear();
        if (n2 <= 0 || this.mW.size() == 0) {
            this.jC = Collections.emptyIterator();
            return this;
        }
        v<Object> v2 = this.b(new long[this.nq], this.mW.eG(), 0.0);
        this.nu.add(v2);
        this.bu(n2);
        this.jC = this.nr.iterator();
        return this;
    }

    private void bz(int n2) {
        while (!this.nt.isEmpty() && (this.nu.isEmpty() || this.nt.peek().bb() <= this.nu.peek().bb())) {
            v<Object> v2 = this.nt.poll();
            v2.b(this.b(v2));
            this.nu.add(v2);
        }
    }

    private void bu(int n2) {
        while (!this.nu.isEmpty() || !this.nt.isEmpty()) {
            this.bz(n2);
            v<Object> v2 = this.nu.poll();
            Object t2 = v2.ag();
            if (!(t2 instanceof dr)) {
                this.nr.add(v2);
                if (this.nr.size() < n2) continue;
                return;
            }
            dr dr2 = (dr)t2;
            this.nv.b(dr2.et());
            if (dr2.bG() > 4) {
                double d2 = this.nu.isEmpty() ? Double.POSITIVE_INFINITY : this.nu.peek().bb();
                double[] dArray = new double[this.nq];
                this.fT.a(this.gn, v2.ae(), dr2.bM() + 1, dArray);
                if (v2.bb() <= 0.0) {
                    ar.a(this.gn, dr2.bM(), this.nw);
                } else {
                    this.a(dr2, v2.ae(), this.nw);
                }
                while (this.nv.dX()) {
                    ds ds2 = this.nv.eI();
                    double d3 = this.a(ds2, this.nw, dArray);
                    if (d3 <= d2) {
                        v<Object> v3 = this.c(ds2);
                        this.nu.add(v3);
                        d2 = d2 < v3.bb() ? d2 : v3.bb();
                        continue;
                    }
                    this.nt.add(this.b(ds2.af(), ds2.ag(), d3));
                }
            } else {
                while (this.nv.dX()) {
                    ds ds3 = this.nv.eI();
                    v<Object> v4 = this.c(ds3);
                    this.nu.add(v4);
                }
            }
            this.ns.add(v2);
        }
    }

    private double b(v<Object> v2) {
        double d2;
        if (v2.ag() instanceof dr) {
            dr dr2 = (dr)v2.ag();
            d2 = this.n(v2.ae(), dr2.bM() + 1);
        } else {
            d2 = this.fT.a(this.gn, v2.ae());
        }
        return d2;
    }

    private v<Object> c(ds ds2) {
        double d2;
        if (ds2.ag() instanceof dr) {
            dr dr2 = (dr)ds2.ag();
            d2 = this.n(ds2.af(), dr2.bM() + 1);
        } else {
            d2 = this.fT.a(this.gn, ds2.af());
        }
        return this.b(ds2.af(), ds2.ag(), d2);
    }

    private v<Object> b(long[] lArray, Object object, double d2) {
        if (this.ns.isEmpty()) {
            return new v<Object>(lArray, object, d2);
        }
        v<Object> v2 = this.ns.remove(this.ns.size() - 1);
        v2.h(lArray);
        v2.a(object, d2);
        return v2;
    }

    private double a(ds ds2, long[] lArray, double[] dArray) {
        int n2 = dq.z(lArray, ds2.ae());
        return n2 == 0 ? 0.0 : dArray[n2 - 1] * 0.999999999;
    }

    private void a(dr dr2, long[] lArray, long[] lArray2) {
        long[] lArray3 = this.gn;
        long l2 = -1L << dr2.bM() + 1;
        long l3 = 1L << dr2.bM();
        int n2 = dq.l1(this.nq);
        int n3 = 0;
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            long l4 = 0L;
            for (int i3 = 0; i3 < n2; ++i3) {
                l4 <<= 1;
                long l5 = lArray[n3] & l2 | l3;
                l4 |= lArray3[n3] > l5 ? 1L : 0L;
                ++n3;
            }
            lArray2[i2] = l4;
            n2 = 64;
        }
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

