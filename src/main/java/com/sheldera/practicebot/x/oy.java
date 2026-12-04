/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class oy
extends Record {
    private final long cxd;
    private final UUID cxe;
    private final int cxf;

    oy(long l2, UUID uUID, int n2) {
        this.cxd = l2;
        this.cxe = uUID;
        this.cxf = n2;
    }

    oy cv(int n2) {
        return new oy(this.cxd, this.cxe, n2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{oy.class, "endsAt;viewerId;lastShownSecond", "cxd", "cxe", "cxf"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{oy.class, "endsAt;viewerId;lastShownSecond", "cxd", "cxe", "cxf"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{oy.class, "endsAt;viewerId;lastShownSecond", "cxd", "cxe", "cxf"}, this, object);
    }

    public long Df() {
        return this.cxd;
    }

    public UUID gE() {
        return this.cxe;
    }

    public int Dg() {
        return this.cxf;
    }
}

