/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ak;
import com.sheldera.practicebot.x.f0;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.z0;

public class am<T>
implements z0<T, ak<T>> {
    private final z0<T, ? extends t<T>> bu;
    protected final f0 bv;
    private final int bw;
    private final ak<T> bx;

    protected am(z0<T, ? extends t<T>> z02, int n2, f0 f02) {
        this.bu = z02;
        this.bv = f02;
        this.bw = n2;
        this.bx = new ak<Object>(new double[n2], null);
    }

    @Override
    public boolean hasNext() {
        return this.bu.hasNext();
    }

    @Override
    public T next() {
        return this.ak();
    }

    public ak<T> c0() {
        double[] dArray = new double[this.bw];
        t<T> t2 = this.bu.bi();
        this.bv.a(t2.ae(), dArray);
        return new ak<T>(dArray, t2.ag());
    }

    public ak<T> c1() {
        t<T> t2 = this.bu.bi();
        this.bv.a(t2.ae(), this.bx.bc());
        this.bx.c(t2.ag());
        return this.bx;
    }

    public double[] d0() {
        double[] dArray = new double[this.bw];
        this.bv.a(this.bu.bi().ae(), dArray);
        return dArray;
    }

    @Override
    public T ak() {
        return this.bu.ak();
    }

    @Override
    public void remove() {
        this.bu.remove();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.c1();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.c0();
    }
}

