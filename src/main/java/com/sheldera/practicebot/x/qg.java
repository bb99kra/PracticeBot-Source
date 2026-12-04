/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class qg
extends Record {
    private final double cHn;
    private final double cHo;
    private final double cHp;

    public qg(double d2, double d3, double d4) {
        if (!(Double.isFinite(d2) && Double.isFinite(d3) && Double.isFinite(d4))) {
            throw new IllegalArgumentException("combat gaze point must be finite");
        }
        this.cHn = d2;
        this.cHo = d3;
        this.cHp = d4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qg.class, "x;y;z", "cHn", "cHo", "cHp"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qg.class, "x;y;z", "cHn", "cHo", "cHp"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qg.class, "x;y;z", "cHn", "cHo", "cHp"}, this, object);
    }

    public double x() {
        return this.cHn;
    }

    public double y() {
        return this.cHo;
    }

    public double z() {
        return this.cHp;
    }
}

