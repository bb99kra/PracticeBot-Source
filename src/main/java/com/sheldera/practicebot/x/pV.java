/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class pV
extends Record {
    private final UUID cGa;
    private final int cGb;
    private final int cGc;

    pV(UUID uUID, int n2, int n3) {
        this.cGa = uUID;
        this.cGb = n2;
        this.cGc = n3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pV.class, "worldId;x;z", "cGa", "cGb", "cGc"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pV.class, "worldId;x;z", "cGa", "cGb", "cGc"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pV.class, "worldId;x;z", "cGa", "cGb", "cGc"}, this, object);
    }

    public UUID Da() {
        return this.cGa;
    }

    public int Gp() {
        return this.cGb;
    }

    public int Gr() {
        return this.cGc;
    }
}

