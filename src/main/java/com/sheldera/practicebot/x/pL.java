/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pM;
import com.sheldera.practicebot.x.pN;
import java.util.ArrayDeque;
import java.util.Deque;

final class pL {
    private static final int cFe = 24;
    private static final double cFf = 0.72;
    private static final double cFg = 0.085;
    private final Deque<pN> cFh = new ArrayDeque<pN>(24);
    private double cFi = 1.0;
    private double cFj;
    private int cFk;

    pL() {
    }

    void a(long l2, double d2, double d3, double d4, double d5, double d6, double d7, boolean bl2) {
        if (l2 < 0L || !pL.i(d2, d3, d4, d5, d6, d7)) {
            return;
        }
        pN pN2 = this.cFh.peekLast();
        if (pN2 != null && l2 <= pN2.FW()) {
            return;
        }
        double[] dArray = pL.g(d5, d7, 0.72);
        pN pN3 = new pN(l2, d2, d3, d4, dArray[0], d6, dArray[1], bl2);
        if (pN2 != null) {
            this.a(pN2, pN3);
        }
        this.cFh.addLast(pN3);
        while (this.cFh.size() > 24) {
            this.cFh.removeFirst();
        }
    }

    pM a(long l2, double d2, double d3) {
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        pN pN2 = this.cFh.peekLast();
        if (pN2 == null) {
            return new pM(0.0, 0.0, 0.0, 0.0, 1.0, 0.0);
        }
        double d9 = pL.d((double)l2 / 50.0, 0.0, 12.0) * this.cFi;
        pN pN3 = this.FS();
        double d10 = 0.0;
        double d11 = 0.0;
        if (pN3 != null) {
            d8 = Math.max(1.0, (double)(pN2.FW() - pN3.FW()) / 50.0);
            d10 = pL.d((pN2.FX() - pN3.FX()) / d8, -0.085, 0.085);
            d11 = pL.d((pN2.FZ() - pN3.FZ()) / d8, -0.085, 0.085);
        }
        d8 = pN2.x() + pN2.FX() * d9 + 0.5 * d10 * d9 * d9;
        double d12 = pN2.z() + pN2.FZ() * d9 + 0.5 * d11 * d9 * d9;
        double d13 = pN2.x() - d2;
        double d14 = Math.hypot(d13, d7 = pN2.z() - d3);
        if (d14 > 1.0E-4) {
            d6 = -d7 / d14;
            d5 = d13 / d14;
            d4 = this.cFj * Math.min(0.85, d9 * 0.07);
            d8 += d6 * d4;
            d12 += d5 * d4;
        }
        d6 = pN2.y();
        if (!pN2.Ga()) {
            d6 += pN2.FY() * d9 - 0.035 * d9 * d9;
            d6 = Math.max(pN2.y() - 3.25, d6);
        }
        d5 = this.FR();
        d4 = Math.min(1.0, (double)this.cFh.size() / 9.0);
        double d15 = pL.d(d4 * (1.0 - d5 * 0.62), 0.08, 1.0);
        return new pM(d8, d6, d12, d15, d5, this.cFj);
    }

    void a(boolean bl2, double d2) {
        if (!Double.isFinite(d2)) {
            return;
        }
        ++this.cFk;
        if (bl2) {
            this.cFi += (1.0 - this.cFi) * 0.28;
            return;
        }
        double d3 = pL.d(d2, -2.5, 2.5) * 0.035;
        this.cFi = pL.d(this.cFi + d3, 0.72, 1.34);
    }

    int FO() {
        return this.cFh.size();
    }

    int FP() {
        return this.cFk;
    }

    double FQ() {
        return this.cFi;
    }

    private void a(pN pN2, pN pN3) {
        double d2 = pN3.x() - pN2.x();
        double d3 = pN3.z() - pN2.z();
        double d4 = Math.hypot(pN2.FX(), pN2.FZ());
        double d5 = Math.hypot(d2, d3);
        if (d4 < 0.045 || d5 < 0.015) {
            this.cFj *= 0.94;
            return;
        }
        double d6 = pN2.FX() * d3 - pN2.FZ() * d2;
        double d7 = d6 / Math.max(0.02, d4 * d5);
        this.cFj = pL.d(this.cFj * 0.84 + pL.d(d7, -1.0, 1.0) * 0.16, -1.0, 1.0);
    }

    private double FR() {
        if (this.cFh.size() < 3) {
            return 0.65;
        }
        pN pN2 = null;
        double d2 = 0.0;
        int n2 = 0;
        for (pN pN3 : this.cFh) {
            if (pN2 != null) {
                double d3 = Math.atan2(pN2.FZ(), pN2.FX());
                double d4 = Math.atan2(pN3.FZ(), pN3.FX());
                double d5 = Math.abs(pL.ab(d4 - d3));
                if (Math.hypot(pN2.FX(), pN2.FZ()) > 0.04 || Math.hypot(pN3.FX(), pN3.FZ()) > 0.04) {
                    d2 += Math.min(Math.PI, d5) / Math.PI;
                    ++n2;
                }
            }
            pN2 = pN3;
        }
        return n2 == 0 ? 0.25 : pL.d(d2 / (double)n2, 0.0, 1.0);
    }

    private pN FS() {
        if (this.cFh.size() < 2) {
            return null;
        }
        pN pN2 = null;
        for (pN pN3 : this.cFh) {
            if (pN3 == this.cFh.peekLast()) {
                return pN2;
            }
            pN2 = pN3;
        }
        return pN2;
    }

    private static double[] g(double d2, double d3, double d4) {
        double d5 = Math.hypot(d2, d3);
        if (d5 <= d4 || d5 < 1.0E-8) {
            return new double[]{d2, d3};
        }
        double d6 = d4 / d5;
        return new double[]{d2 * d6, d3 * d6};
    }

    private static double ab(double d2) {
        while (d2 <= -Math.PI) {
            d2 += Math.PI * 2;
        }
        while (d2 > Math.PI) {
            d2 -= Math.PI * 2;
        }
        return d2;
    }

    private static boolean i(double ... dArray) {
        for (double d2 : dArray) {
            if (Double.isFinite(d2)) continue;
            return false;
        }
        return true;
    }

    private static double d(double d2, double d3, double d4) {
        return Math.max(d3, Math.min(d4, d2));
    }
}

