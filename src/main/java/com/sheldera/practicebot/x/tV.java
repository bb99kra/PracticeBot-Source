/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public enum tV {
    UHC(false, 3),
    UHC_MLG(false, 64),
    CART(true, 4);

    final boolean avoidWater;
    final int maximumControlledDrop;

    private tV(boolean bl2, int n3) {
        this.avoidWater = bl2;
        this.maximumControlledDrop = n3;
    }
}

