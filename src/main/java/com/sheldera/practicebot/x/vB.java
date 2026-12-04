/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class vB
extends Record {
    private final int dDj;
    private final int dDk;

    vB(int n2, int n3) {
        this.dDj = n2;
        this.dDk = n3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vB.class, "x;z", "dDj", "dDk"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vB.class, "x;z", "dDj", "dDk"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vB.class, "x;z", "dDj", "dDk"}, this, object);
    }

    public int Gp() {
        return this.dDj;
    }

    public int Gr() {
        return this.dDk;
    }
}

