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

final class su
extends Record {
    private final Location cXb;
    private final double cXc;
    private final double cXd;

    su(Location location, double d2, double d3) {
        this.cXb = location;
        this.cXc = d2;
        this.cXd = d3;
    }

    su au(double d2) {
        return new su(this.cXb, this.cXc, d2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{su.class, "landing;baseScore;score", "cXb", "cXc", "cXd"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{su.class, "landing;baseScore;score", "cXb", "cXc", "cXd"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{su.class, "landing;baseScore;score", "cXb", "cXc", "cXd"}, this, object);
    }

    public Location Lh() {
        return this.cXb;
    }

    public double Li() {
        return this.cXc;
    }

    public double Dk() {
        return this.cXd;
    }
}

