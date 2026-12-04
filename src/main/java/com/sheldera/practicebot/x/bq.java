/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.bn;
import com.sheldera.practicebot.x.bo;
import com.sheldera.practicebot.x.bp;
import com.sheldera.practicebot.x.h1;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.v;
import java.util.Arrays;

public class bq<T>
extends bp<T> {
    private final long[] aS;
    private final af<T> aT;
    private final double[] aU;
    private final double[] aV;
    private final int aW;
    protected final h1 aX;
    private final bn<T> aY;

    protected bq(af<T> af2, int n2, h1 h12) {
        super(af2, n2, h12);
        this.aT = af2;
        this.aU = new double[n2];
        Arrays.fill(this.aU, Double.NEGATIVE_INFINITY);
        this.aV = new double[n2];
        Arrays.fill(this.aV, Double.POSITIVE_INFINITY);
        this.aS = new long[n2 * 2];
        this.aW = n2;
        this.aX = h12;
        this.aY = new bn<Object>(new double[n2], new double[n2], null, Double.NaN);
    }

    public bq<T> g(int n2, k k2, double[] dArray) {
        this.aX.a(dArray, dArray, this.aS);
        this.aT.a(n2, k2, this.aS);
        return this;
    }

    @Override
    public boolean hasNext() {
        return this.aO.hasNext();
    }

    @Override
    public T next() {
        return this.ak();
    }

    @Override
    public T ak() {
        return (T)this.aO.ak();
    }

    public bn<T> w1() {
        double[] dArray = new double[this.aW];
        double[] dArray2 = new double[this.aW];
        v v2 = (v)this.aT.bi();
        this.aX.a(v2.ae(), dArray, dArray2);
        return new bn(dArray, dArray2, v2.ag(), v2.bb());
    }

    public bn<T> x0() {
        v v2 = (v)this.aT.bi();
        this.aX.a(v2.ae(), this.aY.u1(), this.aY.v0());
        this.aY.b(v2.ag(), v2.bb());
        return this.aY;
    }

    @Override
    public void remove() {
        this.aO.remove();
    }

    @Override
    public /* synthetic */ bo w0() {
        return this.x0();
    }

    @Override
    public /* synthetic */ bo v1() {
        return this.w1();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.x0();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.w1();
    }
}

