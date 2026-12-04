/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.oY;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class pa
extends Record {
    private final double cDd;
    private final double cDe;
    private final double cDf;
    private final double cDg;
    private final boolean cDh;
    private final boolean cDi;
    private final boolean cDj;
    private final boolean cDk;
    private final boolean cDl;
    private final boolean cDm;
    private final boolean cDn;

    public pa(double d2, double d3, double d4, double d5, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8) {
        oY.b(d2, "health");
        oY.b(d3, "absorption");
        oY.b(d4, "predictedIncomingDamage");
        oY.b(d5, "distance");
        this.cDd = d2;
        this.cDe = d3;
        this.cDf = d4;
        this.cDg = d5;
        this.cDh = bl2;
        this.cDi = bl3;
        this.cDj = bl4;
        this.cDk = bl5;
        this.cDl = bl6;
        this.cDm = bl7;
        this.cDn = bl8;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pa.class, "health;absorption;predictedIncomingDamage;distance;targetVisible;targetClosing;underPressure;targetMovementConstrained;enemyCartThreat;coverAvailable;healingAvailable", "cDd", "cDe", "cDf", "cDg", "cDh", "cDi", "cDj", "cDk", "cDl", "cDm", "cDn"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pa.class, "health;absorption;predictedIncomingDamage;distance;targetVisible;targetClosing;underPressure;targetMovementConstrained;enemyCartThreat;coverAvailable;healingAvailable", "cDd", "cDe", "cDf", "cDg", "cDh", "cDi", "cDj", "cDk", "cDl", "cDm", "cDn"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pa.class, "health;absorption;predictedIncomingDamage;distance;targetVisible;targetClosing;underPressure;targetMovementConstrained;enemyCartThreat;coverAvailable;healingAvailable", "cDd", "cDe", "cDf", "cDg", "cDh", "cDi", "cDj", "cDk", "cDl", "cDm", "cDn"}, this, object);
    }

    public double En() {
        return this.cDd;
    }

    public double Eo() {
        return this.cDe;
    }

    public double Ep() {
        return this.cDf;
    }

    public double cZ() {
        return this.cDg;
    }

    public boolean Eq() {
        return this.cDh;
    }

    public boolean Er() {
        return this.cDi;
    }

    public boolean Es() {
        return this.cDj;
    }

    public boolean Et() {
        return this.cDk;
    }

    public boolean Eu() {
        return this.cDl;
    }

    public boolean Ev() {
        return this.cDm;
    }

    public boolean Ew() {
        return this.cDn;
    }
}

