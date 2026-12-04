/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ae;
import com.sheldera.practicebot.x.bh;
import com.sheldera.practicebot.x.bi;
import com.sheldera.practicebot.x.g1;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.z0;

public class bj<T>
implements z0<T, bi<T>> {
    private final ae<T> W;
    private final int X;
    protected final g1 Y;
    private final bi<T> Z;

    private bj(ae<T> ae2, int n2, g1 g12) {
        this.W = ae2;
        this.X = n2;
        this.Y = g12;
        this.Z = new bi<Object>(new long[n2], new long[n2], null);
    }

    @Override
    public boolean hasNext() {
        return this.W.hasNext();
    }

    @Override
    public T next() {
        return this.ak();
    }

    @Override
    public T ak() {
        return (T)this.W.ak();
    }

    public bi<T> s0() {
        long[] lArray = new long[this.X];
        long[] lArray2 = new long[this.X];
        t<T> t2 = this.W.bh();
        this.Y.c(t2.ae(), lArray, lArray2);
        return new bi<T>(lArray, lArray2, t2.ag());
    }

    public bi<T> s1() {
        t<T> t2 = this.W.bh();
        this.Y.c(t2.ae(), bi.f(this.Z), bi.g(this.Z));
        this.Z.c(t2.ag());
        return this.Z;
    }

    @Override
    public void remove() {
        this.W.remove();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.s1();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.s0();
    }

    /* synthetic */ bj(ae ae2, int n2, g1 g12, bh bh2) {
        this(ae2, n2, g12);
    }
}

