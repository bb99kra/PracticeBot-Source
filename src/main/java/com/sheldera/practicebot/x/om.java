/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class om
extends Record {
    private final int cvI;
    private final int cvJ;

    public om(int n2, int n3) {
        this.cvI = n2;
        this.cvJ = n3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{om.class, "removedBots;cancelledRespawns", "cvI", "cvJ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{om.class, "removedBots;cancelledRespawns", "cvI", "cvJ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{om.class, "removedBots;cancelledRespawns", "cvI", "cvJ"}, this, object);
    }

    public int CS() {
        return this.cvI;
    }

    public int CT() {
        return this.cvJ;
    }
}

