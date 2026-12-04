/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.util.Vector;

final class sz
extends Record {
    private final Vector cXR;
    private final double cXS;
    private final double cXT;

    sz(Vector vector, double d2, double d3) {
        this.cXR = vector;
        this.cXS = d2;
        this.cXT = d3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sz.class, "velocity;estimatedError;pitchDegrees", "cXR", "cXS", "cXT"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sz.class, "velocity;estimatedError;pitchDegrees", "cXR", "cXS", "cXT"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sz.class, "velocity;estimatedError;pitchDegrees", "cXR", "cXS", "cXT"}, this, object);
    }

    public Vector Ls() {
        return this.cXR;
    }

    public double Lt() {
        return this.cXS;
    }

    public double Lu() {
        return this.cXT;
    }
}

