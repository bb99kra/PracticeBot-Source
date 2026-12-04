/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class le
extends Record {
    private final String bLQ;
    private final String bLR;
    private final boolean bLS;
    private final boolean bLT;
    private final float bLU;
    private final int bLV;
    private final byte bLW;
    private final int bLX;
    private final boolean bLY;
    private final float bLZ;
    private final float bMa;

    public le(String string, String string2, boolean bl2, boolean bl3, float f2, int n2, byte by2, int n3, boolean bl4, float f3, float f4) {
        this.bLQ = string;
        this.bLR = string2;
        this.bLS = bl2;
        this.bLT = bl3;
        this.bLU = f2;
        this.bLV = n2;
        this.bLW = by2;
        this.bLX = n3;
        this.bLY = bl4;
        this.bLZ = f3;
        this.bMa = f4;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{le.class, "text;billboard;shadowed;seeThrough;viewRange;lineWidth;opacity;backgroundArgb;defaultBackground;scale;verticalOffset", "bLQ", "bLR", "bLS", "bLT", "bLU", "bLV", "bLW", "bLX", "bLY", "bLZ", "bMa"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{le.class, "text;billboard;shadowed;seeThrough;viewRange;lineWidth;opacity;backgroundArgb;defaultBackground;scale;verticalOffset", "bLQ", "bLR", "bLS", "bLT", "bLU", "bLV", "bLW", "bLX", "bLY", "bLZ", "bMa"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{le.class, "text;billboard;shadowed;seeThrough;viewRange;lineWidth;opacity;backgroundArgb;defaultBackground;scale;verticalOffset", "bLQ", "bLR", "bLS", "bLT", "bLU", "bLV", "bLW", "bLX", "bLY", "bLZ", "bMa"}, this, object);
    }

    public String sH() {
        return this.bLQ;
    }

    public String sI() {
        return this.bLR;
    }

    public boolean sJ() {
        return this.bLS;
    }

    public boolean sK() {
        return this.bLT;
    }

    public float sL() {
        return this.bLU;
    }

    public int sM() {
        return this.bLV;
    }

    public byte sN() {
        return this.bLW;
    }

    public int sO() {
        return this.bLX;
    }

    public boolean sP() {
        return this.bLY;
    }

    public float sQ() {
        return this.bLZ;
    }

    public float sR() {
        return this.bMa;
    }
}

