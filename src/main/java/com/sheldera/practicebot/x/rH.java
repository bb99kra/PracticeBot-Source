/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class rH
extends Record {
    private final boolean cRy;
    private final double cRz;
    private final String cRA;
    private final boolean cRB;

    rH(boolean bl2, double d2, String string, boolean bl3) {
        this.cRy = bl2;
        this.cRz = d2;
        this.cRA = string;
        this.cRB = bl3;
    }

    boolean JB() {
        return this.cRz > -900.0;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rH.class, "candidateBase;score;rejectionReason;selfDamageUnsafe", "cRy", "cRz", "cRA", "cRB"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rH.class, "candidateBase;score;rejectionReason;selfDamageUnsafe", "cRy", "cRz", "cRA", "cRB"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rH.class, "candidateBase;score;rejectionReason;selfDamageUnsafe", "cRy", "cRz", "cRA", "cRB"}, this, object);
    }

    public boolean JC() {
        return this.cRy;
    }

    public double Dk() {
        return this.cRz;
    }

    public String Jn() {
        return this.cRA;
    }

    public boolean JD() {
        return this.cRB;
    }
}

