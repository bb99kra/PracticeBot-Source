/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.dE;
import com.sheldera.practicebot.x.dF;
import com.sheldera.practicebot.x.dT;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.dv;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.v;
import com.sheldera.practicebot.x.w1;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class dD<T>
implements af<T> {
    private final dT<T> mZ;
    private final y na = new dE(this);
    private final dv<T> nb;
    private final t<T> nc;
    w1<dF> ic = w1.a((T dF2, T dF3) -> dF2.ar < dF3.ar, () -> new dF(null));
    w1<v<T>> ie;
    double if = Double.POSITIVE_INFINITY;
    private k ig;
    private v<T> ih;
    private v<T> ii;
    private boolean fI = false;
    private int ij;
    private long[] gn;
    private double ik;

    dD(dT<T> dT2, int n2, long[] lArray, k k2) {
        this.ig = k2;
        this.mZ = dT2;
        this.ie = w1.a((T v2, T v3) -> v2.bb() < v3.bb(), () -> new v<Object>(new long[dT2.bn()], null, 0.0));
        this.nb = new dv();
        this.ih = new v<Object>(new long[dT2.bn()], null, 0.0);
        this.ii = new v<Object>(new long[dT2.bn()], null, 0.0);
        this.nc = new t<Object>(new long[dT2.bn()], null);
        this.a(n2, k2, lArray);
    }

    @Override
    public af<T> a(int n2, k k2, long ... lArray) {
        this.gn = lArray;
        this.ig = k2 == null ? this.ig : k2;
        this.ik = Double.MAX_VALUE;
        this.ij = n2;
        this.if = Double.POSITIVE_INFINITY;
        this.fI = false;
        dr dr2 = this.mZ.eG();
        if (n2 <= 0 || dr2 == null) {
            this.fI = true;
            return this;
        }
        this.ic.clear();
        this.ie.clear();
        this.ic.n(this.a(0.0, dr2));
        this.cg();
        return this;
    }

    @Override
    public long[] ai() {
        return (long[])this.cn().ae().clone();
    }

    @Override
    public T ak() {
        return this.cn().ag();
    }

    public v<T> cm() {
        return new v<T>(this.cn());
    }

    public v<T> cn() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        v<T> v2 = this.ii;
        this.cg();
        return v2;
    }

    @Override
    public boolean hasNext() {
        return !this.fI;
    }

    @Override
    public T next() {
        return this.ak();
    }

    public double cZ() {
        return this.ik;
    }

    private void cg() {
        while (!(this.ij <= 0 || this.ic.isEmpty() && this.ie.isEmpty())) {
            Object object;
            Object object2;
            boolean bl2;
            boolean bl3 = bl2 = !this.ie.isEmpty();
            if (bl2 && !this.ic.isEmpty()) {
                boolean bl4 = bl2 = this.ie.V().bb() <= this.ic.V().ar;
            }
            if (bl2) {
                object2 = this.ie.V();
                this.ie.T();
                --this.ij;
                object = this.ih;
                this.ih = this.ii;
                this.ii = object;
                this.ii.a(((t)object2).ae(), ((t)object2).ag(), ((v)object2).bb());
                this.ik = ((v)object2).bb();
                return;
            }
            object2 = this.ic.V();
            this.ic.T();
            object = ((dF)object2).mR;
            double d2 = ((dF)object2).ar;
            if (d2 > this.if && this.ie.size() >= this.ij) continue;
            this.nb.a((dr)object, this.na);
            while (this.nb.i(this.nc)) {
                if (this.nc.ba()) {
                    dr dr2 = (dr)this.nc.az();
                    double d3 = this.n(this.nc.ae(), dr2.bM() + 1);
                    if (!(d3 <= this.if)) continue;
                    this.ic.n(this.a(d3, dr2));
                    continue;
                }
                double d4 = this.ig.a(this.gn, this.nc.ae());
                if (!(d4 <= this.if)) continue;
                this.ie.n(this.b(this.nc.ae(), this.nc.ag(), d4));
                if (this.ie.size() < this.ij) continue;
                if (this.ie.size() > this.ij) {
                    this.ie.Z();
                }
                double d5 = this.ie.aA().bb();
                this.if = Math.min(this.if, d5);
            }
        }
        this.fI = true;
        this.ik = Double.MAX_VALUE;
    }

    private double n(long[] lArray, int n2) {
        long l2 = -1L << n2;
        long l3 = l2 ^ 0xFFFFFFFFFFFFFFFFL;
        long[] lArray2 = new long[lArray.length];
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            long l4 = lArray[i2] & l2;
            long l5 = lArray[i2] | l3;
            lArray2[i2] = l4 > this.gn[i2] ? l4 : Math.min(l5, this.gn[i2]);
        }
        return this.ig.a(this.gn, lArray2);
    }

    private v<T> b(long[] lArray, T t2, double d2) {
        v<T> v2 = this.ie.X();
        v2.a(lArray, t2, d2);
        return v2;
    }

    private dF a(double d2, dr dr2) {
        dF dF2 = this.ic.X();
        dF2.mR = dr2;
        dF2.ar = d2;
        return dF2;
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

