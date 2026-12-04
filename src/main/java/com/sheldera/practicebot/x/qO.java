/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class qO
extends Record {
    private final double cLd;
    private final double cLe;

    qO(double d2, double d3) {
        this.cLd = d2;
        this.cLe = d3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qO.class, "x;z", "cLd", "cLe"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qO.class, "x;z", "cLd", "cLe"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qO.class, "x;z", "cLd", "cLe"}, this, object);
    }

    public double x() {
        return this.cLd;
    }

    public double z() {
        return this.cLe;
    }
}

