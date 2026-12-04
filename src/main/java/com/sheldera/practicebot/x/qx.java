/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class qx
extends Record {
    private final int cJJ;
    private final String cJK;
    private final double cJL;

    qx(int n2, String string, double d2) {
        this.cJJ = n2;
        this.cJK = string;
        this.cJL = d2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qx.class, "id;label;distance", "cJJ", "cJK", "cJL"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qx.class, "id;label;distance", "cJJ", "cJK", "cJL"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qx.class, "id;label;distance", "cJJ", "cJK", "cJL"}, this, object);
    }

    public int id() {
        return this.cJJ;
    }

    public String GD() {
        return this.cJK;
    }

    public double cZ() {
        return this.cJL;
    }
}

