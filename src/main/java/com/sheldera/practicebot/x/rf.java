/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class rf
extends Record {
    private final UUID cNt;
    private final int cNu;
    private final int cNv;
    private final int cNw;
    private final int cNx;
    private final int cNy;

    rf(UUID uUID, int n2, int n3, int n4, int n5, int n6) {
        this.cNt = uUID;
        this.cNu = n2;
        this.cNv = n3;
        this.cNw = n4;
        this.cNx = n5;
        this.cNy = n6;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rf.class, "worldId;x;y;z;horizontalRadius;verticalRadius", "cNt", "cNu", "cNv", "cNw", "cNx", "cNy"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rf.class, "worldId;x;y;z;horizontalRadius;verticalRadius", "cNt", "cNu", "cNv", "cNw", "cNx", "cNy"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rf.class, "worldId;x;y;z;horizontalRadius;verticalRadius", "cNt", "cNu", "cNv", "cNw", "cNx", "cNy"}, this, object);
    }

    public UUID Da() {
        return this.cNt;
    }

    public int Gp() {
        return this.cNu;
    }

    public int Gq() {
        return this.cNv;
    }

    public int Gr() {
        return this.cNw;
    }

    public int If() {
        return this.cNx;
    }

    public int Ig() {
        return this.cNy;
    }
}

