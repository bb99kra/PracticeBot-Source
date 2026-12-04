/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class tP
extends Record {
    private final float dnC;
    private final float dnD;
    private final int dnE;
    private final double dnF;

    tP(float f2, float f3, int n2, double d2) {
        this.dnC = f2;
        this.dnD = f3;
        this.dnE = n2;
        this.dnF = d2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tP.class, "yaw;pitch;interceptTick;missDistance", "dnC", "dnD", "dnE", "dnF"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tP.class, "yaw;pitch;interceptTick;missDistance", "dnC", "dnD", "dnE", "dnF"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tP.class, "yaw;pitch;interceptTick;missDistance", "dnC", "dnD", "dnE", "dnF"}, this, object);
    }

    public float yaw() {
        return this.dnC;
    }

    public float pitch() {
        return this.dnD;
    }

    public int NE() {
        return this.dnE;
    }

    public double NF() {
        return this.dnF;
    }
}

