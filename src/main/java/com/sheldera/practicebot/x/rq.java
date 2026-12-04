/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class rq
extends Record {
    private final UUID cPo;
    private final int cPp;
    private final int cPq;
    private final int cPr;
    private final UUID cPs;
    private final int cPt;
    private final int cPu;
    private final int cPv;

    rq(UUID uUID, int n2, int n3, int n4, UUID uUID2, int n5, int n6, int n7) {
        this.cPo = uUID;
        this.cPp = n2;
        this.cPq = n3;
        this.cPr = n4;
        this.cPs = uUID2;
        this.cPt = n5;
        this.cPu = n6;
        this.cPv = n7;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rq.class, "worldId;x;y;z;targetId;targetBlockX;targetBlockY;targetBlockZ", "cPo", "cPp", "cPq", "cPr", "cPs", "cPt", "cPu", "cPv"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rq.class, "worldId;x;y;z;targetId;targetBlockX;targetBlockY;targetBlockZ", "cPo", "cPp", "cPq", "cPr", "cPs", "cPt", "cPu", "cPv"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rq.class, "worldId;x;y;z;targetId;targetBlockX;targetBlockY;targetBlockZ", "cPo", "cPp", "cPq", "cPr", "cPs", "cPt", "cPu", "cPv"}, this, object);
    }

    public UUID Da() {
        return this.cPo;
    }

    public int Gp() {
        return this.cPp;
    }

    public int Gq() {
        return this.cPq;
    }

    public int Gr() {
        return this.cPr;
    }

    public UUID IR() {
        return this.cPs;
    }

    public int IS() {
        return this.cPt;
    }

    public int IT() {
        return this.cPu;
    }

    public int IU() {
        return this.cPv;
    }
}

