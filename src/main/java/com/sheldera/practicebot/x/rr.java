/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class rr
extends Record {
    private final UUID cPw;
    private final int cPx;
    private final int cPy;
    private final int cPz;
    private final int cPA;

    rr(UUID uUID, int n2, int n3, int n4, int n5) {
        this.cPw = uUID;
        this.cPx = n2;
        this.cPy = n3;
        this.cPz = n4;
        this.cPA = n5;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rr.class, "worldId;x;y;z;radius", "cPw", "cPx", "cPy", "cPz", "cPA"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rr.class, "worldId;x;y;z;radius", "cPw", "cPx", "cPy", "cPz", "cPA"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rr.class, "worldId;x;y;z;radius", "cPw", "cPx", "cPy", "cPz", "cPA"}, this, object);
    }

    public UUID Da() {
        return this.cPw;
    }

    public int Gp() {
        return this.cPx;
    }

    public int Gq() {
        return this.cPy;
    }

    public int Gr() {
        return this.cPz;
    }

    public int IV() {
        return this.cPA;
    }
}

