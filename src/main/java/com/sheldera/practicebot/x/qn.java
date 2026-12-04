/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

final class qn {
    static final long cIa = 1000L;
    private static final long cIb = 350L;
    private static final double cIc = 2.95;
    private static final double cId = 0.55;
    private static final double cIe = 0.2;
    private static final double cIf = 0.2;
    private static final double cIg = 0.1;
    private static final double cIh = -0.08;
    private static final double cIi = -0.04;
    private static final double cIj = -0.03;

    private qn() {
    }

    static boolean a(boolean bl2, boolean bl3, long l2, int n2, boolean bl4, boolean bl5, int n3, double d2, double d3, double d4, double d5, double d6, double d7) {
        return bl2 && !bl3 && l2 >= 0L && l2 <= 1000L && n2 == 2 && bl4 && bl5 && n3 >= 2 && d2 >= 0.55 && d3 >= 0.2 && d4 >= 0.2 && d5 >= 0.1 && d6 <= -0.08 && d7 <= -0.04;
    }

    static boolean i(double d2, double d3, double d4) {
        double d5 = Math.max(2.3, Math.min(d4 - 0.2, 2.95));
        return d2 <= d5 && d3 <= 1.45;
    }

    static boolean b(boolean bl2, boolean bl3, boolean bl4, boolean bl5, double d2) {
        return bl2 && !bl3 && !bl4 && !bl5 && d2 <= -0.03;
    }

    static boolean v(long l2, long l3) {
        long l4 = Math.max(0L, l2 - 350L);
        return l3 >= l4;
    }
}

