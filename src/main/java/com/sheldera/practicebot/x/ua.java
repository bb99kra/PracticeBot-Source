/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

final class ua {
    private static final double dox = 1.0E-8;

    private ua() {
    }

    static boolean c(double d2, double d3, double d4, double d5) {
        if (!(Double.isFinite(d2) && Double.isFinite(d3) && Double.isFinite(d4) && Double.isFinite(d5))) {
            return false;
        }
        double d6 = d2 * d2 + d3 * d3;
        double d7 = d4 * d4 + d5 * d5;
        if (d6 < 1.0E-8 || d7 < 1.0E-8) {
            return false;
        }
        double d8 = (d2 * d4 + d3 * d5) / Math.sqrt(d6 * d7);
        return d8 >= -1.0E-6;
    }
}

