/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pv;

final class pu {
    private static final long cEp = 75L;
    private static final long cEq = 420L;

    private pu() {
    }

    static pv b(long l2, boolean bl2) {
        if (l2 < 0L || l2 >= 1600L) {
            return bl2 ? pv.NORMAL : pv.BLEND;
        }
        if (l2 >= 0L && l2 < 75L) {
            return pv.PRESERVE_RAW;
        }
        if (!(l2 < 75L || l2 >= 420L && bl2)) {
            return pv.BLEND;
        }
        return pv.NORMAL;
    }

    static double be(long l2) {
        return l2 < 420L ? 0.12 : 0.06;
    }

    static double bf(long l2) {
        return l2 < 420L ? 0.48 : 0.3;
    }

    static boolean a(int n2, double d2, double d3, boolean bl2, boolean bl3) {
        return n2 != 0 && Math.abs(d2) >= 0.85 && (bl3 || Math.abs(d2) >= 1.65) && (d3 <= 10.0 || bl2);
    }

    static boolean a(double d2, boolean bl2, boolean bl3, boolean bl4) {
        return d2 >= 0.23 && !bl2 && !bl3 && !bl4;
    }

    static boolean a(long l2, boolean bl2, double d2, double d3, double d4) {
        if (l2 < 0L) {
            return false;
        }
        double d5 = d2 * d2 + d4 * d4;
        boolean bl3 = l2 <= 260L && bl2 && d5 < 0.0025 && Math.abs(d3) <= 0.05;
        boolean bl4 = l2 >= 520L && bl2 && d3 <= 0.05;
        return bl3 || bl4 || l2 >= 1600L;
    }
}

