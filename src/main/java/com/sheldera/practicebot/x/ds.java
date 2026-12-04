/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Arrays;

public class ds {
    private long[] r;
    private long[] u;
    private Object value;

    public ds(long[] lArray, long[] lArray2, Object object) {
        this.r = lArray;
        this.u = lArray2;
        this.value = object;
    }

    public long[] ae() {
        return this.r;
    }

    public long[] af() {
        return this.u;
    }

    public Object ag() {
        return this.value;
    }

    public void a(long[] lArray, long[] lArray2, Object object) {
        this.r = lArray;
        this.u = lArray2;
        this.value = object;
    }

    public String toString() {
        return (this.u == null ? null : Arrays.toString(this.u)) + "->" + this.value;
    }

    public void c(Object object) {
        this.value = object;
    }
}

