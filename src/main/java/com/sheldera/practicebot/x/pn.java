/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pO;
import com.sheldera.practicebot.x.pk;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Objects;

public final class pn
extends Record {
    private final int cDR;
    private final int cDS;
    private final int cDT;
    private final int cDU;
    private final int cDV;
    private final int cDW;
    private final int cDX;
    private final int cDY;
    private final int cDZ;
    private final int cEa;
    private final double cEb;

    public pn(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, double d2) {
        n2 = pk.cx(n2);
        n3 = pk.cx(n3);
        pk.c(n4, n5, "reaction");
        pk.c(n6, n7, "aim");
        pk.c(n8, n9, "cadence");
        pk.c(n10, n11, "recovery");
        if (!Double.isFinite(d2) || d2 < 0.0 || d2 > 1.0) {
            throw new IllegalArgumentException("baseSuccessRate must be in [0, 1]");
        }
        this.cDR = n2;
        this.cDS = n3;
        this.cDT = n4;
        this.cDU = n5;
        this.cDV = n6;
        this.cDW = n7;
        this.cDX = n8;
        this.cDY = n9;
        this.cDZ = n10;
        this.cEa = n11;
        this.cEb = d2;
    }

    public double e(pO pO2) {
        Objects.requireNonNull(pO2, "technique");
        double d2 = switch (pO2) {
            default -> throw new MatchException(null, null);
            case pO.PRE_CART -> 0.0;
            case pO.PRE_RAIL -> 0.015;
            case pO.INSTA -> 0.035;
            case pO.XBOW -> 0.02;
            case pO.PEARL_CART -> 0.05;
            case pO.BLOCK_CART -> 0.025;
            case pO.LEDGE -> 0.03;
            case pO.CHAIN -> 0.055;
        };
        return Math.max(0.0, Math.min(1.0, this.cEb - d2));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pn.class, "skillLevel;aggression;reactionMinTicks;reactionMaxTicks;aimMinTicks;aimMaxTicks;cadenceMinTicks;cadenceMaxTicks;recoveryMinTicks;recoveryMaxTicks;baseSuccessRate", "cDR", "cDS", "cDT", "cDU", "cDV", "cDW", "cDX", "cDY", "cDZ", "cEa", "cEb"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pn.class, "skillLevel;aggression;reactionMinTicks;reactionMaxTicks;aimMinTicks;aimMaxTicks;cadenceMinTicks;cadenceMaxTicks;recoveryMinTicks;recoveryMaxTicks;baseSuccessRate", "cDR", "cDS", "cDT", "cDU", "cDV", "cDW", "cDX", "cDY", "cDZ", "cEa", "cEb"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pn.class, "skillLevel;aggression;reactionMinTicks;reactionMaxTicks;aimMinTicks;aimMaxTicks;cadenceMinTicks;cadenceMaxTicks;recoveryMinTicks;recoveryMaxTicks;baseSuccessRate", "cDR", "cDS", "cDT", "cDU", "cDV", "cDW", "cDX", "cDY", "cDZ", "cEa", "cEb"}, this, object);
    }

    public int skillLevel() {
        return this.cDR;
    }

    public int aggression() {
        return this.cDS;
    }

    public int EV() {
        return this.cDT;
    }

    public int EW() {
        return this.cDU;
    }

    public int EX() {
        return this.cDV;
    }

    public int EY() {
        return this.cDW;
    }

    public int EZ() {
        return this.cDX;
    }

    public int Fa() {
        return this.cDY;
    }

    public int Fb() {
        return this.cDZ;
    }

    public int Fc() {
        return this.cEa;
    }

    public double Fd() {
        return this.cEb;
    }
}

