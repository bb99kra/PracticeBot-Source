/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Arrays;

public class x<T> {
    private double[] au;
    private T value;

    public x(double[] dArray, T t2) {
        this.au = dArray;
        this.value = t2;
    }

    public x(x<T> x2) {
        this.au = Arrays.copyOf(x2.bc(), x2.bc().length);
        this.value = x2.ag();
    }

    public double[] bc() {
        return this.au;
    }

    public T ag() {
        return this.value;
    }

    protected void a(double[] dArray, T t2) {
        this.au = dArray;
        this.value = t2;
    }

    protected void a(double[] dArray) {
        this.au = dArray;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof x)) {
            return false;
        }
        x x2 = (x)object;
        if (!Arrays.equals(this.au, x2.au)) {
            return false;
        }
        return !(this.value != null ? !this.value.equals(x2.value) : x2.value != null);
    }

    public int hashCode() {
        int n2 = this.au != null ? Arrays.hashCode(this.au) : 0;
        n2 = 31 * n2 + (this.value != null ? this.value.hashCode() : 0);
        return n2;
    }

    public void c(T t2) {
        this.value = t2;
    }

    public String toString() {
        return Arrays.toString(this.au) + " -> " + this.value;
    }
}

