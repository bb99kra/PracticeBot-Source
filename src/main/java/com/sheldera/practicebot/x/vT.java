/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.vU;
import com.sheldera.practicebot.x.vV;

final class vT {
    private static final int dIT = 600;
    private static final long dIU = 200L;
    private static final long dIV = 1500L;
    private static final long dIW = 5000L;
    private static final double dIX = 150.0;
    private static final long dIY = 35L;
    private int dIZ;
    private double dJa;
    private double dJb;
    private int dJc;
    private long dJd = Long.MIN_VALUE;
    private double dJe;
    private double dJf;
    private int dJg;

    vT() {
    }

    boolean g(int n2, long l2) {
        int n3;
        if (l2 < 0L) {
            return false;
        }
        if (this.dJc > 0 && (l2 <= this.dJd || l2 - this.dJd < 200L)) {
            return false;
        }
        this.dIZ = n3 = vT.ad(n2, 0, 600);
        if (this.dJc == 0) {
            this.dJa = n3;
            this.dJb = 0.0;
            this.dJc = 1;
            this.dJd = l2;
            return true;
        }
        double d2 = Math.abs((double)n3 - this.dJa);
        this.dJb += (d2 - this.dJb) * 0.18;
        double d3 = vT.d(48.0 + this.dJb * 2.35, 48.0, 180.0);
        double d4 = vT.d((double)n3, this.dJa - d3, this.dJa + d3);
        double d5 = this.dJc < 4 ? 0.36 : (d2 > 120.0 ? 0.16 : 0.22);
        this.dJa += (d4 - this.dJa) * d5;
        this.dJa = vT.d(this.dJa, 0.0, 600.0);
        this.dJb = vT.d(this.dJb, 0.0, 180.0);
        ++this.dJc;
        this.dJd = l2;
        return true;
    }

    void c(long l2, boolean bl2) {
        if (!bl2 || l2 < 20L || l2 > 350L) {
            return;
        }
        double d2 = l2;
        if (this.dJg == 0) {
            this.dJe = d2;
            this.dJf = 0.0;
            this.dJg = 1;
            return;
        }
        double d3 = Math.abs(d2 - this.dJe);
        this.dJf += (d3 - this.dJf) * 0.22;
        double d4 = vT.d(d2, this.dJe - 125.0, this.dJe + 125.0);
        this.dJe += (d4 - this.dJe) * 0.24;
        this.dJe = vT.d(this.dJe, 20.0, 250.0);
        this.dJf = vT.d(this.dJf, 0.0, 150.0);
        ++this.dJg;
    }

    vV f1(long l2) {
        long l3;
        if (this.dJc == 0) {
            return new vV(0, 0.0, 0.0, 0.0, 0.0, 0.0, false);
        }
        long l4 = l3 = l2 >= this.dJd ? l2 - this.dJd : Long.MAX_VALUE;
        double d2 = l3 <= 1500L ? 1.0 : (l3 >= 5000L ? 0.0 : 1.0 - (double)(l3 - 1500L) / 3500.0);
        double d3 = vT.d(0.35 + (double)this.dJc * 0.13, 0.0, 1.0);
        double d4 = 1.0 - Math.min(0.48, this.dJb / 230.0);
        double d5 = vT.d(d3 * d4 * d2, 0.0, 1.0);
        double d6 = vT.d(this.dJa * 0.5, 0.0, 150.0);
        double d7 = vT.d(d6 + Math.min(35.0, this.dJb * 0.45), 0.0, 185.0);
        return new vV(this.dIZ, this.dJa, this.dJb, d6, d7, d5, l3 <= 1500L);
    }

    long aj(long l2, long l3) {
        long l4 = Math.max(0L, l2);
        if (l4 == 0L || this.dJc == 0) {
            return l4;
        }
        vV vV2 = this.f1(l3);
        double d2 = vV2.Rt() ? Math.max(0.6, vV2.FT()) : vV2.FT() * 0.35;
        double d3 = vV2.Rr() * 0.45 * d2;
        long l5 = Math.min(l4, 35L);
        return vT.d(Math.round((double)l4 - d3), l5, l4);
    }

    double a(double d2, long l2) {
        double d3 = vT.d(d2, 0.0, 1.0);
        if (this.dJc == 0) {
            return d3;
        }
        vV vV2 = this.f1(l2);
        if (vV2.FT() <= 0.0) {
            return d3;
        }
        double d4 = vT.d((vV2.Rq() + this.Rn() * 0.75) / 120.0, 0.0, 1.0);
        return vT.d(d3 * (1.0 - 0.42 * d4), d3 * 0.55, d3);
    }

    long a(vU vU2, long l2, long l3, double d2, boolean bl2, long l4) {
        if (vU2 == null) {
            throw new IllegalArgumentException("action cannot be null");
        }
        long l5 = vT.d(l2, 0L, 600L);
        long l6 = vT.d(l3, 0L, 400L);
        if (bl2) {
            return Math.min(75L, l6);
        }
        vV vV2 = this.f1(l4);
        double d3 = switch (vU2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> 0.12;
            case 1 -> 0.6;
            case 2 -> 0.46;
            case 3 -> 0.42;
            case 4 -> 0.28;
        };
        double d4 = vT.d(d2, 0.0, 1.0);
        double d5 = vV2.Rt() ? Math.max(0.55, vV2.FT()) : vV2.FT() * 0.25;
        double d6 = this.Rn();
        double d7 = (vV2.Rr() + d6 * 0.45) * d3 * (0.45 + 0.55 * d4) * d5;
        long l7 = Math.round((double)(l5 + l6) + d7);
        long l8 = switch (vU2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> 200L;
            case 1 -> 350L;
            case 2, 3 -> 300L;
            case 4 -> 500L;
        };
        return vT.d(l7, 0L, l8);
    }

    int b(vU vU2, long l2, long l3, double d2, boolean bl2, long l4) {
        long l5 = this.a(vU2, l2, l3, d2, bl2, l4);
        if (l5 <= 0L) {
            return 0;
        }
        int n2 = vU2 == vU.COBWEB ? 7 : 6;
        return vT.ad((int)Math.ceil((double)l5 / 50.0), 1, n2);
    }

    int g0(long l2) {
        vV vV2 = this.f1(l2);
        if (!vV2.Rt()) {
            return 0;
        }
        double d2 = vV2.Rr() + vV2.Rq() * 0.85 + this.Rn() * 0.65;
        if (d2 >= 105.0) {
            return 2;
        }
        return d2 >= 45.0 ? 1 : 0;
    }

    long g1(long l2) {
        vV vV2 = this.f1(l2);
        if (!vV2.Rt()) {
            return 75L;
        }
        return vT.d(Math.round(50.0 + vV2.Rr() + vV2.Rq() * 2.0 + this.Rn()), 75L, 300L);
    }

    long h0(long l2) {
        vV vV2 = this.f1(l2);
        if (!vV2.Rt()) {
            return 0L;
        }
        return vT.d(Math.round(vV2.Rr() + vV2.Rq() + this.Rn() * 0.55), 0L, 250L);
    }

    long h1(long l2) {
        vV vV2 = this.f1(l2);
        if (!vV2.Rt()) {
            return 0L;
        }
        return vT.d(Math.round(0.5 * Math.max(0.0, vV2.Rp() - 50.0) + vV2.Rq() + this.Rn() * 0.35), 0L, 150L);
    }

    private double Rn() {
        if (this.dJg < 2) {
            return 0.0;
        }
        double d2 = Math.max(0.0, this.dJe - 50.0);
        return vT.d(d2 + this.dJf, 0.0, 150.0);
    }

    int FO() {
        return this.dJc;
    }

    void reset() {
        this.dIZ = 0;
        this.dJa = 0.0;
        this.dJb = 0.0;
        this.dJc = 0;
        this.dJd = Long.MIN_VALUE;
        this.dJe = 0.0;
        this.dJf = 0.0;
        this.dJg = 0;
    }

    private static int ad(int n2, int n3, int n4) {
        return Math.max(n3, Math.min(n4, n2));
    }

    private static long d(long l2, long l3, long l4) {
        return Math.max(l3, Math.min(l4, l2));
    }

    private static double d(double d2, double d3, double d4) {
        return Math.max(d3, Math.min(d4, d2));
    }
}

