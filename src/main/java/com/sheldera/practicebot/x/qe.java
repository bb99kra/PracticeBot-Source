/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qf;
import com.sheldera.practicebot.x.qg;
import java.util.SplittableRandom;
import java.util.concurrent.ThreadLocalRandom;

public final class qe {
    private final SplittableRandom cHb;
    private final double cHc;
    private final double cHd;
    private final double cHe;
    private qf cHf;
    private qf cHg;
    private long cHh;
    private long cHi;
    private long cHj;

    public qe() {
        this(ThreadLocalRandom.current().nextLong());
    }

    public qe(long l2) {
        this.cHb = new SplittableRandom(l2);
        this.cHc = this.c(-0.1, 0.1);
        this.cHd = this.c(-0.035, 0.035);
        this.cHe = this.c(0.88, 1.12);
    }

    public void reset() {
        this.cHf = null;
        this.cHg = null;
        this.cHh = 0L;
        this.cHi = 0L;
        this.cHj = 0L;
    }

    public qf a(int n2, int n3, long l2, boolean bl2) {
        int n4 = qe.ad(n2, 0, 3);
        int n5 = qe.ad(n3, 0, 100);
        if (this.cHf == null || this.cHg == null) {
            qf qf2;
            this.cHf = qf2 = this.aj(n4, n5);
            this.cHg = qf2;
            this.cHh = l2;
            this.cHi = l2;
            this.b(n4, n5, l2);
            return qf2;
        }
        qf qf3 = this.bj(l2);
        if (!bl2 && l2 >= this.cHj) {
            this.cHf = qf3;
            this.cHg = this.aj(n4, n5);
            this.cHh = l2;
            long l3 = Math.round((double)(95L + this.cHb.nextLong(96L)) * this.cHe);
            this.cHi = l2 + Math.max(80L, l3);
            this.b(n4, n5, l2);
            qf3 = this.cHf;
        }
        return qf3;
    }

    public static qg a(qf qf2, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        if (qf2 == null || !qe.i(d2, d3, d4, d5, d6, d7, d8, d9) || d7 <= d4 || d8 <= d5 || d9 <= d6) {
            throw new IllegalArgumentException("invalid combat gaze geometry");
        }
        double d10 = (d4 + d7) * 0.5;
        double d11 = d10 - d2;
        double d12 = (d6 + d9) * 0.5;
        double d13 = d12 - d3;
        double d14 = Math.hypot(d11, d13);
        if (d14 < 1.0E-5) {
            d11 = 0.0;
            d13 = 1.0;
        } else {
            d11 /= d14;
            d13 /= d14;
        }
        double d15 = -d13;
        double d16 = d11;
        double d17 = Math.min(d7 - d4, d9 - d6) * 0.42;
        double d18 = d10 + d15 * qf2.Gw() * d17 + d11 * qf2.Gy() * d17;
        double d19 = d12 + d16 * qf2.Gw() * d17 + d13 * qf2.Gy() * d17;
        double d20 = 0.015;
        d18 = qe.d(d18, d4 + d20, d7 - d20);
        d19 = qe.d(d19, d6 + d20, d9 - d20);
        double d21 = d5 + qf2.Gx() * (d8 - d5);
        d21 = qe.d(d21, d5 + 0.08, d8 - 0.08);
        return new qg(d18, d21, d19);
    }

    private qf bj(long l2) {
        if (this.cHi <= this.cHh || l2 >= this.cHi) {
            return this.cHg;
        }
        double d2 = qe.d((double)(l2 - this.cHh) / (double)(this.cHi - this.cHh), 0.0, 1.0);
        double d3 = d2 * d2 * (3.0 - 2.0 * d2);
        return new qf(qe.h(this.cHf.Gw(), this.cHg.Gw(), d3), qe.h(this.cHf.Gx(), this.cHg.Gx(), d3), qe.h(this.cHf.Gy(), this.cHg.Gy(), d3));
    }

    private qf aj(int n2, int n3) {
        double d2 = 0.58 + (double)n3 / 100.0 * 0.42;
        double d3 = (new double[]{0.46, 0.39, 0.33, 0.28})[n2] * d2;
        double d4 = (new double[]{0.17, 0.145, 0.12, 0.1})[n2] * d2;
        double d5 = (new double[]{0.18, 0.15, 0.12, 0.1})[n2] * d2;
        double d6 = (new double[]{0.68, 0.7, 0.72, 0.74})[n2] + this.cHd;
        return new qf(qe.d(this.cHc + this.Gv() * d3, -0.56, 0.56), qe.d(d6 + this.Gv() * d4, 0.52, 0.87), qe.d(this.Gv() * d5, -0.24, 0.24));
    }

    private void b(int n2, int n3, long l2) {
        long l3 = (new long[]{500L, 410L, 320L, 240L})[n2];
        long l4 = (new long[]{360L, 320L, 280L, 240L})[n2];
        double d2 = 0.9 + (double)n3 / 100.0 * 0.2;
        long l5 = Math.round((double)(l3 + this.cHb.nextLong(l4 + 1L)) * this.cHe * d2);
        this.cHj = l2 + Math.max(180L, l5);
    }

    private double Gv() {
        return this.cHb.nextDouble() + this.cHb.nextDouble() - 1.0;
    }

    private double c(double d2, double d3) {
        return d2 + this.cHb.nextDouble() * (d3 - d2);
    }

    private static double h(double d2, double d3, double d4) {
        return d2 + (d3 - d2) * d4;
    }

    private static int ad(int n2, int n3, int n4) {
        return Math.max(n3, Math.min(n4, n2));
    }

    private static double d(double d2, double d3, double d4) {
        return Math.max(d3, Math.min(d4, d2));
    }

    private static boolean i(double ... dArray) {
        for (double d2 : dArray) {
            if (Double.isFinite(d2)) continue;
            return false;
        }
        return true;
    }
}

