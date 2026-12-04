/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Arrays;

public class bi<T> {
    private final long[] T;
    private final long[] V;
    private T value;

    public bi(long[] lArray, long[] lArray2, T t2) {
        this.T = lArray;
        this.V = lArray2;
        this.value = t2;
    }

    public bi(bi<T> bi2) {
        this.T = Arrays.copyOf(bi2.T, bi2.T.length);
        this.V = Arrays.copyOf(bi2.V, bi2.V.length);
        this.value = bi2.value;
    }

    public T value() {
        return this.value;
    }

    public long[] r0() {
        return this.T;
    }

    public long[] r1() {
        return this.V;
    }

    public void c(T t2) {
        this.value = t2;
    }

    public boolean equals(Object object) {
        if (!(object instanceof bi)) {
            return false;
        }
        bi bi2 = (bi)object;
        return Arrays.equals(this.T, bi2.T) && Arrays.equals(this.V, bi2.V);
    }

    public int hashCode() {
        return Arrays.hashCode(this.T) ^ Arrays.hashCode(this.V);
    }

    public String toString() {
        return "{" + Arrays.toString(this.T) + "," + Arrays.toString(this.V) + "} => " + this.value;
    }

    static /* synthetic */ long[] f(bi bi2) {
        return bi2.T;
    }

    static /* synthetic */ long[] g(bi bi2) {
        return bi2.V;
    }
}

