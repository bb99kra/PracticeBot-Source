/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;
import org.bukkit.Location;

final class qt
extends Record {
    private final String cIQ;
    private final String cIR;
    private final String cIS;
    private final String cIT;
    private final boolean cIU;
    private final boolean cIV;
    private final boolean cIW;
    private final UUID cIX;
    private final Location cIY;
    private final boolean cIZ;
    private final boolean cJa;
    private final boolean cJb;
    private final boolean cJc;
    private final double cJd;
    private final boolean cJe;
    private final boolean cJf;
    private final boolean cJg;
    private final boolean cJh;
    private final int cJi;
    private final long cJj;
    private final long cJk;

    qt(String string, String string2, String string3, String string4, boolean bl2, boolean bl3, boolean bl4, UUID uUID, Location location, boolean bl5, boolean bl6, boolean bl7, boolean bl8, double d2, boolean bl9, boolean bl10, boolean bl11, boolean bl12, int n2, long l2, long l3) {
        this.cIQ = string;
        this.cIR = string2;
        this.cIS = string3;
        this.cIT = string4;
        this.cIU = bl2;
        this.cIV = bl3;
        this.cIW = bl4;
        this.cIX = uUID;
        this.cIY = location;
        this.cIZ = bl5;
        this.cJa = bl6;
        this.cJb = bl7;
        this.cJc = bl8;
        this.cJd = d2;
        this.cJe = bl9;
        this.cJf = bl10;
        this.cJg = bl11;
        this.cJh = bl12;
        this.cJi = n2;
        this.cJj = l2;
        this.cJk = l3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qt.class, "label;state;type;template;navigating;stopped;frozen;target;location;onGround;inWater;swimming;gliding;speed;blocking;knockback;crit;consumable;stuckTicks;lastAttackMillis;warmupTicks", "cIQ", "cIR", "cIS", "cIT", "cIU", "cIV", "cIW", "cIX", "cIY", "cIZ", "cJa", "cJb", "cJc", "cJd", "cJe", "cJf", "cJg", "cJh", "cJi", "cJj", "cJk"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qt.class, "label;state;type;template;navigating;stopped;frozen;target;location;onGround;inWater;swimming;gliding;speed;blocking;knockback;crit;consumable;stuckTicks;lastAttackMillis;warmupTicks", "cIQ", "cIR", "cIS", "cIT", "cIU", "cIV", "cIW", "cIX", "cIY", "cIZ", "cJa", "cJb", "cJc", "cJd", "cJe", "cJf", "cJg", "cJh", "cJi", "cJj", "cJk"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qt.class, "label;state;type;template;navigating;stopped;frozen;target;location;onGround;inWater;swimming;gliding;speed;blocking;knockback;crit;consumable;stuckTicks;lastAttackMillis;warmupTicks", "cIQ", "cIR", "cIS", "cIT", "cIU", "cIV", "cIW", "cIX", "cIY", "cIZ", "cJa", "cJb", "cJc", "cJd", "cJe", "cJf", "cJg", "cJh", "cJi", "cJj", "cJk"}, this, object);
    }

    public String GD() {
        return this.cIQ;
    }

    public String GE() {
        return this.cIR;
    }

    public String fX() {
        return this.cIS;
    }

    public String GF() {
        return this.cIT;
    }

    public boolean GG() {
        return this.cIU;
    }

    public boolean GH() {
        return this.cIV;
    }

    public boolean frozen() {
        return this.cIW;
    }

    public UUID GI() {
        return this.cIX;
    }

    public Location DY() {
        return this.cIY;
    }

    public boolean Ga() {
        return this.cIZ;
    }

    public boolean GJ() {
        return this.cJa;
    }

    public boolean GK() {
        return this.cJb;
    }

    public boolean GL() {
        return this.cJc;
    }

    public double GM() {
        return this.cJd;
    }

    public boolean GN() {
        return this.cJe;
    }

    public boolean GO() {
        return this.cJf;
    }

    public boolean GP() {
        return this.cJg;
    }

    public boolean GQ() {
        return this.cJh;
    }

    public int GR() {
        return this.cJi;
    }

    public long GS() {
        return this.cJj;
    }

    public long warmupTicks() {
        return this.cJk;
    }
}

