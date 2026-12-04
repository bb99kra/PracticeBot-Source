/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class pj
extends Record {
    private final boolean cDI;
    private final boolean cDJ;
    private final boolean cDK;
    private final boolean cDL;
    private final boolean cDM;
    private final boolean cDN;
    private final boolean cDO;
    private final int cDP;

    public pj(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, int n2) {
        this.cDI = bl2;
        this.cDJ = bl3;
        this.cDK = bl4;
        this.cDL = bl5;
        this.cDM = bl6;
        this.cDN = bl7;
        this.cDO = bl8;
        this.cDP = n2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pj.class, "railPlaceable;liquidFree;projectileLaneClear;safeEscape;safeBlockFace;ledgeOpportunity;safePearlLanding;targetVerticalDelta", "cDI", "cDJ", "cDK", "cDL", "cDM", "cDN", "cDO", "cDP"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pj.class, "railPlaceable;liquidFree;projectileLaneClear;safeEscape;safeBlockFace;ledgeOpportunity;safePearlLanding;targetVerticalDelta", "cDI", "cDJ", "cDK", "cDL", "cDM", "cDN", "cDO", "cDP"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pj.class, "railPlaceable;liquidFree;projectileLaneClear;safeEscape;safeBlockFace;ledgeOpportunity;safePearlLanding;targetVerticalDelta", "cDI", "cDJ", "cDK", "cDL", "cDM", "cDN", "cDO", "cDP"}, this, object);
    }

    public boolean EP() {
        return this.cDI;
    }

    public boolean EQ() {
        return this.cDJ;
    }

    public boolean DC() {
        return this.cDK;
    }

    public boolean Do() {
        return this.cDL;
    }

    public boolean ER() {
        return this.cDM;
    }

    public boolean ES() {
        return this.cDN;
    }

    public boolean ET() {
        return this.cDO;
    }

    public int EU() {
        return this.cDP;
    }
}

