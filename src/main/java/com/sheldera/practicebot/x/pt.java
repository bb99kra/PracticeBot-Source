/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class pt
extends Record {
    private final boolean cEk;
    private final int cEl;
    private final int cEm;
    private final double cEn;
    private final long cEo;

    public pt(boolean bl2, int n2, int n3, double d2, long l2) {
        if (n2 < 0 || n3 < 0 || n3 > n2) {
            throw new IllegalArgumentException("invalid cart counts");
        }
        if (!Double.isFinite(d2) || d2 < 0.0) {
            throw new IllegalArgumentException("damage must be finite and non-negative");
        }
        if (l2 < 0L) {
            throw new IllegalArgumentException("expiresAt cannot be negative");
        }
        this.cEk = bl2;
        this.cEl = n2;
        this.cEm = n3;
        this.cEn = d2;
        this.cEo = l2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pt.class, "sequenceClosed;cartCount;terminalCartCount;targetFinalDamage;expiresAt", "cEk", "cEl", "cEm", "cEn", "cEo"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pt.class, "sequenceClosed;cartCount;terminalCartCount;targetFinalDamage;expiresAt", "cEk", "cEl", "cEm", "cEn", "cEo"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pt.class, "sequenceClosed;cartCount;terminalCartCount;targetFinalDamage;expiresAt", "cEk", "cEl", "cEm", "cEn", "cEo"}, this, object);
    }

    public boolean Fl() {
        return this.cEk;
    }

    public int Fm() {
        return this.cEl;
    }

    public int Fn() {
        return this.cEm;
    }

    public double Fo() {
        return this.cEn;
    }

    public long Fp() {
        return this.cEo;
    }
}

