/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class sP
extends Record {
    private final UUID cZp;
    private final int cZq;
    private final int cZr;
    private final int cZs;

    sP(UUID uUID, int n2, int n3, int n4) {
        this.cZp = uUID;
        this.cZq = n2;
        this.cZr = n3;
        this.cZs = n4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sP.class, "worldId;x;y;z", "cZp", "cZq", "cZr", "cZs"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sP.class, "worldId;x;y;z", "cZp", "cZq", "cZr", "cZs"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sP.class, "worldId;x;y;z", "cZp", "cZq", "cZr", "cZs"}, this, object);
    }

    public UUID Da() {
        return this.cZp;
    }

    public int Gp() {
        return this.cZq;
    }

    public int Gq() {
        return this.cZr;
    }

    public int Gr() {
        return this.cZs;
    }
}

