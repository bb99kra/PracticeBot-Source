/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class rx
extends Record {
    private final int cQc;
    private final UUID cQd;
    private final int cQe;
    private final int cQf;
    private final int cQg;
    private final UUID cQh;
    private final UUID cQi;
    private final int cQj;
    private final int cQk;
    private final int cQl;
    private final int cQm;
    private final int cQn;
    private final int cQo;

    rx(int n2, UUID uUID, int n3, int n4, int n5, UUID uUID2, UUID uUID3, int n6, int n7, int n8, int n9, int n10, int n11) {
        this.cQc = n2;
        this.cQd = uUID;
        this.cQe = n3;
        this.cQf = n4;
        this.cQg = n5;
        this.cQh = uUID2;
        this.cQi = uUID3;
        this.cQj = n6;
        this.cQk = n7;
        this.cQl = n8;
        this.cQm = n9;
        this.cQn = n10;
        this.cQo = n11;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rx.class, "tick;worldId;x;y;z;botId;targetId;botBlockX;botBlockY;botBlockZ;targetBlockX;targetBlockY;targetBlockZ", "cQc", "cQd", "cQe", "cQf", "cQg", "cQh", "cQi", "cQj", "cQk", "cQl", "cQm", "cQn", "cQo"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rx.class, "tick;worldId;x;y;z;botId;targetId;botBlockX;botBlockY;botBlockZ;targetBlockX;targetBlockY;targetBlockZ", "cQc", "cQd", "cQe", "cQf", "cQg", "cQh", "cQi", "cQj", "cQk", "cQl", "cQm", "cQn", "cQo"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rx.class, "tick;worldId;x;y;z;botId;targetId;botBlockX;botBlockY;botBlockZ;targetBlockX;targetBlockY;targetBlockZ", "cQc", "cQd", "cQe", "cQf", "cQg", "cQh", "cQi", "cQj", "cQk", "cQl", "cQm", "cQn", "cQo"}, this, object);
    }

    public int IO() {
        return this.cQc;
    }

    public UUID Da() {
        return this.cQd;
    }

    public int Gp() {
        return this.cQe;
    }

    public int Gq() {
        return this.cQf;
    }

    public int Gr() {
        return this.cQg;
    }

    public UUID Jd() {
        return this.cQh;
    }

    public UUID IR() {
        return this.cQi;
    }

    public int Je() {
        return this.cQj;
    }

    public int Jf() {
        return this.cQk;
    }

    public int Jg() {
        return this.cQl;
    }

    public int IS() {
        return this.cQm;
    }

    public int IT() {
        return this.cQn;
    }

    public int IU() {
        return this.cQo;
    }
}

