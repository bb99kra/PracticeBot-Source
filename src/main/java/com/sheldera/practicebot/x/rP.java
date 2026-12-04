/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class rP
extends Record {
    private final UUID cTd;
    private final int cTe;
    private final int cTf;
    private final int cTg;
    private final UUID cTh;
    private final int cTi;
    private final int cTj;
    private final int cTk;
    private final UUID cTl;
    private final int cTm;
    private final int cTn;
    private final int cTo;

    rP(UUID uUID, int n2, int n3, int n4, UUID uUID2, int n5, int n6, int n7, UUID uUID3, int n8, int n9, int n10) {
        this.cTd = uUID;
        this.cTe = n2;
        this.cTf = n3;
        this.cTg = n4;
        this.cTh = uUID2;
        this.cTi = n5;
        this.cTj = n6;
        this.cTk = n7;
        this.cTl = uUID3;
        this.cTm = n8;
        this.cTn = n9;
        this.cTo = n10;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rP.class, "worldId;landingX;landingY;landingZ;botId;botX;botY;botZ;targetId;targetX;targetY;targetZ", "cTd", "cTe", "cTf", "cTg", "cTh", "cTi", "cTj", "cTk", "cTl", "cTm", "cTn", "cTo"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rP.class, "worldId;landingX;landingY;landingZ;botId;botX;botY;botZ;targetId;targetX;targetY;targetZ", "cTd", "cTe", "cTf", "cTg", "cTh", "cTi", "cTj", "cTk", "cTl", "cTm", "cTn", "cTo"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rP.class, "worldId;landingX;landingY;landingZ;botId;botX;botY;botZ;targetId;targetX;targetY;targetZ", "cTd", "cTe", "cTf", "cTg", "cTh", "cTi", "cTj", "cTk", "cTl", "cTm", "cTn", "cTo"}, this, object);
    }

    public UUID Da() {
        return this.cTd;
    }

    public int JL() {
        return this.cTe;
    }

    public int JM() {
        return this.cTf;
    }

    public int JN() {
        return this.cTg;
    }

    public UUID Jd() {
        return this.cTh;
    }

    public int DJ() {
        return this.cTi;
    }

    public int DK() {
        return this.cTj;
    }

    public int DL() {
        return this.cTk;
    }

    public UUID IR() {
        return this.cTl;
    }

    public int DM() {
        return this.cTm;
    }

    public int DN() {
        return this.cTn;
    }

    public int DO() {
        return this.cTo;
    }
}

