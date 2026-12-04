/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class sr
extends Record {
    private final double cWI;
    private final double cWJ;
    private final double cWK;
    private final float cWL;
    private final float cWM;
    private final float cWN;
    private final double cWO;
    private final double cWP;
    private final int cWQ;

    sr(double d2, double d3, double d4, float f2, float f3, float f4, double d5, double d6, int n2) {
        this.cWI = d2;
        this.cWJ = d3;
        this.cWK = d4;
        this.cWL = f2;
        this.cWM = f3;
        this.cWN = f4;
        this.cWO = d5;
        this.cWP = d6;
        this.cWQ = n2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sr.class, "minimumChaseDistance;groundLeadFactor;maximumLateralError;maximumYawStep;maximumPitchStep;aimTolerance;escapeSearchDistance;escapeAngleStep;lowHealthEscapeChancePercent", "cWI", "cWJ", "cWK", "cWL", "cWM", "cWN", "cWO", "cWP", "cWQ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sr.class, "minimumChaseDistance;groundLeadFactor;maximumLateralError;maximumYawStep;maximumPitchStep;aimTolerance;escapeSearchDistance;escapeAngleStep;lowHealthEscapeChancePercent", "cWI", "cWJ", "cWK", "cWL", "cWM", "cWN", "cWO", "cWP", "cWQ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sr.class, "minimumChaseDistance;groundLeadFactor;maximumLateralError;maximumYawStep;maximumPitchStep;aimTolerance;escapeSearchDistance;escapeAngleStep;lowHealthEscapeChancePercent", "cWI", "cWJ", "cWK", "cWL", "cWM", "cWN", "cWO", "cWP", "cWQ"}, this, object);
    }

    public double KY() {
        return this.cWI;
    }

    public double KZ() {
        return this.cWJ;
    }

    public double La() {
        return this.cWK;
    }

    public float Lb() {
        return this.cWL;
    }

    public float Lc() {
        return this.cWM;
    }

    public float Ld() {
        return this.cWN;
    }

    public double Le() {
        return this.cWO;
    }

    public double Lf() {
        return this.cWP;
    }

    public int Lg() {
        return this.cWQ;
    }
}

