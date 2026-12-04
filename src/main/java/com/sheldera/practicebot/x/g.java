/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Arrays;

public class g<T> {
    private long w;
    private long[] u;
    private T value;

    public g(long l2, long[] lArray, T t2) {
        this.w = l2;
        this.u = lArray;
        this.value = t2;
    }

    public g(g<T> g2) {
        this.w = g2.an();
        this.u = Arrays.copyOf(g2.af(), g2.af().length);
        this.value = g2.ag();
    }

    public long an() {
        return this.w;
    }

    public long[] af() {
        return this.u;
    }

    public T ag() {
        return this.value;
    }

    protected void b(long l2, long[] lArray, T t2) {
        this.w = l2;
        this.u = lArray;
        this.value = t2;
    }

    public void c(T t2) {
        this.value = t2;
    }

    public String toString() {
        return Long.toString(this.w);
    }

    public long ao() {
        return this.an();
    }

    public T value() {
        return this.ag();
    }

    public void e(long l2) {
        this.w = l2;
    }
}

