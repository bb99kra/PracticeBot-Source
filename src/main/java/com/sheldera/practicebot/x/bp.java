/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.bo;
import com.sheldera.practicebot.x.h1;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.z0;

public class bp<T>
implements z0<T, bo<T>> {
    protected final z0<T, ? extends t<T>> aO;
    private final int aP;
    protected final h1 aQ;
    private final bo<T> aR;

    protected bp(z0<T, ? extends t<T>> z02, int n2, h1 h12) {
        this.aO = z02;
        this.aP = n2;
        this.aQ = h12;
        this.aR = new bo<Object>(new double[n2], new double[n2], null);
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
        return this.aO.ak();
    }

    public bo<T> v1() {
        double[] dArray = new double[this.aP];
        double[] dArray2 = new double[this.aP];
        t<T> t2 = this.aO.bi();
        this.aQ.a(t2.ae(), dArray, dArray2);
        return new bo<T>(dArray, dArray2, t2.ag());
    }

    public bo<T> w0() {
        t<T> t2 = this.aO.bi();
        this.aQ.a(t2.ae(), bo.f(this.aR), bo.g(this.aR));
        this.aR.c(t2.ag());
        return this.aR;
    }

    @Override
    public void remove() {
        this.aO.remove();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.w0();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.v1();
    }
}

