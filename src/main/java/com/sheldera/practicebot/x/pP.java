/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

final class pP {
    private pP() {
    }

    static boolean u(long l2, long l3) {
        return l2 >= l3;
    }

    static boolean a(long l2, long l3, long l4, double d2, long l5) {
        return l3 > 0L && l2 >= l3 && l2 - l3 <= l5 && (l4 == 0L || l4 < l3) && d2 >= 4.25;
    }

    static float c(float f2, float f3, float f4) {
        if (!Float.isFinite(f2) || !Float.isFinite(f3) || !Float.isFinite(f4) || f4 <= 0.0f) {
            throw new IllegalArgumentException("invalid utility pitch input");
        }
        float f5 = f3 - f2;
        float f6 = Math.max(-f4, Math.min(f4, f5));
        return Math.max(-90.0f, Math.min(90.0f, f2 + f6));
    }

    static boolean d(float f2, float f3, float f4) {
        return Float.isFinite(f2) && Float.isFinite(f3) && Float.isFinite(f4) && f4 >= 0.0f && Math.abs(f3 - f2) <= f4;
    }

    static int a(int n2, double d2) {
        if (n2 <= 0 || !Double.isFinite(d2)) {
            return 0;
        }
        double d3 = Math.max(0.0, Math.min(1.0, d2));
        return d3 <= 0.0 ? 0 : Math.max(1, (int)Math.floor((double)n2 * d3));
    }

    static boolean b(long l2, long l3, long l4) {
        return l3 <= 0L || l2 < l3 || l2 - l3 > l4;
    }
}

