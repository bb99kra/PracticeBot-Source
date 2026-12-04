/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.util.Vector;

final class vM
extends Record {
    private final long dDH;
    private final Location dDI;
    private final Location dDJ;
    private final boolean dDK;
    private final boolean dDL;
    private final boolean dDM;
    private final boolean dDN;
    private final boolean dDO;
    private final Material dDP;
    private final Material dDQ;
    private final boolean dDR;
    private final boolean dDS;
    private final Vector dDT;

    vM(long l2, Location location, Location location2, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, Material material, Material material2, boolean bl7, boolean bl8, Vector vector) {
        this.dDH = l2;
        this.dDI = location;
        this.dDJ = location2;
        this.dDK = bl2;
        this.dDL = bl3;
        this.dDM = bl4;
        this.dDN = bl5;
        this.dDO = bl6;
        this.dDP = material;
        this.dDQ = material2;
        this.dDR = bl7;
        this.dDS = bl8;
        this.dDT = vector;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vM.class, "capturedAt;feet;eye;sprinting;blocking;onGround;visible;burning;activeItem;mainHand;chargedCrossbow;piercingCrossbow;facing", "dDH", "dDI", "dDJ", "dDK", "dDL", "dDM", "dDN", "dDO", "dDP", "dDQ", "dDR", "dDS", "dDT"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vM.class, "capturedAt;feet;eye;sprinting;blocking;onGround;visible;burning;activeItem;mainHand;chargedCrossbow;piercingCrossbow;facing", "dDH", "dDI", "dDJ", "dDK", "dDL", "dDM", "dDN", "dDO", "dDP", "dDQ", "dDR", "dDS", "dDT"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vM.class, "capturedAt;feet;eye;sprinting;blocking;onGround;visible;burning;activeItem;mainHand;chargedCrossbow;piercingCrossbow;facing", "dDH", "dDI", "dDJ", "dDK", "dDL", "dDM", "dDN", "dDO", "dDP", "dDQ", "dDR", "dDS", "dDT"}, this, object);
    }

    public long Rc() {
        return this.dDH;
    }

    public Location Rd() {
        return this.dDI;
    }

    public Location Re() {
        return this.dDJ;
    }

    public boolean Rf() {
        return this.dDK;
    }

    public boolean GN() {
        return this.dDL;
    }

    public boolean Ga() {
        return this.dDM;
    }

    public boolean Rg() {
        return this.dDN;
    }

    public boolean Rh() {
        return this.dDO;
    }

    public Material Ri() {
        return this.dDP;
    }

    public Material Rj() {
        return this.dDQ;
    }

    public boolean EM() {
        return this.dDR;
    }

    public boolean Rk() {
        return this.dDS;
    }

    public Vector Rl() {
        return this.dDT;
    }
}

