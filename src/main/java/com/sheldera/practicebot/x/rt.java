/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class rt
extends Record {
    private final int cPI;
    private final long cPJ;
    private final UUID cPK;
    private final int cPL;
    private final int cPM;
    private final int cPN;
    private final int cPO;
    private final int cPP;

    rt(int n2, long l2, UUID uUID, int n3, int n4, int n5, int n6, int n7) {
        this.cPI = n2;
        this.cPJ = l2;
        this.cPK = uUID;
        this.cPL = n3;
        this.cPM = n4;
        this.cPN = n5;
        this.cPO = n6;
        this.cPP = n7;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rt.class, "tick;mutationEpoch;worldId;centerX;centerY;centerZ;radius;verticalRadius", "cPI", "cPJ", "cPK", "cPL", "cPM", "cPN", "cPO", "cPP"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rt.class, "tick;mutationEpoch;worldId;centerX;centerY;centerZ;radius;verticalRadius", "cPI", "cPJ", "cPK", "cPL", "cPM", "cPN", "cPO", "cPP"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rt.class, "tick;mutationEpoch;worldId;centerX;centerY;centerZ;radius;verticalRadius", "cPI", "cPJ", "cPK", "cPL", "cPM", "cPN", "cPO", "cPP"}, this, object);
    }

    public int IO() {
        return this.cPI;
    }

    public long IW() {
        return this.cPJ;
    }

    public UUID Da() {
        return this.cPK;
    }

    public int IX() {
        return this.cPL;
    }

    public int Ja() {
        return this.cPM;
    }

    public int IY() {
        return this.cPN;
    }

    public int IV() {
        return this.cPO;
    }

    public int Ig() {
        return this.cPP;
    }
}

