/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class rA
extends Record {
    private final boolean cQs;
    private final String cQt;
    private final double cQu;

    rA(boolean bl2, String string, double d2) {
        this.cQs = bl2;
        this.cQt = string;
        this.cQu = d2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rA.class, "safe;reason;maxAllowedSelfDamage", "cQs", "cQt", "cQu"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rA.class, "safe;reason;maxAllowedSelfDamage", "cQs", "cQt", "cQu"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rA.class, "safe;reason;maxAllowedSelfDamage", "cQs", "cQt", "cQu"}, this, object);
    }

    public boolean Jh() {
        return this.cQs;
    }

    public String hk() {
        return this.cQt;
    }

    public double Ji() {
        return this.cQu;
    }
}

