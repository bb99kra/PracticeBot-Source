/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class op
extends Record {
    private final int cwa;
    private final int cwb;

    public op(int n2, int n3) {
        this.cwa = n2;
        this.cwb = n3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{op.class, "removedBots;cancelledRespawns", "cwa", "cwb"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{op.class, "removedBots;cancelledRespawns", "cwa", "cwb"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{op.class, "removedBots;cancelledRespawns", "cwa", "cwb"}, this, object);
    }

    public int CS() {
        return this.cwa;
    }

    public int CT() {
        return this.cwb;
    }
}

