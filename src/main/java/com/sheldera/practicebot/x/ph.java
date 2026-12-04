/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class ph
extends Record {
    private final pO cDG;
    private final int cDH;

    ph(pO pO2, int n2) {
        this.cDG = pO2;
        this.cDH = n2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ph.class, "technique;score", "cDG", "cDH"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ph.class, "technique;score", "cDG", "cDH"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ph.class, "technique;score", "cDG", "cDH"}, this, object);
    }

    public pO EC() {
        return this.cDG;
    }

    public int EO() {
        return this.cDH;
    }
}

