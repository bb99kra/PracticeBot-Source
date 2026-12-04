/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

final class vD
extends Record {
    private final Block dDl;
    private final Location dDm;
    private final Vector dDn;
    private final int dDo;
    private final boolean dDp;

    vD(Block block, Location location, Vector vector, int n2, boolean bl2) {
        this.dDl = block;
        this.dDm = location;
        this.dDn = vector;
        this.dDo = n2;
        this.dDp = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vD.class, "landing;takeoff;launchVelocity;flightTicks;jump", "dDl", "dDm", "dDn", "dDo", "dDp"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vD.class, "landing;takeoff;launchVelocity;flightTicks;jump", "dDl", "dDm", "dDn", "dDo", "dDp"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vD.class, "landing;takeoff;launchVelocity;flightTicks;jump", "dDl", "dDm", "dDn", "dDo", "dDp"}, this, object);
    }

    public Block QW() {
        return this.dDl;
    }

    public Location QX() {
        return this.dDm;
    }

    public Vector QY() {
        return this.dDn;
    }

    public int QZ() {
        return this.dDo;
    }

    public boolean NL() {
        return this.dDp;
    }
}

