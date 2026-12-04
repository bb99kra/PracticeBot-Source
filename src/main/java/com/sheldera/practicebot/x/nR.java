/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class nR
extends Record {
    private final boolean coO;
    private final long coP;
    private final String coQ;

    nR(boolean bl2, long l2, String string) {
        this.coO = bl2;
        this.coP = l2;
        this.coQ = string;
    }

    static nR An() {
        return new nR(false, 0L, "");
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{nR.class, "valid;validatedAtMillis;proof", "coO", "coP", "coQ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{nR.class, "valid;validatedAtMillis;proof", "coO", "coP", "coQ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{nR.class, "valid;validatedAtMillis;proof", "coO", "coP", "coQ"}, this, object);
    }

    public boolean Ao() {
        return this.coO;
    }

    public long Ap() {
        return this.coP;
    }

    public String Aq() {
        return this.coQ;
    }
}

