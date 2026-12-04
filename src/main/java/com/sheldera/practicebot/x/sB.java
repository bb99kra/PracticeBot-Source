/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class sB
extends Record {
    private final UUID cXZ;
    private final int cYa;
    private final int cYb;
    private final int cYc;
    private final int cYd;
    private final int cYe;
    private final int cYf;

    sB(UUID uUID, int n2, int n3, int n4, int n5, int n6, int n7) {
        this.cXZ = uUID;
        this.cYa = n2;
        this.cYb = n3;
        this.cYc = n4;
        this.cYd = n5;
        this.cYe = n6;
        this.cYf = n7;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{sB.class, "worldId;fromX;fromY;fromZ;landingX;landingY;landingZ", "cXZ", "cYa", "cYb", "cYc", "cYd", "cYe", "cYf"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{sB.class, "worldId;fromX;fromY;fromZ;landingX;landingY;landingZ", "cXZ", "cYa", "cYb", "cYc", "cYd", "cYe", "cYf"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{sB.class, "worldId;fromX;fromY;fromZ;landingX;landingY;landingZ", "cXZ", "cYa", "cYb", "cYc", "cYd", "cYe", "cYf"}, this, object);
    }

    public UUID Da() {
        return this.cXZ;
    }

    public int Lk() {
        return this.cYa;
    }

    public int Ll() {
        return this.cYb;
    }

    public int Lm() {
        return this.cYc;
    }

    public int JL() {
        return this.cYd;
    }

    public int JM() {
        return this.cYe;
    }

    public int JN() {
        return this.cYf;
    }
}

