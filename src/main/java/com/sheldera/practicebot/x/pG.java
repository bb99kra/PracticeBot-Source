/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class pG
extends Record {
    private final pO cEL;
    private final boolean cEM;
    private final boolean cEN;
    private final boolean cEO;
    private final boolean cEP;
    private final boolean cEQ;
    private final boolean cER;
    private final long cES;

    public pG(pO pO2, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, long l2) {
        if (l2 < 0L) {
            throw new IllegalArgumentException("nowTick cannot be negative");
        }
        this.cEL = pO2;
        this.cEM = bl2;
        this.cEN = bl3;
        this.cEO = bl4;
        this.cEP = bl5;
        this.cEQ = bl6;
        this.cER = bl7;
        this.cES = l2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pG.class, "candidate;survivalOverride;targetWindowValid;resourcesLegal;terrainLegal;technicalFailure;sequenceComplete;nowTick", "cEL", "cEM", "cEN", "cEO", "cEP", "cEQ", "cER", "cES"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pG.class, "candidate;survivalOverride;targetWindowValid;resourcesLegal;terrainLegal;technicalFailure;sequenceComplete;nowTick", "cEL", "cEM", "cEN", "cEO", "cEP", "cEQ", "cER", "cES"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pG.class, "candidate;survivalOverride;targetWindowValid;resourcesLegal;terrainLegal;technicalFailure;sequenceComplete;nowTick", "cEL", "cEM", "cEN", "cEO", "cEP", "cEQ", "cER", "cES"}, this, object);
    }

    public pO Fu() {
        return this.cEL;
    }

    public boolean Fv() {
        return this.cEM;
    }

    public boolean Fw() {
        return this.cEN;
    }

    public boolean Fx() {
        return this.cEO;
    }

    public boolean Fy() {
        return this.cEP;
    }

    public boolean Fz() {
        return this.cEQ;
    }

    public boolean FA() {
        return this.cER;
    }

    public long FB() {
        return this.cES;
    }
}

