/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class ok
extends Record {
    final String cvw;
    final String cvx;
    final String cvy;
    private final boolean cvz;

    ok(String string, String string2, String string3, boolean bl2) {
        this.cvw = string;
        this.cvx = string2;
        this.cvy = string3;
        this.cvz = bl2;
    }

    boolean CI() {
        return this.cvx != null && !this.cvx.isBlank() && this.cvy != null;
    }

    static ok da(String string) {
        return new ok(string, null, null, false);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ok.class, "skinName;texture;signature;resolveByName", "cvw", "cvx", "cvy", "cvz"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ok.class, "skinName;texture;signature;resolveByName", "cvw", "cvx", "cvy", "cvz"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ok.class, "skinName;texture;signature;resolveByName", "cvw", "cvx", "cvy", "cvz"}, this, object);
    }

    public String CJ() {
        return this.cvw;
    }

    public String texture() {
        return this.cvx;
    }

    public String signature() {
        return this.cvy;
    }

    public boolean CK() {
        return this.cvz;
    }
}

