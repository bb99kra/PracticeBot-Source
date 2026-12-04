/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.util.Vector;

final class oL {
    final Location czc;
    final Vector czd;
    volatile Location cyV;
    volatile double cze;
    volatile boolean czf;
    volatile boolean czg;

    oL(Location location, Location location2, Vector vector) {
        this.czc = location.clone();
        this.cyV = location2.clone();
        this.czd = vector == null ? new Vector() : vector.clone().setY(0.0);
    }
}

