/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.bo;

public class bn<T>
extends bo<T> {
    private double ar;

    public bn(double[] dArray, double[] dArray2, T t2, double d2) {
        super(dArray, dArray2, t2);
        this.ar = d2;
    }

    void b(T t2, double d2) {
        this.c(t2);
        this.ar = d2;
    }

    public double bb() {
        return this.ar;
    }

    @Override
    public String toString() {
        return super.toString() + " dist=" + this.ar;
    }
}

