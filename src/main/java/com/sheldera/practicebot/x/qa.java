/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class qa
extends Record {
    private final int cGt;
    private final float cGu;

    public qa(int n2, float f2) {
        this.cGt = n2;
        this.cGu = f2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qa.class, "foodLevel;saturation", "cGt", "cGu"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qa.class, "foodLevel;saturation", "cGt", "cGu"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qa.class, "foodLevel;saturation", "cGt", "cGu"}, this, object);
    }

    public int Gt() {
        return this.cGt;
    }

    public float Gu() {
        return this.cGu;
    }
}

