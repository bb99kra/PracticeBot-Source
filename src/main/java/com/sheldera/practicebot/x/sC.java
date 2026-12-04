/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class sC
extends Record {
    private final UUID cYg;
    private final UUID cYh;
    private final int cYi;
    private final int cYj;
    private final int cYk;
    private final int cYl;

    sC(UUID uUID, UUID uUID2, int n2, int n3, int n4, int n5) {
        this.cYg = uUID;
        this.cYh = uUID2;
        this.cYi = n2;
        this.cYj = n3;
        this.cYk = n4;
        this.cYl = n5;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sC.class, "worldId;targetId;targetX;targetY;targetZ;scanDepth", "cYg", "cYh", "cYi", "cYj", "cYk", "cYl"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sC.class, "worldId;targetId;targetX;targetY;targetZ;scanDepth", "cYg", "cYh", "cYi", "cYj", "cYk", "cYl"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sC.class, "worldId;targetId;targetX;targetY;targetZ;scanDepth", "cYg", "cYh", "cYi", "cYj", "cYk", "cYl"}, this, object);
    }

    public UUID Da() {
        return this.cYg;
    }

    public UUID IR() {
        return this.cYh;
    }

    public int DM() {
        return this.cYi;
    }

    public int DN() {
        return this.cYj;
    }

    public int DO() {
        return this.cYk;
    }

    public int Lv() {
        return this.cYl;
    }
}

