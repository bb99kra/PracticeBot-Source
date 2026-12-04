/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class sH
extends Record {
    private final boolean cYC;
    private final String cYD;
    private final double cYE;
    private final double cYF;

    public sH(boolean bl2, String string, double d2, double d3) {
        this.cYC = bl2;
        this.cYD = string;
        this.cYE = d2;
        this.cYF = d3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sH.class, "safe;reason;effectiveHealth;maxAllowedSelfDamage", "cYC", "cYD", "cYE", "cYF"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sH.class, "safe;reason;effectiveHealth;maxAllowedSelfDamage", "cYC", "cYD", "cYE", "cYF"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sH.class, "safe;reason;effectiveHealth;maxAllowedSelfDamage", "cYC", "cYD", "cYE", "cYF"}, this, object);
    }

    public boolean Jh() {
        return this.cYC;
    }

    public String hk() {
        return this.cYD;
    }

    public double Ju() {
        return this.cYE;
    }

    public double Ji() {
        return this.cYF;
    }
}

