/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class sI
extends Record {
    private final double cYG;
    private final double cYH;
    private final int cYI;
    private final boolean cYJ;

    sI(double d2, double d3, int n2, boolean bl2) {
        this.cYG = d2;
        this.cYH = d3;
        this.cYI = n2;
        this.cYJ = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sI.class, "armor;toughness;explosionProtectionEpf;validArmor", "cYG", "cYH", "cYI", "cYJ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sI.class, "armor;toughness;explosionProtectionEpf;validArmor", "cYG", "cYH", "cYI", "cYJ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sI.class, "armor;toughness;explosionProtectionEpf;validArmor", "cYG", "cYH", "cYI", "cYJ"}, this, object);
    }

    public double Ly() {
        return this.cYG;
    }

    public double Lz() {
        return this.cYH;
    }

    public int LA() {
        return this.cYI;
    }

    public boolean LB() {
        return this.cYJ;
    }
}

