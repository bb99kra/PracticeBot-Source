/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

final class vt {
    private static final double dCc = 24.0;
    private static final int dCd = 24;
    private static final double dCe = 0.58;
    private static final double dCf = 0.99;
    private static final double dCg = 0.05;
    private static final double dCh = 0.05;
    private static final double[] dCi;
    private static final double[] dCj;
    private static final double[] dCk;
    private static final double[] dCl;
    private final double[] dCm = new double[25];
    private final double[] dCn = new double[25];
    private final double[] dCo = new double[25];
    private final double[] dCp = new double[25];
    private final double[] dCq = new double[25];
    private final double[] dCr = new double[25];

    vt(double d2, double d3, double d4, double d5, double d6) {
        this.dCp[0] = d2;
        this.dCq[0] = d3;
        this.dCr[0] = d4;
        double d7 = Math.sqrt(d2 * d2 + d4 * d4);
        double d8 = Math.max(0.34, Math.min(0.78, d7 + 0.16));
        for (int i2 = 0; i2 < 24; ++i2) {
            this.dCm[i2 + 1] = this.dCm[i2] + this.dCp[i2];
            this.dCn[i2 + 1] = this.dCn[i2] + this.dCq[i2];
            this.dCo[i2 + 1] = this.dCo[i2] + this.dCr[i2];
            double d9 = this.dCp[i2] + d5 * dCi[i2];
            double d10 = this.dCq[i2];
            double d11 = this.dCr[i2] + d6 * dCi[i2];
            double d12 = Math.sqrt(d9 * d9 + d11 * d11);
            if (d12 > d8) {
                double d13 = d8 / d12;
                d9 *= d13;
                d11 *= d13;
            }
            this.dCp[i2 + 1] = d9;
            this.dCq[i2 + 1] = d10;
            this.dCr[i2 + 1] = d11;
        }
    }

    void a(double d2, double d3, double[] dArray) {
        double d4;
        if (dArray == null || dArray.length < 3) {
            throw new IllegalArgumentException("result must contain at least three elements");
        }
        if (!(d2 > 0.0)) {
            dArray[0] = 0.0;
            dArray[1] = 0.0;
            dArray[2] = 0.0;
            return;
        }
        double d5 = Math.min(24.0, d2);
        int n2 = Math.min(24, (int)Math.floor(d5));
        double d6 = this.dCm[n2];
        double d7 = this.dCn[n2];
        double d8 = this.dCo[n2];
        double d9 = d5 - (double)n2;
        if (d9 > 1.0E-6 && n2 < 24) {
            d6 += this.dCp[n2] * d9;
            d7 += this.dCq[n2] * d9;
            d8 += this.dCr[n2] * d9;
        }
        if ((d4 = Math.sqrt(d6 * d6 + d7 * d7 + d8 * d8)) > d3) {
            double d10 = d3 / d4;
            d6 *= d10;
            d7 *= d10;
            d8 *= d10;
        }
        dArray[0] = d6;
        dArray[1] = d7;
        dArray[2] = d8;
    }

    static int QT() {
        return dCj.length;
    }

    static double dE(int n2) {
        return dCj[n2];
    }

    static double dF(int n2) {
        return dCk[n2];
    }

    static double dG(int n2) {
        return dCl[n2];
    }

    static {
        int n2;
        dCi = new double[24];
        for (n2 = 0; n2 < dCi.length; ++n2) {
            vt.dCi[n2] = Math.pow(0.58, n2);
        }
        n2 = 0;
        for (double d2 = 1.0; d2 <= 24.0; d2 += 0.05) {
            ++n2;
        }
        dCj = new double[n2];
        dCk = new double[n2];
        dCl = new double[n2];
        int n3 = 0;
        for (double d3 = 1.0; d3 <= 24.0; d3 += 0.05) {
            double d4 = Math.pow(0.99, d3);
            double d5 = (1.0 - d4) / 0.010000000000000009;
            vt.dCj[n3] = d3;
            vt.dCk[n3] = d5;
            vt.dCl[n3] = 4.999999999999996 * (d3 - d5);
            ++n3;
        }
    }
}

