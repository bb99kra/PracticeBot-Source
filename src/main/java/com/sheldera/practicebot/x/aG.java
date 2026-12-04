/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.aF;
import com.sheldera.practicebot.x.aH;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.v;
import java.util.Arrays;
import java.util.NoSuchElementException;

class aG
extends aH<T, v<T>> {
    private v<T>[] gi;
    private v<T> gj;
    private double[] gk;
    private int size = 0;
    private double gl = Double.MAX_VALUE;
    private final int gm;
    private long[] gn;
    final /* synthetic */ aF go;

    aG(aF aF2, int n2) {
        this.go = aF2;
        this.gj = new v<Object>(new long[n2], null, -1.0);
        this.gm = n2;
    }

    private v<T> cq() {
        return new v<Object>(new long[this.gm], null, 1.0);
    }

    void e(int n2, long[] lArray) {
        int n3;
        this.size = 0;
        this.gn = lArray;
        this.gl = Double.MAX_VALUE;
        if (this.gi == null) {
            this.gi = E.a(v.class, n2);
            this.gk = new double[n2];
            for (n3 = 0; n3 < this.gi.length; ++n3) {
                this.gi[n3] = this.cq();
            }
        }
        if (n2 != this.gi.length) {
            n3 = this.gi.length;
            this.gi = Arrays.copyOf(this.gi, n2);
            this.gk = new double[n2];
            for (int i2 = n3; i2 < n2; ++i2) {
                this.gi[i2] = this.cq();
            }
        }
    }

    v<T> cr() {
        v v2 = this.gj;
        this.gj = null;
        return v2;
    }

    @Override
    void v(t<T> t2) {
        if (this.gj == null) {
            this.gj = (v)t2;
        }
    }

    @Override
    void w(t<T> t2) {
        v v2 = (v)t2;
        double d2 = aF.a(this.go).a(this.gn, v2.ae());
        v2.b(d2);
        if (d2 < this.gl || d2 <= this.gl && this.size < this.gi.length) {
            boolean bl2 = this.a(v2);
            if (bl2) {
                double d3 = this.gl;
                this.gl = this.gk[this.size - 1];
                aF.b(this.go).c(this.gl);
                if (this.gm < 6 || this.gi.length > 1 || d3 / this.gl > 1.1) {
                    aF.a(this.go).a(this.gl, this.gn, aF.c(this.go), aF.d(this.go));
                }
            }
            if (this.gj == v2) {
                this.gj = this.cq();
            }
        } else {
            this.gj = v2;
        }
    }

    private boolean a(v<T> v2) {
        if (this.size == 0) {
            this.gj = this.gi[this.size];
            this.gi[this.size] = v2;
            this.gk[this.size] = v2.bb();
            ++this.size;
            return this.size == this.gi.length;
        }
        if (v2.bb() > this.gk[this.size - 1] && this.size == this.gk.length) {
            throw new UnsupportedOperationException(v2.bb() + " > " + this.gk[this.size - 1]);
        }
        if (this.size == this.gi.length) {
            for (int i2 = this.size - 1; i2 >= -1; --i2) {
                if (i2 != -1 && !(this.gk[i2] < v2.bb())) continue;
                this.gj = this.gi[this.size - 1];
                for (int i3 = this.size - 2; i3 >= i2 + 1; --i3) {
                    this.gi[i3 + 1] = this.gi[i3];
                    this.gk[i3 + 1] = this.gk[i3];
                }
                this.gi[i2 + 1] = v2;
                this.gk[i2 + 1] = v2.bb();
                return true;
            }
        } else {
            for (int i4 = this.size - 1; i4 >= -1; --i4) {
                if (i4 != -1 && !(this.gk[i4] < v2.bb())) continue;
                this.gj = this.gi[this.size];
                for (int i5 = this.size - 1; i5 >= i4 + 1; --i5) {
                    this.gi[i5 + 1] = this.gi[i5];
                    this.gk[i5 + 1] = this.gk[i5];
                }
                this.gi[i4 + 1] = v2;
                this.gk[i4 + 1] = v2.bb();
                ++this.size;
                return this.size == this.gi.length;
            }
        }
        throw new IllegalStateException();
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    @Override
    public void clear() {
        this.size = 0;
    }

    public v<T> bb(int n2) {
        if (n2 < 0 || n2 >= this.size) {
            throw new NoSuchElementException();
        }
        return this.gi[n2];
    }

    v<T> cs() {
        return this.gj;
    }

    @Override
    boolean m(long[] lArray, int n2) {
        long l2 = -1L << n2;
        long l3 = l2 ^ 0xFFFFFFFFFFFFFFFFL;
        long[] lArray2 = new long[lArray.length];
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            long l4 = lArray[i2] & l2;
            long l5 = lArray[i2] | l3;
            lArray2[i2] = l4 > this.gn[i2] ? l4 : (l5 < this.gn[i2] ? l5 : this.gn[i2]);
        }
        return aF.a(this.go).a(this.gn, lArray2) <= this.gl;
    }

    @Override
    /* synthetic */ t ct() {
        return this.cs();
    }

    @Override
    public /* synthetic */ Object get(int n2) {
        return this.bb(n2);
    }

    static /* synthetic */ double a(aG aG2, double d2) {
        aG2.gl = d2;
        return aG2.gl;
    }
}

