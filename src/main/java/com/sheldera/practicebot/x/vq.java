/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

final class vq {
    private vq() {
    }

    static boolean a(long l2, double d2, boolean bl2) {
        return bl2 && l2 >= 700L && Double.isFinite(d2) && d2 < 0.04;
    }

    static boolean a(int n2, double d2, double d3, boolean bl2, boolean bl3) {
        return n2 != 0 && Math.abs(d2) >= 0.85 && (bl3 || Math.abs(d2) >= 1.65) && (d3 <= 10.0 || bl2);
    }

    static boolean a(double d2, boolean bl2, boolean bl3, boolean bl4) {
        return d2 >= 0.23 && !bl2 && !bl3 && !bl4;
    }
}

