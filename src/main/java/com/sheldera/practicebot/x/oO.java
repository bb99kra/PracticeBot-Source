/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.util.BoundingBox
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pM;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.Location;
import org.bukkit.util.BoundingBox;

final class oO
extends Record {
    final Location czs;
    final Location czt;
    final BoundingBox czu;
    final Location czv;
    final BoundingBox czw;
    final pM czx;

    oO(Location location, Location location2, BoundingBox boundingBox, Location location3, BoundingBox boundingBox2, pM pM2) {
        this.czs = location;
        this.czt = location2;
        this.czu = boundingBox;
        this.czv = location3;
        this.czw = boundingBox2;
        this.czx = pM2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{oO.class, "botLocation;botEye;botBounds;targetLocation;targetBounds;prediction", "czs", "czt", "czu", "czv", "czw", "czx"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{oO.class, "botLocation;botEye;botBounds;targetLocation;targetBounds;prediction", "czs", "czt", "czu", "czv", "czw", "czx"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{oO.class, "botLocation;botEye;botBounds;targetLocation;targetBounds;prediction", "czs", "czt", "czu", "czv", "czw", "czx"}, this, object);
    }

    public Location DD() {
        return this.czs;
    }

    public Location DE() {
        return this.czt;
    }

    public BoundingBox DF() {
        return this.czu;
    }

    public Location DG() {
        return this.czv;
    }

    public BoundingBox DH() {
        return this.czw;
    }

    public pM DI() {
        return this.czx;
    }
}

