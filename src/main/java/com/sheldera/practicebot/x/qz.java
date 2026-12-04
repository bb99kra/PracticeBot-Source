/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class qz
extends Record {
    private final int cJP;
    private final int cJQ;

    qz(int n2, int n3) {
        this.cJP = n2;
        this.cJQ = n3;
    }

    int Hb() {
        return this.cJP + this.cJQ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qz.class, "npcs;nameplates", "cJP", "cJQ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qz.class, "npcs;nameplates", "cJP", "cJQ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qz.class, "npcs;nameplates", "cJP", "cJQ"}, this, object);
    }

    public int Hc() {
        return this.cJP;
    }

    public int Hd() {
        return this.cJQ;
    }
}

