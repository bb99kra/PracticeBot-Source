/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class nT
extends Record {
    private final boolean coV;
    private final String coW;
    private final long coX;
    private final String coY;

    nT(boolean bl2, String string, long l2, String string2) {
        this.coV = bl2;
        this.coW = string;
        this.coX = l2;
        this.coY = string2;
    }

    static nT b(long l2, String string) {
        return new nT(true, null, l2, string);
    }

    static nT cF(String string) {
        return new nT(false, string, 0L, "");
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{nT.class, "valid;reason;validatedAtMillis;proof", "coV", "coW", "coX", "coY"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{nT.class, "valid;reason;validatedAtMillis;proof", "coV", "coW", "coX", "coY"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{nT.class, "valid;reason;validatedAtMillis;proof", "coV", "coW", "coX", "coY"}, this, object);
    }

    public boolean Ao() {
        return this.coV;
    }

    public String hk() {
        return this.coW;
    }

    public long Ap() {
        return this.coX;
    }

    public String Aq() {
        return this.coY;
    }
}

