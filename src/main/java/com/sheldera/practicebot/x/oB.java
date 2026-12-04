/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

final class oB {
    static final long cxB = 900L;
    static final long cxC = 450L;

    private oB() {
    }

    static boolean a(boolean bl2, boolean bl3, long l2, long l3, long l4) {
        if (!bl2) {
            return true;
        }
        if (bl3) {
            return l2 > 0L && l4 - l2 <= 450L;
        }
        return l3 > 0L && l4 - l3 <= 900L;
    }

    static boolean a(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, double d2, long l2, long l3) {
        return bl2 && bl3 && !bl4 && l3 >= l2 && d2 <= 6.25 && (bl5 && (!bl6 || d2 <= 3.35) || bl7 && !bl6);
    }

    static boolean a(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, double d2) {
        return bl2 && bl3 && !bl4 && d2 <= 4.25 && (!bl5 || !bl6);
    }

    static boolean a(int n2, double d2, double d3, double d4) {
        int n3 = Math.max(0, Math.min(3, n2));
        double d5 = 7.0 + (double)n3 * 0.75;
        return d2 <= d5 || d3 <= d5 + 1.5 || d3 - Math.max(0.0, d4) <= 4.5;
    }

    static boolean a(boolean bl2, boolean bl3, boolean bl4, boolean bl5, double d2) {
        return bl2 && bl3 && bl4 && bl5 && d2 <= 5.75;
    }

    static boolean a(boolean bl2, double d2, boolean bl3, boolean bl4) {
        if (bl2) {
            return false;
        }
        double d3 = bl3 || bl4 ? 5.0 : 4.25;
        return d2 <= d3;
    }

    static int p(long l2, long l3) {
        if (l2 <= 0L) {
            return 72;
        }
        long l4 = Math.max(0L, l3 - l2);
        return (int)Math.min(132L, l4 / 125L);
    }
}

