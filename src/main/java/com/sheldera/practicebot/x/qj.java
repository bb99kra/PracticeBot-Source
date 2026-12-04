/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class qj
extends Record {
    private final double cHJ;
    private final double cHK;
    private final boolean cHL;

    public qj(double d2, double d3, boolean bl2) {
        this.cHJ = d2;
        this.cHK = d3;
        this.cHL = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qj.class, "forward;lateral;sprint", "cHJ", "cHK", "cHL"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qj.class, "forward;lateral;sprint", "cHJ", "cHK", "cHL"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qj.class, "forward;lateral;sprint", "cHJ", "cHK", "cHL"}, this, object);
    }

    public double GA() {
        return this.cHJ;
    }

    public double Gw() {
        return this.cHK;
    }

    public boolean GB() {
        return this.cHL;
    }
}

