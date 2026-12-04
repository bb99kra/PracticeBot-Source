/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class pN
extends Record {
    private final long cFr;
    private final double cFs;
    private final double cFt;
    private final double cFu;
    private final double cFv;
    private final double cFw;
    private final double cFx;
    private final boolean cFy;

    pN(long l2, double d2, double d3, double d4, double d5, double d6, double d7, boolean bl2) {
        this.cFr = l2;
        this.cFs = d2;
        this.cFt = d3;
        this.cFu = d4;
        this.cFv = d5;
        this.cFw = d6;
        this.cFx = d7;
        this.cFy = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pN.class, "at;x;y;z;velocityX;velocityY;velocityZ;onGround", "cFr", "cFs", "cFt", "cFu", "cFv", "cFw", "cFx", "cFy"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pN.class, "at;x;y;z;velocityX;velocityY;velocityZ;onGround", "cFr", "cFs", "cFt", "cFu", "cFv", "cFw", "cFx", "cFy"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pN.class, "at;x;y;z;velocityX;velocityY;velocityZ;onGround", "cFr", "cFs", "cFt", "cFu", "cFv", "cFw", "cFx", "cFy"}, this, object);
    }

    public long FW() {
        return this.cFr;
    }

    public double x() {
        return this.cFs;
    }

    public double y() {
        return this.cFt;
    }

    public double z() {
        return this.cFu;
    }

    public double FX() {
        return this.cFv;
    }

    public double FY() {
        return this.cFw;
    }

    public double FZ() {
        return this.cFx;
    }

    public boolean Ga() {
        return this.cFy;
    }
}

