/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.aj;
import com.sheldera.practicebot.x.ak;
import com.sheldera.practicebot.x.am;
import com.sheldera.practicebot.x.f0;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.v;

public class an<T>
extends am<T> {
    private final long[] by;
    private final af<T> bz;
    private final aj<T> c0;
    private final int c1;

    protected an(af<T> af2, int n2, f0 f02) {
        super(af2, n2, f02);
        this.c1 = n2;
        this.bz = af2;
        this.by = new long[n2];
        this.c0 = new aj<Object>(new double[n2], null, Double.NaN);
    }

    public aj<T> d1() {
        double[] dArray = new double[this.c1];
        v v2 = (v)this.bz.bi();
        this.bv.a(v2.ae(), dArray);
        return new aj(dArray, v2.ag(), v2.bb());
    }

    public aj<T> e0() {
        v v2 = (v)this.bz.bi();
        this.bv.a(v2.ae(), this.c0.bc());
        this.c0.a(v2.ag(), v2.bb());
        return this.c0;
    }

    public an<T> b(int n2, k k2, double ... dArray) {
        this.bv.a(dArray, this.by);
        this.bz.a(n2, k2, this.by);
        return this;
    }

    @Override
    public /* synthetic */ ak c1() {
        return this.e0();
    }

    @Override
    public /* synthetic */ ak c0() {
        return this.d1();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.e0();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.d1();
    }
}

