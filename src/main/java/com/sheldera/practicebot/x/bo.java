/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Arrays;

public class bo<T> {
    private final double[] aM;
    private final double[] aN;
    private T value;

    public bo(double[] dArray, double[] dArray2, T t2) {
        this.aM = dArray;
        this.aN = dArray2;
        this.value = t2;
    }

    public T value() {
        return this.value;
    }

    public double[] u1() {
        return this.aM;
    }

    public double[] v0() {
        return this.aN;
    }

    void c(T t2) {
        this.value = t2;
    }

    public boolean equals(Object object) {
        if (!(object instanceof bo)) {
            return false;
        }
        bo bo2 = (bo)object;
        return Arrays.equals(this.aM, bo2.aM) && Arrays.equals(this.aN, bo2.aN);
    }

    public int hashCode() {
        return Arrays.hashCode(this.aM) ^ Arrays.hashCode(this.aN);
    }

    public String toString() {
        return "{" + Arrays.toString(this.aM) + "," + Arrays.toString(this.aN) + "} => " + this.value;
    }

    static /* synthetic */ double[] f(bo bo2) {
        return bo2.aM;
    }

    static /* synthetic */ double[] g(bo bo2) {
        return bo2.aN;
    }
}

