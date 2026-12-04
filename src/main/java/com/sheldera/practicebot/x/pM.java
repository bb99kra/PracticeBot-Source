/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class pM
extends Record {
    private final double cFl;
    private final double cFm;
    private final double cFn;
    private final double cFo;
    private final double cFp;
    private final double cFq;

    pM(double d2, double d3, double d4, double d5, double d6, double d7) {
        this.cFl = d2;
        this.cFm = d3;
        this.cFn = d4;
        this.cFo = d5;
        this.cFp = d6;
        this.cFq = d7;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pM.class, "x;y;z;confidence;volatility;lateralBias", "cFl", "cFm", "cFn", "cFo", "cFp", "cFq"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pM.class, "x;y;z;confidence;volatility;lateralBias", "cFl", "cFm", "cFn", "cFo", "cFp", "cFq"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pM.class, "x;y;z;confidence;volatility;lateralBias", "cFl", "cFm", "cFn", "cFo", "cFp", "cFq"}, this, object);
    }

    public double x() {
        return this.cFl;
    }

    public double y() {
        return this.cFm;
    }

    public double z() {
        return this.cFn;
    }

    public double FT() {
        return this.cFo;
    }

    public double FU() {
        return this.cFp;
    }

    public double FV() {
        return this.cFq;
    }
}

