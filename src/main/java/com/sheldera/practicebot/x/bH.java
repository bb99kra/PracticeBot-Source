/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aY;
import com.sheldera.practicebot.x.aZ;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.bI;
import com.sheldera.practicebot.x.bJ;
import com.sheldera.practicebot.x.bR;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.v;
import com.sheldera.practicebot.x.w1;
import com.sheldera.practicebot.x.y;
import java.util.NoSuchElementException;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class bH<T>
implements af<T> {
    private final bR<T> hY;
    private final y hZ = new bI(this);
    private final aZ<T> ia;
    private final t<T> ib;
    w1<bJ> ic;
    w1<v<T>> ie;
    double if = Double.POSITIVE_INFINITY;
    private k ig;
    private v<T> ih;
    private v<T> ii;
    private boolean fI = false;
    private int ij;
    private long[] gn;
    private double ik;

    bH(bR<T> bR2, int n2, long[] lArray, k k2) {
        this.ig = k2;
        this.hY = bR2;
        int n3 = bR2.bn();
        this.ic = w1.a((T bJ2, T bJ3) -> bJ2.ar < bJ3.ar, () -> new bJ(-1.0, null, new long[n3]));
        this.ie = w1.a((T v2, T v3) -> v2.bb() < v3.bb(), () -> new v<Object>(new long[n3], null, -1.0));
        this.ia = new aZ(n3, new long[n3]);
        this.ih = new v<Object>(new long[n3], null, 0.0);
        this.ii = new v<Object>(new long[n3], null, 0.0);
        this.ib = new t<Object>(new long[n3], null);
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
        aY aY2 = this.hY.dd();
        if (n2 <= 0 || aY2 == null) {
            this.fI = true;
            return this;
        }
        this.ic.clear();
        this.ie.clear();
        this.ic.n(this.a(0.0, aY2, new long[this.hY.bn()]));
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
            object = ((bJ)object2).hF;
            double d2 = ((bJ)object2).ar;
            if (d2 > this.if && this.ie.size() >= this.ij) continue;
            this.ia.b((aY)object, this.hZ);
            this.ia.t(((bJ)object2).im);
            while (this.ia.i(this.ib)) {
                if (this.ib.ba()) {
                    aY aY2 = (aY)this.ib.az();
                    double d3 = this.n(this.ia.cR(), aY2.bM() + 1);
                    if (!(d3 <= this.if)) continue;
                    this.ic.n(this.a(d3, aY2, this.ia.cR()));
                    continue;
                }
                double d4 = this.ig.a(this.gn, this.ib.ae());
                if (!(d4 <= this.if)) continue;
                this.ie.n(this.b(this.ib.ae(), this.ib.ag(), d4));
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

    private bJ a(double d2, aY aY2, long[] lArray) {
        bJ bJ2 = this.ic.X();
        bJ2.hF = aY2;
        System.arraycopy(lArray, 0, bJ2.im, 0, bJ2.im.length);
        bJ2.ar = d2;
        return bJ2;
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

