/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class vG
extends Record {
    private final double dDs;
    private final double dDt;
    private final boolean dDu;

    vG(double d2, double d3, boolean bl2) {
        this.dDs = d2;
        this.dDt = d3;
        this.dDu = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vG.class, "forward;lateral;sprint", "dDs", "dDt", "dDu"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vG.class, "forward;lateral;sprint", "dDs", "dDt", "dDu"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vG.class, "forward;lateral;sprint", "dDs", "dDt", "dDu"}, this, object);
    }

    public double GA() {
        return this.dDs;
    }

    public double Gw() {
        return this.dDt;
    }

    public boolean GB() {
        return this.dDu;
    }
}

