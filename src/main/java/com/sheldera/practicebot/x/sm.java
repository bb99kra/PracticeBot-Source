/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class sm
extends Record {
    private final boolean cVU;
    private final double cVV;
    private final double cVW;
    private final double cVX;

    sm(boolean bl2, double d2, double d3, double d4) {
        this.cVU = bl2;
        this.cVV = d2;
        this.cVW = d3;
        this.cVX = d4;
    }

    static sm KN() {
        return new sm(false, Double.NaN, 0.0, 0.0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sm.class, "walkable;landingY;verticalDelta;clearDistance", "cVU", "cVV", "cVW", "cVX"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sm.class, "walkable;landingY;verticalDelta;clearDistance", "cVU", "cVV", "cVW", "cVX"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sm.class, "walkable;landingY;verticalDelta;clearDistance", "cVU", "cVV", "cVW", "cVX"}, this, object);
    }

    public boolean KO() {
        return this.cVU;
    }

    public double KP() {
        return this.cVV;
    }

    public double KQ() {
        return this.cVW;
    }

    public double KR() {
        return this.cVX;
    }
}

