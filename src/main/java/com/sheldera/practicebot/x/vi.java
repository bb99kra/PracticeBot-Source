/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

final class vi {
    private vi() {
    }

    static boolean a(double d2, double d3, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        return d2 <= -3.25 && d3 <= 10.0 && bl2 && bl3 && bl4 && bl5;
    }

    static boolean a(float f2, double d2, int n2, int n3) {
        int n4 = switch (Math.max(0, Math.min(3, n3))) {
            case 0 -> 7;
            case 1 -> 9;
            case 2 -> 11;
            default -> 13;
        };
        return f2 >= 1.15f && d2 <= -0.2 && n2 > 0 && n2 <= n4;
    }

    static boolean b(int n2, double d2) {
        return n2 > 0 && n2 <= 5 && d2 >= 0.0 && d2 <= 4.45;
    }
}

