/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class tQ
extends Record {
    private final float dnG;
    private final float dnH;

    tQ(float f2, float f3) {
        this.dnG = f2;
        this.dnH = f3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tQ.class, "yaw;pitch", "dnG", "dnH"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tQ.class, "yaw;pitch", "dnG", "dnH"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tQ.class, "yaw;pitch", "dnG", "dnH"}, this, object);
    }

    public float yaw() {
        return this.dnG;
    }

    public float pitch() {
        return this.dnH;
    }
}

