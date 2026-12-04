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

final class tD
extends Record {
    final Block dlf;
    final Location dlg;

    tD(Block block, Location location) {
        this.dlf = block;
        this.dlg = location;
    }

    double No() {
        BoundingBox boundingBox = this.dlf == null ? null : this.dlf.getBoundingBox();
        return boundingBox == null ? Double.POSITIVE_INFINITY : boundingBox.getMinY() - 1.8 - 0.04;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tD.class, "block;impactLocation", "dlf", "dlg"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tD.class, "block;impactLocation", "dlf", "dlg"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tD.class, "block;impactLocation", "dlf", "dlg"}, this, object);
    }

    public Block JI() {
        return this.dlf;
    }

    public Location Np() {
        return this.dlg;
    }
}

