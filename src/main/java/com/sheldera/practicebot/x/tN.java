/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.util.BoundingBox
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.util.BoundingBox;

final class tN
extends Record {
    private final Block dnx;
    final BoundingBox dny;
    private final Location dnz;

    tN(Block block, BoundingBox boundingBox, Location location) {
        this.dnx = block;
        this.dny = boundingBox;
        this.dnz = location;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tN.class, "block;box;impactLocation", "dnx", "dny", "dnz"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tN.class, "block;box;impactLocation", "dnx", "dny", "dnz"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tN.class, "block;box;impactLocation", "dnx", "dny", "dnz"}, this, object);
    }

    public Block JI() {
        return this.dnx;
    }

    public BoundingBox NC() {
        return this.dny;
    }

    public Location Np() {
        return this.dnz;
    }
}

