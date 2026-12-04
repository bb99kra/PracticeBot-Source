/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class sx
extends Record {
    private final UUID cXv;
    private final int cXw;
    private final int cXx;
    private final int cXy;
    private final UUID cXz;
    private final int cXA;
    private final int cXB;
    private final int cXC;
    private final int cXD;
    private final int cXE;
    private final int cXF;
    private final boolean cXG;

    sx(UUID uUID, int n2, int n3, int n4, UUID uUID2, int n5, int n6, int n7, int n8, int n9, int n10, boolean bl2) {
        this.cXv = uUID;
        this.cXw = n2;
        this.cXx = n3;
        this.cXy = n4;
        this.cXz = uUID2;
        this.cXA = n5;
        this.cXB = n6;
        this.cXC = n7;
        this.cXD = n8;
        this.cXE = n9;
        this.cXF = n10;
        this.cXG = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sx.class, "worldId;fromX;fromY;fromZ;targetId;targetX;targetY;targetZ;targetVelX;targetVelY;targetVelZ;targetOnGround", "cXv", "cXw", "cXx", "cXy", "cXz", "cXA", "cXB", "cXC", "cXD", "cXE", "cXF", "cXG"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sx.class, "worldId;fromX;fromY;fromZ;targetId;targetX;targetY;targetZ;targetVelX;targetVelY;targetVelZ;targetOnGround", "cXv", "cXw", "cXx", "cXy", "cXz", "cXA", "cXB", "cXC", "cXD", "cXE", "cXF", "cXG"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sx.class, "worldId;fromX;fromY;fromZ;targetId;targetX;targetY;targetZ;targetVelX;targetVelY;targetVelZ;targetOnGround", "cXv", "cXw", "cXx", "cXy", "cXz", "cXA", "cXB", "cXC", "cXD", "cXE", "cXF", "cXG"}, this, object);
    }

    public UUID Da() {
        return this.cXv;
    }

    public int Lk() {
        return this.cXw;
    }

    public int Ll() {
        return this.cXx;
    }

    public int Lm() {
        return this.cXy;
    }

    public UUID IR() {
        return this.cXz;
    }

    public int DM() {
        return this.cXA;
    }

    public int DN() {
        return this.cXB;
    }

    public int DO() {
        return this.cXC;
    }

    public int Ln() {
        return this.cXD;
    }

    public int Lo() {
        return this.cXE;
    }

    public int Lp() {
        return this.cXF;
    }

    public boolean Lq() {
        return this.cXG;
    }
}

