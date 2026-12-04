/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class qf
extends Record {
    private final double cHk;
    private final double cHl;
    private final double cHm;

    public qf(double d2, double d3, double d4) {
        if (!Double.isFinite(d2) || d2 < -1.0 || d2 > 1.0 || !Double.isFinite(d3) || d3 < 0.0 || d3 > 1.0 || !Double.isFinite(d4) || d4 < -1.0 || d4 > 1.0) {
            throw new IllegalArgumentException("combat gaze anchor is out of bounds");
        }
        this.cHk = d2;
        this.cHl = d3;
        this.cHm = d4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qf.class, "lateral;height;depth", "cHk", "cHl", "cHm"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qf.class, "lateral;height;depth", "cHk", "cHl", "cHm"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qf.class, "lateral;height;depth", "cHk", "cHl", "cHm"}, this, object);
    }

    public double Gw() {
        return this.cHk;
    }

    public double Gx() {
        return this.cHl;
    }

    public double Gy() {
        return this.cHm;
    }
}

