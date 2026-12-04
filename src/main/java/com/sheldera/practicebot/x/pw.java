/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

final class pw {
    private static final double cEr = 0.12;
    private static final double cEs = 0.68;
    private static final double cEt = 1.0E-9;

    private pw() {
    }

    static boolean b(double d2, double d3, double d4, double d5, double d6, double d7) {
        double d8 = d4 - d2;
        double d9 = d5 - d3;
        double d10 = Math.hypot(d8, d9);
        if (!Double.isFinite(d10) || d10 < 1.0E-9) {
            return false;
        }
        double d11 = d6 - d4;
        double d12 = d7 - d5;
        double d13 = d11 * (d8 /= d10) + d12 * (d9 /= d10);
        double d14 = Math.abs(d11 * d9 - d12 * d8);
        return d13 <= 0.12 || d14 >= 0.68;
    }

    static boolean a(double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14) {
        if (!pw.j(d2, d3, d4, d5, d6, d7, d8, d9, d10, d11, d12, d13, d14) || d14 < 0.0 || d8 > d11 || d9 > d12 || d10 > d13) {
            return true;
        }
        double[] dArray = new double[]{d2, d3, d4};
        double[] dArray2 = new double[]{d5 - d2, d6 - d3, d7 - d4};
        double[] dArray3 = new double[]{d8 - d14, d9 - d14 * 0.35, d10 - d14};
        double[] dArray4 = new double[]{d11 + d14, d12 + d14 * 0.35, d13 + d14};
        double d15 = 0.0;
        double d16 = 1.0;
        for (int i2 = 0; i2 < 3; ++i2) {
            if (Math.abs(dArray2[i2]) < 1.0E-9) {
                if (!(dArray[i2] < dArray3[i2]) && !(dArray[i2] > dArray4[i2])) continue;
                return false;
            }
            double d17 = (dArray3[i2] - dArray[i2]) / dArray2[i2];
            double d18 = (dArray4[i2] - dArray[i2]) / dArray2[i2];
            if (d17 > d18) {
                double d19 = d17;
                d17 = d18;
                d18 = d19;
            }
            if (!((d15 = Math.max(d15, d17)) > (d16 = Math.min(d16, d18)))) continue;
            return false;
        }
        return d16 >= 0.0 && d15 <= 0.99999;
    }

    private static boolean j(double ... dArray) {
        for (double d2 : dArray) {
            if (Double.isFinite(d2)) continue;
            return false;
        }
        return true;
    }
}

