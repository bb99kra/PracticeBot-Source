/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aO;
import com.sheldera.practicebot.x.f;

public class a<T>
implements f {
    private final long[] a;
    private final aO<T> o;
    private final int depth;

    private a(int n2, int n3) {
        this.o = aO.be(n2 * n3);
        this.a = new long[n2 * n3];
        if (this.w() > 62) {
            System.err.println("Warning: dims=" + this.w());
        }
        this.depth = n3;
    }

    public static <T> a<T> a(int n2, int n3) {
        return new a<T>(n2, n3);
    }

    private long a(long[] lArray) {
        long l2 = 0L;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            l2 <<= this.depth;
            l2 |= lArray[i2];
        }
        return l2;
    }

    public T a(long[] lArray, T t2) {
        return this.o.e(this.a(lArray), this.a, t2);
    }

    public boolean b(long ... lArray) {
        return this.o.d(this.a(lArray), this.a);
    }

    public boolean c(long ... lArray) {
        return this.o.e(this.a(lArray), this.a);
    }

    public T d(long ... lArray) {
        return this.o.f(this.a(lArray), this.a);
    }

    public T e(long ... lArray) {
        return this.o.c(this.a(lArray));
    }

    public boolean f(long[] lArray) {
        return this.o.l(this.a(lArray));
    }

    public String u() {
        return this.o.u();
    }

    @Override
    public int size() {
        return this.o.size();
    }

    @Override
    public int w() {
        return this.o.w();
    }

    @Override
    public Object aa() {
        return this.o.cz();
    }
}

