/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class vV
extends Record {
    private final int dJh;
    private final double dJi;
    private final double dJj;
    private final double dJk;
    private final double dJl;
    private final double dJm;
    private final boolean dJn;

    vV(int n2, double d2, double d3, double d4, double d5, double d6, boolean bl2) {
        this.dJh = n2;
        this.dJi = d2;
        this.dJj = d3;
        this.dJk = d4;
        this.dJl = d5;
        this.dJm = d6;
        this.dJn = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vV.class, "rawRttMs;smoothedRttMs;jitterMs;estimatedOneWayMs;effectiveCommandAgeMs;confidence;fresh", "dJh", "dJi", "dJj", "dJk", "dJl", "dJm", "dJn"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vV.class, "rawRttMs;smoothedRttMs;jitterMs;estimatedOneWayMs;effectiveCommandAgeMs;confidence;fresh", "dJh", "dJi", "dJj", "dJk", "dJl", "dJm", "dJn"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vV.class, "rawRttMs;smoothedRttMs;jitterMs;estimatedOneWayMs;effectiveCommandAgeMs;confidence;fresh", "dJh", "dJi", "dJj", "dJk", "dJl", "dJm", "dJn"}, this, object);
    }

    public int Ro() {
        return this.dJh;
    }

    public double Rp() {
        return this.dJi;
    }

    public double Rq() {
        return this.dJj;
    }

    public double Rr() {
        return this.dJk;
    }

    public double Rs() {
        return this.dJl;
    }

    public double FT() {
        return this.dJm;
    }

    public boolean Rt() {
        return this.dJn;
    }
}

