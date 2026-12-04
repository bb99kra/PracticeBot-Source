/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aO;
import com.sheldera.practicebot.x.f;
import com.sheldera.practicebot.x.h;

public class b<T>
implements f {
    private final long[] p;
    private final aO<T> q;

    private b() {
        this.q = aO.be(64);
        this.p = new long[this.w()];
    }

    private b(int n2) {
        this.q = aO.be(n2);
        this.p = new long[this.w()];
    }

    public static <T> b<T> ab() {
        return new b<T>();
    }

    public static <T> b<T> c(int n2) {
        return new b<T>(n2);
    }

    public T a(long l2, T t2) {
        return this.q.e(l2, this.p, t2);
    }

    public T a(long l2, long[] lArray, T t2) {
        return this.q.e(l2, lArray, t2);
    }

    public boolean a(long l2) {
        return this.q.e(l2, this.p);
    }

    public T b(long l2) {
        return this.q.f(l2, this.p);
    }

    public T a(long l2, long[] lArray) {
        return this.q.f(l2, lArray);
    }

    public T c(long l2) {
        return this.q.c(l2);
    }

    public boolean d(long l2) {
        return this.q.c(l2) != null;
    }

    public String u() {
        return this.q.u();
    }

    public h<T> a(long l2, long l3) {
        return this.q.c(l2, l3);
    }

    public h<T> b(long l2, long l3) {
        return this.q.b(l2, l3);
    }

    public h<T> ac() {
        return this.q.ac();
    }

    public boolean ad() {
        return this.q.ad();
    }

    @Override
    public int size() {
        return this.q.size();
    }

    @Override
    public int w() {
        return this.q.w();
    }

    @Override
    public Object aa() {
        return this.q.cz();
    }
}

