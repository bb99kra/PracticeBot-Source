/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class sy
extends Record {
    private final UUID cXH;
    private final UUID cXI;
    private final int cXJ;
    private final int cXK;
    private final int cXL;
    private final int cXM;
    private final int cXN;
    private final int cXO;
    private final boolean cXP;
    private final int cXQ;

    sy(UUID uUID, UUID uUID2, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl2, int n8) {
        this.cXH = uUID;
        this.cXI = uUID2;
        this.cXJ = n2;
        this.cXK = n3;
        this.cXL = n4;
        this.cXM = n5;
        this.cXN = n6;
        this.cXO = n7;
        this.cXP = bl2;
        this.cXQ = n8;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sy.class, "worldId;targetId;targetX;targetY;targetZ;targetVelX;targetVelY;targetVelZ;targetOnGround;maxTicks", "cXH", "cXI", "cXJ", "cXK", "cXL", "cXM", "cXN", "cXO", "cXP", "cXQ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sy.class, "worldId;targetId;targetX;targetY;targetZ;targetVelX;targetVelY;targetVelZ;targetOnGround;maxTicks", "cXH", "cXI", "cXJ", "cXK", "cXL", "cXM", "cXN", "cXO", "cXP", "cXQ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sy.class, "worldId;targetId;targetX;targetY;targetZ;targetVelX;targetVelY;targetVelZ;targetOnGround;maxTicks", "cXH", "cXI", "cXJ", "cXK", "cXL", "cXM", "cXN", "cXO", "cXP", "cXQ"}, this, object);
    }

    public UUID Da() {
        return this.cXH;
    }

    public UUID IR() {
        return this.cXI;
    }

    public int DM() {
        return this.cXJ;
    }

    public int DN() {
        return this.cXK;
    }

    public int DO() {
        return this.cXL;
    }

    public int Ln() {
        return this.cXM;
    }

    public int Lo() {
        return this.cXN;
    }

    public int Lp() {
        return this.cXO;
    }

    public boolean Lq() {
        return this.cXP;
    }

    public int Lr() {
        return this.cXQ;
    }
}

