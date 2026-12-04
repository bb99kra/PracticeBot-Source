/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class nV
extends Record {
    private final boolean cpE;
    private final String cpF;
    private final long cpG;
    private final String cpH;

    nV(boolean bl2, String string, long l2, String string2) {
        this.cpE = bl2;
        this.cpF = string;
        this.cpG = l2;
        this.cpH = string2;
    }

    static nV c(long l2, String string) {
        return new nV(true, null, l2, string);
    }

    static nV cH(String string) {
        return new nV(false, string, 0L, "");
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{nV.class, "valid;reason;validatedAtMillis;proof", "cpE", "cpF", "cpG", "cpH"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{nV.class, "valid;reason;validatedAtMillis;proof", "cpE", "cpF", "cpG", "cpH"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{nV.class, "valid;reason;validatedAtMillis;proof", "cpE", "cpF", "cpG", "cpH"}, this, object);
    }

    public boolean Ao() {
        return this.cpE;
    }

    public String hk() {
        return this.cpF;
    }

    public long Ap() {
        return this.cpG;
    }

    public String Aq() {
        return this.cpH;
    }
}

