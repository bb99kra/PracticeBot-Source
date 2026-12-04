/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pD;
import com.sheldera.practicebot.x.pF;
import com.sheldera.practicebot.x.pJ;
import com.sheldera.practicebot.x.pO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Objects;

public final class pE
extends Record {
    private final pF cEH;
    private final pO cEI;
    private final pD cEJ;
    private final pJ cEK;

    public pE(pF pF2, pO pO2, pD pD2, pJ pJ2) {
        Objects.requireNonNull(pF2, "directive");
        Objects.requireNonNull(pD2, "reason");
        Objects.requireNonNull(pJ2, "recovery");
        if ((pF2 == pF.START || pF2 == pF.CONTINUE || pF2 == pF.COMPLETE || pF2 == pF.RECOVER || pF2 == pF.YIELD_SURVIVAL) && pO2 == null) {
            throw new IllegalArgumentException(String.valueOf((Object)pF2) + " requires a technique");
        }
        this.cEH = pF2;
        this.cEI = pO2;
        this.cEJ = pD2;
        this.cEK = pJ2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pE.class, "directive;technique;reason;recovery", "cEH", "cEI", "cEJ", "cEK"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pE.class, "directive;technique;reason;recovery", "cEH", "cEI", "cEJ", "cEK"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pE.class, "directive;technique;reason;recovery", "cEH", "cEI", "cEJ", "cEK"}, this, object);
    }

    public pF Fr() {
        return this.cEH;
    }

    public pO EC() {
        return this.cEI;
    }

    public pD Fs() {
        return this.cEJ;
    }

    public pJ Ft() {
        return this.cEK;
    }
}

