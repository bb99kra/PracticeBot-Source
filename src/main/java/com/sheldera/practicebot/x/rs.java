/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class rs
extends Record {
    private final int cPB;
    private final long cPC;
    private final UUID cPD;
    private final int cPE;
    private final int cPF;
    private final int cPG;
    private final int cPH;

    rs(int n2, long l2, UUID uUID, int n3, int n4, int n5, int n6) {
        this.cPB = n2;
        this.cPC = l2;
        this.cPD = uUID;
        this.cPE = n3;
        this.cPF = n4;
        this.cPG = n5;
        this.cPH = n6;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rs.class, "tick;mutationEpoch;worldId;centerX;centerZ;radius;yLevel", "cPB", "cPC", "cPD", "cPE", "cPF", "cPG", "cPH"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rs.class, "tick;mutationEpoch;worldId;centerX;centerZ;radius;yLevel", "cPB", "cPC", "cPD", "cPE", "cPF", "cPG", "cPH"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rs.class, "tick;mutationEpoch;worldId;centerX;centerZ;radius;yLevel", "cPB", "cPC", "cPD", "cPE", "cPF", "cPG", "cPH"}, this, object);
    }

    public int IO() {
        return this.cPB;
    }

    public long IW() {
        return this.cPC;
    }

    public UUID Da() {
        return this.cPD;
    }

    public int IX() {
        return this.cPE;
    }

    public int IY() {
        return this.cPF;
    }

    public int IV() {
        return this.cPG;
    }

    public int IZ() {
        return this.cPH;
    }
}

