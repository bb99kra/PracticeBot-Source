/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.at;
import com.sheldera.practicebot.x.au;
import com.sheldera.practicebot.x.aw;
import com.sheldera.practicebot.x.f0;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.v;

public class ax<T>
extends aw<T> {
    private final long[] q1;
    private final af<T> r0;
    private final at<T> r1;
    private final int s0;

    protected ax(af<T> af2, int n2, f0 f02) {
        super(af2, n2, f02);
        this.s0 = n2;
        this.r0 = af2;
        this.q1 = new long[n2 + 1];
        this.r1 = new at<Object>(new double[n2], -1L, null, Double.NaN);
    }

    public at<T> i0() {
        double[] dArray = new double[this.s0];
        v v2 = (v)this.r0.bi();
        this.p0.a(v2.ae(), dArray);
        return new at(dArray, v2.ae()[this.s0], v2.ag(), v2.bb());
    }

    public at<T> i1() {
        v v2 = (v)this.r0.bi();
        this.p0.a(v2.ae(), this.r1.bc());
        this.r1.a(v2.ae()[this.s0], v2.ag(), v2.bb());
        return this.r1;
    }

    public ax<T> d(int n2, k k2, double ... dArray) {
        this.p0.a(dArray, this.q1);
        this.r0.a(n2, k2, this.q1);
        return this;
    }

    @Override
    public /* synthetic */ au h1() {
        return this.i1();
    }

    @Override
    public /* synthetic */ au h0() {
        return this.i0();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.i1();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.i0();
    }
}

