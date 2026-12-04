/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Arrays;

public class d<T> {
    private long[] r;
    private long[] u;
    private T value;

    public d(long[] lArray, long[] lArray2, T t2) {
        this.r = lArray;
        this.u = lArray2;
        this.value = t2;
    }

    public d(d<T> d2) {
        this.r = d2.ae();
        this.u = Arrays.copyOf(d2.af(), d2.af().length);
        this.value = d2.ag();
    }

    public long[] ae() {
        return this.r;
    }

    public long[] af() {
        return this.u;
    }

    public T ag() {
        return this.value;
    }

    protected void a(long[] lArray, long[] lArray2, T t2) {
        this.r = lArray;
        this.u = lArray2;
        this.value = t2;
    }

    public void c(T t2) {
        this.value = t2;
    }

    public String toString() {
        return Arrays.toString(this.r);
    }

    public long[] ah() {
        return this.ae();
    }

    public T value() {
        return this.ag();
    }

    public void g(long[] lArray) {
        this.r = lArray;
    }
}

