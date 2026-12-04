/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.ec;
import com.sheldera.practicebot.x.ee;
import com.sheldera.practicebot.x.em;
import com.sheldera.practicebot.x.es;
import com.sheldera.practicebot.x.et;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.v;
import com.sheldera.practicebot.x.wJ;
import com.sheldera.practicebot.x.wK;
import com.sheldera.practicebot.x.z;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class eq<T>
implements af<T> {
    private final int pI;
    private int fS;
    private es<T> pw;
    private k fT;
    private final ArrayList<v<T>> pJ = new ArrayList();
    private int fV = 0;
    private int db = -1;
    private final long[] pK;
    private final long[] pL;
    private final em<T> pM;
    private final z pN;

    public eq(es<T> es2) {
        this.pI = es2.bn();
        this.pK = new long[this.pI];
        this.pL = new long[this.pI];
        this.pw = es2;
        this.pN = new z();
        this.pM = new em<T>(es2, this.pN);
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
        return this.pJ.get(this.db++);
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
        this.a(lArray, this.pw.fG(), lArray2);
    }

    private long[] a(long[] lArray, ec<T> ec2, long[] lArray2) {
        int n2;
        long l2;
        if (ec2.bL() > 0) {
            l2 = -1L << ec2.bL() ^ 0xFFFFFFFFFFFFFFFFL;
            int n3 = ec2.bM() + 1;
            l2 = n3 == 64 ? 0L : l2 << n3;
            for (n2 = 0; n2 < lArray.length; ++n2) {
                if (((lArray[n2] ^ ec2.t0(n2)) & l2) == 0L) continue;
                return this.a(lArray2, lArray, ec2);
            }
        }
        l2 = aq.a(lArray, ec2.bM());
        if (ec2.fa()) {
            et<T> et2 = ec2.t(l2);
            if (et2 == null) {
                return this.a(lArray2, lArray, ec2);
            }
            if (et2.oy != null) {
                return this.a(lArray, et2.oy, lArray2);
            }
            if (this.fS > 1 && this.fT.a(lArray, et2.ae()) == 0.0) {
                wJ<et<T>> wJ2 = ec2.fg().Sg();
                wK<et<T>> wK2 = wJ2.Si();
                while (wJ2.hasNext() && wK2.ao() == l2) {
                    wK2 = wJ2.Si();
                }
                et2 = wK2.value();
                if (et2.oy != null) {
                    return this.a(lArray, et2.oy, lArray2);
                }
            }
            long[] lArray3 = et2.ae();
            System.arraycopy(lArray3, 0, lArray2, 0, lArray3.length);
            return lArray2;
        }
        ec<T> ec3 = ec2.i(l2, this.pI);
        if (ec3 != null) {
            return this.a(lArray, ec3, lArray2);
        }
        n2 = ec2.m(l2, this.pI);
        if (n2 >= 0 && this.fS == 1) {
            System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
            ec2.i(l2, lArray2);
            return lArray2;
        }
        return this.a(lArray2, lArray, ec2);
    }

    private long[] a(long[] lArray, long[] lArray2, ec<T> ec2) {
        long l2 = -1L << ec2.bM() + 1;
        for (int i2 = 0; i2 < this.pI; ++i2) {
            lArray[i2] = lArray2[i2] & l2;
        }
        ee ee2 = new ee(this.pI, lArray);
        ee2.b(ec2, null);
        while (ee2.ft()) {
            if (ee2.cG()) {
                ee2.b(ee2.fr(), null);
                continue;
            }
            t t2 = ee2.fu();
            if (this.fS > 1 && this.fT.a(lArray2, t2.ae()) == 0.0) continue;
            System.arraycopy(t2.ae(), 0, lArray, 0, lArray2.length);
            return lArray;
        }
        throw new IllegalStateException();
    }

    private void l(long[] lArray, int n2) {
        if (n2 == 1 && this.pw.c(lArray)) {
            this.a(new t<T>(lArray, this.pw.d(lArray)), lArray);
            return;
        }
        if (this.pw.size() <= n2) {
            ad<T> ad2 = this.pw.bm();
            while (ad2.hasNext()) {
                t t2 = ad2.bh();
                this.a(t2, lArray);
            }
            this.cp();
            return;
        }
        long[] lArray2 = new long[this.pI];
        this.t(lArray, lArray2);
        double d2 = this.fT.a(lArray, lArray2);
        while (!this.e(d2, n2, lArray)) {
            d2 *= 10.0;
        }
    }

    private final boolean e(double d2, int n2, long[] lArray) {
        double d3 = (double)this.pI * d2 / 2.251799813685248E15;
        int n3 = 10;
        this.co();
        this.pN.a(lArray, this.fT, d2);
        this.fT.a(d2, lArray, this.pK, this.pL);
        this.pM.ah(this.pK, this.pL);
        while (this.pM.hasNext() && this.fV < n2) {
            t<T> t2 = this.pM.bh();
            this.a(t2, lArray);
        }
        this.cp();
        if (this.fV < n2) {
            return false;
        }
        if (!this.pM.hasNext()) {
            return true;
        }
        d2 = this.pJ.get(n2 - 1).bb();
        this.pN.a(lArray, this.fT, d2);
        this.fT.a(d2, lArray, this.pK, this.pL);
        int n4 = 0;
        while (this.pM.hasNext()) {
            t<T> t3 = this.pM.bh();
            this.a(t3, lArray);
            if (++n4 % 10 != 0) continue;
            d2 = this.a(n2, d3, d2);
            this.pN.a(lArray, this.fT, d2);
            this.fT.a(d2, lArray, this.pK, this.pL);
        }
        this.a(n2, d3, d2);
        return true;
    }

    private double a(int n2, double d2, double d3) {
        this.cp();
        double d4 = this.pJ.get(n2 - 1).bb();
        if (d4 < d3 + d2) {
            d3 = d4;
            for (int i2 = n2; i2 < this.fV; ++i2) {
                if (!(this.pJ.get(i2).bb() + d2 > d3)) continue;
                this.fV = i2;
                break;
            }
        }
        return d3;
    }

    private void a(t<T> t2, long[] lArray) {
        double d2 = this.fT.a(lArray, t2.ae());
        if (this.fV < this.pJ.size()) {
            this.pJ.get(this.fV).a(t2, d2);
        } else {
            v<T> v2 = new v<T>(t2, d2);
            this.pJ.add(v2);
        }
        ++this.fV;
    }

    private void co() {
        this.fV = 0;
        for (int i2 = 0; i2 < this.pJ.size(); ++i2) {
            this.pJ.get(i2).b(Double.MAX_VALUE);
        }
    }

    private void cp() {
        this.pJ.sort(v.aq);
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

