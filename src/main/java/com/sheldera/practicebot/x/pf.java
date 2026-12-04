/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class pf
extends Record {
    private final int cDy;
    private final int cDz;
    private final int cDA;
    private final int cDB;
    private final int cDC;
    private final boolean cDD;
    private final boolean cDE;
    private final boolean cDF;

    public pf(int n2, int n3, int n4, int n5, int n6, boolean bl2, boolean bl3, boolean bl4) {
        if (n2 < 0 || n3 < 0 || n4 < 0 || n5 < 0 || n6 < 0) {
            throw new IllegalArgumentException("resource counts cannot be negative");
        }
        this.cDy = n2;
        this.cDz = n3;
        this.cDA = n4;
        this.cDB = n5;
        this.cDC = n6;
        this.cDD = bl2;
        this.cDE = bl3;
        this.cDF = bl4;
    }

    public pf(int n2, int n3, int n4, int n5, boolean bl2, boolean bl3, boolean bl4) {
        this(n2, n3, n4, n5, 64, bl2, bl3, bl4);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pf.class, "rails;carts;blocks;pearls;arrows;flameBow;chargedCrossbow;ignition", "cDy", "cDz", "cDA", "cDB", "cDC", "cDD", "cDE", "cDF"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pf.class, "rails;carts;blocks;pearls;arrows;flameBow;chargedCrossbow;ignition", "cDy", "cDz", "cDA", "cDB", "cDC", "cDD", "cDE", "cDF"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pf.class, "rails;carts;blocks;pearls;arrows;flameBow;chargedCrossbow;ignition", "cDy", "cDz", "cDA", "cDB", "cDC", "cDD", "cDE", "cDF"}, this, object);
    }

    public int EG() {
        return this.cDy;
    }

    public int EH() {
        return this.cDz;
    }

    public int EI() {
        return this.cDA;
    }

    public int EJ() {
        return this.cDB;
    }

    public int EK() {
        return this.cDC;
    }

    public boolean EL() {
        return this.cDD;
    }

    public boolean EM() {
        return this.cDE;
    }

    public boolean EN() {
        return this.cDF;
    }
}

