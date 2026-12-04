/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class ri
extends Record {
    private final UUID cND;
    private final int cNE;
    private final int cNF;
    private final int cNG;

    ri(UUID uUID, int n2, int n3, int n4) {
        this.cND = uUID;
        this.cNE = n2;
        this.cNF = n3;
        this.cNG = n4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ri.class, "worldId;x;y;z", "cND", "cNE", "cNF", "cNG"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ri.class, "worldId;x;y;z", "cND", "cNE", "cNF", "cNG"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ri.class, "worldId;x;y;z", "cND", "cNE", "cNF", "cNG"}, this, object);
    }

    public UUID Da() {
        return this.cND;
    }

    public int Gp() {
        return this.cNE;
    }

    public int Gq() {
        return this.cNF;
    }

    public int Gr() {
        return this.cNG;
    }
}

