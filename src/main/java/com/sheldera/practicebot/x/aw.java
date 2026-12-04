/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.au;
import com.sheldera.practicebot.x.f0;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.z0;

public class aw<T>
implements z0<T, au<T>> {
    private final z0<T, ? extends t<T>> o1;
    protected final f0 p0;
    protected final int p1;
    private final au<T> q0;

    protected aw(z0<T, ? extends t<T>> z02, int n2, f0 f02) {
        this.o1 = z02;
        this.p0 = f02;
        this.p1 = n2;
        this.q0 = new au<Object>(new double[n2], -1L, null);
    }

    @Override
    public boolean hasNext() {
        return this.o1.hasNext();
    }

    @Override
    public T next() {
        return this.ak();
    }

    public au<T> h0() {
        double[] dArray = new double[this.p1];
        t<T> t2 = this.o1.bi();
        this.p0.a(t2.ae(), dArray);
        return new au<T>(dArray, t2.ae()[this.p1], t2.ag());
    }

    public au<T> h1() {
        t<T> t2 = this.o1.bi();
        this.p0.a(t2.ae(), this.q0.bc());
        this.q0.c(t2.ag());
        return this.q0;
    }

    public double[] d0() {
        double[] dArray = new double[this.p1];
        this.p0.a(this.o1.bi().ae(), dArray);
        return dArray;
    }

    @Override
    public T ak() {
        return this.o1.ak();
    }

    @Override
    public void remove() {
        this.o1.remove();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.h1();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.h0();
    }
}

