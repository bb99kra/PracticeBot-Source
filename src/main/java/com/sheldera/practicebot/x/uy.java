/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class uy
extends Record {
    private final String dpV;
    private final String dpW;
    private final String dpX;
    private final String dpY;

    uy(String string, String string2, String string3, String string4) {
        this.dpV = string;
        this.dpW = string2;
        this.dpX = string3;
        this.dpY = string4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{uy.class, "digest;watermark;signature;signedData", "dpV", "dpW", "dpX", "dpY"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{uy.class, "digest;watermark;signature;signedData", "dpV", "dpW", "dpX", "dpY"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{uy.class, "digest;watermark;signature;signedData", "dpV", "dpW", "dpX", "dpY"}, this, object);
    }

    public String On() {
        return this.dpV;
    }

    public String Oo() {
        return this.dpW;
    }

    public String signature() {
        return this.dpX;
    }

    public String Op() {
        return this.dpY;
    }
}

