/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nN;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class qv
extends Record {
    private final int cJy;
    private final nN cJz;
    private final String cJA;
    private final String cJB;
    private final String cJC;
    private final String cJD;

    qv(int n2, nN nN2, String string, String string2, String string3, String string4) {
        this.cJy = n2;
        this.cJz = nN2;
        this.cJA = string;
        this.cJB = string2;
        this.cJC = string3;
        this.cJD = string4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qv.class, "page;type;template;world;state;target", "cJy", "cJz", "cJA", "cJB", "cJC", "cJD"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qv.class, "page;type;template;world;state;target", "cJy", "cJz", "cJA", "cJB", "cJC", "cJD"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qv.class, "page;type;template;world;state;target", "cJy", "cJz", "cJA", "cJB", "cJC", "cJD"}, this, object);
    }

    public int gB() {
        return this.cJy;
    }

    public nN GW() {
        return this.cJz;
    }

    public String GF() {
        return this.cJA;
    }

    public String GV() {
        return this.cJB;
    }

    public String GE() {
        return this.cJC;
    }

    public String GX() {
        return this.cJD;
    }
}

