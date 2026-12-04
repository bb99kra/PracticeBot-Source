/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.Location;

final class oU
extends Record {
    final Location cCM;
    final double cCN;
    private final boolean cCO;

    oU(Location location, double d2, boolean bl2) {
        this.cCM = location;
        this.cCN = d2;
        this.cCO = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{oU.class, "location;score;owned", "cCM", "cCN", "cCO"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{oU.class, "location;score;owned", "cCM", "cCN", "cCO"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{oU.class, "location;score;owned", "cCM", "cCN", "cCO"}, this, object);
    }

    public Location DY() {
        return this.cCM;
    }

    public double Dk() {
        return this.cCN;
    }

    public boolean DZ() {
        return this.cCO;
    }
}

