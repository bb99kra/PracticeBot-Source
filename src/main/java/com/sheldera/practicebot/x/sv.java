/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class sv
extends Record {
    private final int cXe;
    private final int cXf;
    private final int cXg;

    sv(int n2, int n3, int n4) {
        this.cXe = n2;
        this.cXf = n3;
        this.cXg = n4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sv.class, "x;y;z", "cXe", "cXf", "cXg"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sv.class, "x;y;z", "cXe", "cXf", "cXg"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sv.class, "x;y;z", "cXe", "cXf", "cXg"}, this, object);
    }

    public int Gp() {
        return this.cXe;
    }

    public int Gq() {
        return this.cXf;
    }

    public int Gr() {
        return this.cXg;
    }
}

