/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class oP
extends Record {
    private final UUID czy;
    private final int czz;
    private final int czA;
    private final int czB;
    private final int czC;
    private final int czD;
    private final int czE;
    private final int czF;
    private final int czG;
    private final int czH;
    private final int czI;
    private final boolean czJ;
    private final long czK;

    oP(UUID uUID, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, boolean bl2, long l2) {
        this.czy = uUID;
        this.czz = n2;
        this.czA = n3;
        this.czB = n4;
        this.czC = n5;
        this.czD = n6;
        this.czE = n7;
        this.czF = n8;
        this.czG = n9;
        this.czH = n10;
        this.czI = n11;
        this.czJ = bl2;
        this.czK = l2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{oP.class, "worldId;botX;botY;botZ;targetX;targetY;targetZ;targetVelocityX;targetVelocityY;targetVelocityZ;strafeDirection;holePlanning;mutationStamp", "czy", "czz", "czA", "czB", "czC", "czD", "czE", "czF", "czG", "czH", "czI", "czJ", "czK"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{oP.class, "worldId;botX;botY;botZ;targetX;targetY;targetZ;targetVelocityX;targetVelocityY;targetVelocityZ;strafeDirection;holePlanning;mutationStamp", "czy", "czz", "czA", "czB", "czC", "czD", "czE", "czF", "czG", "czH", "czI", "czJ", "czK"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{oP.class, "worldId;botX;botY;botZ;targetX;targetY;targetZ;targetVelocityX;targetVelocityY;targetVelocityZ;strafeDirection;holePlanning;mutationStamp", "czy", "czz", "czA", "czB", "czC", "czD", "czE", "czF", "czG", "czH", "czI", "czJ", "czK"}, this, object);
    }

    public UUID Da() {
        return this.czy;
    }

    public int DJ() {
        return this.czz;
    }

    public int DK() {
        return this.czA;
    }

    public int DL() {
        return this.czB;
    }

    public int DM() {
        return this.czC;
    }

    public int DN() {
        return this.czD;
    }

    public int DO() {
        return this.czE;
    }

    public int DP() {
        return this.czF;
    }

    public int DQ() {
        return this.czG;
    }

    public int DR() {
        return this.czH;
    }

    public int DS() {
        return this.czI;
    }

    public boolean DT() {
        return this.czJ;
    }

    public long DU() {
        return this.czK;
    }
}

