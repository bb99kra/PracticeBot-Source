/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Arrays;

public class cG {
    private long w;
    private long[] u;
    private Object value;

    public cG(long l2, long[] lArray, Object object) {
        this.w = l2;
        this.u = lArray;
        this.value = object;
    }

    public cG() {
    }

    public long an() {
        return this.w;
    }

    public long[] af() {
        return this.u;
    }

    public Object ag() {
        return this.value;
    }

    public void b(long l2, long[] lArray, Object object) {
        this.w = l2;
        this.u = lArray;
        this.value = object;
    }

    public String toString() {
        return (this.u == null ? null : Arrays.toString(this.u)) + "->" + this.value;
    }

    public void c(Object object) {
        this.value = object;
    }
}

