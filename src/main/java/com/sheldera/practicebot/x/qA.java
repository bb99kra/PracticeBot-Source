/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class qA
extends Record {
    private final String cJR;
    private final long cJS;

    qA(String string, long l2) {
        this.cJR = string;
        this.cJS = l2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qA.class, "scope;expiresAt", "cJR", "cJS"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qA.class, "scope;expiresAt", "cJR", "cJS"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qA.class, "scope;expiresAt", "cJR", "cJS"}, this, object);
    }

    public String He() {
        return this.cJR;
    }

    public long Fp() {
        return this.cJS;
    }
}

