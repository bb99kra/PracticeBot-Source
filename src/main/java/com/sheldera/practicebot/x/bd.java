/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.f0;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.v;
import com.sheldera.practicebot.x.w;
import com.sheldera.practicebot.x.z0;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class bd<T>
implements z0<T, w<T>> {
    private final f0 D;
    private final af<Object> E;
    private final w<T> F;
    private final ArrayList<T> G = new ArrayList();
    private v<Object> H;
    private ArrayList<T> A;
    private int C = Integer.MAX_VALUE;

    protected bd(af<Object> af2, int n2, f0 f02) {
        this.E = af2;
        this.D = f02;
        this.F = new w<Object>(new double[n2], null, Double.NaN);
        this.G.add(null);
        this.m0();
    }

    private void o1() {
        if (this.C < this.A.size()) {
            return;
        }
        this.m0();
    }

    private void m0() {
        if (this.E.hasNext()) {
            this.H = (v)this.E.bi();
            this.C = 0;
            if (this.H.ag() instanceof ArrayList) {
                this.A = (ArrayList)this.H.ag();
            } else {
                this.G.set(0, this.H.ag());
                this.A = this.G;
            }
            return;
        }
        this.C = Integer.MAX_VALUE;
    }

    private T m1() {
        return this.A.get(this.C++);
    }

    @Override
    public boolean hasNext() {
        return this.C < Integer.MAX_VALUE;
    }

    @Override
    public T next() {
        return this.ak();
    }

    public w<T> p0() {
        this.q0();
        this.D.a(this.H.ae(), this.F.bc());
        this.F.b(this.H.bb());
        this.F.c(this.m1());
        w w2 = new w((double[])this.F.bc().clone(), this.F.ag(), this.F.bb());
        this.o1();
        return w2;
    }

    public w<T> p1() {
        this.q0();
        this.D.a(this.H.ae(), this.F.bc());
        this.F.b(this.H.bb());
        this.F.c(this.m1());
        this.o1();
        return this.F;
    }

    @Override
    public T ak() {
        this.q0();
        T t2 = this.m1();
        this.o1();
        return t2;
    }

    private void q0() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
    }

    public bd<T> f(int n2, k k2, double[] dArray) {
        this.C = Integer.MAX_VALUE;
        long[] lArray = new long[dArray.length];
        this.D.a(dArray, lArray);
        this.E.a(n2, k2, lArray);
        this.m0();
        return this;
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.p1();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.p0();
    }
}

