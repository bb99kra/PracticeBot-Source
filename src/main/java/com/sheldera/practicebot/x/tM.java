/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class tM
extends Record {
    private final long dnr;
    private final float dns;
    private final float dnt;
    private final double dnu;
    private final double dnv;
    private final double dnw;

    tM(long l2, float f2, float f3, double d2, double d3, double d4) {
        this.dnr = l2;
        this.dns = f2;
        this.dnt = f3;
        this.dnu = d2;
        this.dnv = d3;
        this.dnw = d4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tM.class, "reactionMs;yawSpeed;pitchSpeed;trackingJitter;hitJitter;predictionTicks", "dnr", "dns", "dnt", "dnu", "dnv", "dnw"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tM.class, "reactionMs;yawSpeed;pitchSpeed;trackingJitter;hitJitter;predictionTicks", "dnr", "dns", "dnt", "dnu", "dnv", "dnw"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tM.class, "reactionMs;yawSpeed;pitchSpeed;trackingJitter;hitJitter;predictionTicks", "dnr", "dns", "dnt", "dnu", "dnv", "dnw"}, this, object);
    }

    public long Nw() {
        return this.dnr;
    }

    public float Nx() {
        return this.dns;
    }

    public float Ny() {
        return this.dnt;
    }

    public double Nz() {
        return this.dnu;
    }

    public double NA() {
        return this.dnv;
    }

    public double NB() {
        return this.dnw;
    }
}

