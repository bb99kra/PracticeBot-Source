/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class pH
extends Record {
    private final boolean cET;
    private final boolean cEU;
    private final boolean cEV;
    private final boolean cEW;
    private final boolean cEX;
    private final boolean cEY;

    public pH(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7) {
        this.cET = bl2;
        this.cEU = bl3;
        this.cEV = bl4;
        this.cEW = bl5;
        this.cEX = bl6;
        this.cEY = bl7;
    }

    public boolean FC() {
        return this.cET || this.cEU || this.cEV || this.cEW || this.cEX || this.cEY;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pH.class, "projectileReleased;railPlaced;cartPlaced;pearlThrown;blockPlaced;crossbowSpent", "cET", "cEU", "cEV", "cEW", "cEX", "cEY"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pH.class, "projectileReleased;railPlaced;cartPlaced;pearlThrown;blockPlaced;crossbowSpent", "cET", "cEU", "cEV", "cEW", "cEX", "cEY"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pH.class, "projectileReleased;railPlaced;cartPlaced;pearlThrown;blockPlaced;crossbowSpent", "cET", "cEU", "cEV", "cEW", "cEX", "cEY"}, this, object);
    }

    public boolean FD() {
        return this.cET;
    }

    public boolean FE() {
        return this.cEU;
    }

    public boolean FF() {
        return this.cEV;
    }

    public boolean FG() {
        return this.cEW;
    }

    public boolean FH() {
        return this.cEX;
    }

    public boolean FI() {
        return this.cEY;
    }
}

