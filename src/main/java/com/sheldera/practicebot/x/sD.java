/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class sD
extends Record {
    private final UUID cYm;
    private final UUID cYn;
    private final int cYo;
    private final int cYp;
    private final int cYq;
    private final int cYr;
    private final int cYs;
    private final int cYt;
    private final boolean cYu;
    private final int cYv;

    sD(UUID uUID, UUID uUID2, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl2, int n8) {
        this.cYm = uUID;
        this.cYn = uUID2;
        this.cYo = n2;
        this.cYp = n3;
        this.cYq = n4;
        this.cYr = n5;
        this.cYs = n6;
        this.cYt = n7;
        this.cYu = bl2;
        this.cYv = n8;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sD.class, "worldId;targetId;targetX;targetY;targetZ;targetVelX;targetVelY;targetVelZ;targetOnGround;ticks", "cYm", "cYn", "cYo", "cYp", "cYq", "cYr", "cYs", "cYt", "cYu", "cYv"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sD.class, "worldId;targetId;targetX;targetY;targetZ;targetVelX;targetVelY;targetVelZ;targetOnGround;ticks", "cYm", "cYn", "cYo", "cYp", "cYq", "cYr", "cYs", "cYt", "cYu", "cYv"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sD.class, "worldId;targetId;targetX;targetY;targetZ;targetVelX;targetVelY;targetVelZ;targetOnGround;ticks", "cYm", "cYn", "cYo", "cYp", "cYq", "cYr", "cYs", "cYt", "cYu", "cYv"}, this, object);
    }

    public UUID Da() {
        return this.cYm;
    }

    public UUID IR() {
        return this.cYn;
    }

    public int DM() {
        return this.cYo;
    }

    public int DN() {
        return this.cYp;
    }

    public int DO() {
        return this.cYq;
    }

    public int Ln() {
        return this.cYr;
    }

    public int Lo() {
        return this.cYs;
    }

    public int Lp() {
        return this.cYt;
    }

    public boolean Lq() {
        return this.cYu;
    }

    public int Lw() {
        return this.cYv;
    }
}

