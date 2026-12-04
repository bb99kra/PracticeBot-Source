/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.uF;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

final class uG
extends Record {
    final boolean dqs;
    final double dqt;
    final int dqu;
    final int dqv;
    final long dqw;
    final uF dqx;
    final String dqy;
    final List<String> dqz;

    uG(boolean bl2, double d2, int n2, int n3, long l2, uF uF2, String string, List<String> list) {
        this.dqs = bl2;
        this.dqt = d2;
        this.dqu = n2;
        this.dqv = n3;
        this.dqw = l2;
        this.dqx = uF2;
        this.dqy = string;
        this.dqz = list;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{uG.class, "enabled;chancePercent;minDelayTicks;maxDelayTicks;cooldownMillis;audience;format;messages", "dqs", "dqt", "dqu", "dqv", "dqw", "dqx", "dqy", "dqz"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{uG.class, "enabled;chancePercent;minDelayTicks;maxDelayTicks;cooldownMillis;audience;format;messages", "dqs", "dqt", "dqu", "dqv", "dqw", "dqx", "dqy", "dqz"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{uG.class, "enabled;chancePercent;minDelayTicks;maxDelayTicks;cooldownMillis;audience;format;messages", "dqs", "dqt", "dqu", "dqv", "dqw", "dqx", "dqy", "dqz"}, this, object);
    }

    public boolean enabled() {
        return this.dqs;
    }

    public double Oy() {
        return this.dqt;
    }

    public int Oz() {
        return this.dqu;
    }

    public int OA() {
        return this.dqv;
    }

    public long OB() {
        return this.dqw;
    }

    public uF OC() {
        return this.dqx;
    }

    public String OD() {
        return this.dqy;
    }

    public List<String> OE() {
        return this.dqz;
    }
}

