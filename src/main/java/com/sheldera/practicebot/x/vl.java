/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

final class vl {
    private static final long dBU = 125L;
    private static final long dBV = 425L;
    static final long dBW = 10000L;

    private vl() {
    }

    static boolean a(boolean bl2, double d2, long l2) {
        return bl2 && d2 < 3.45 && l2 > 240L;
    }

    static boolean i(boolean bl2, boolean bl3) {
        return bl2 && !bl3;
    }

    static boolean bf(double d2) {
        return Double.isFinite(d2) && d2 >= 2.55 && d2 <= 3.35;
    }

    static boolean bg(double d2) {
        return Double.isFinite(d2) && d2 < 2.45;
    }

    static boolean j(boolean bl2, boolean bl3) {
        return !bl2 || bl3;
    }

    static boolean a(boolean bl2, boolean bl3, double d2, boolean bl4) {
        return bl2 && bl3 && d2 >= 4.15 && !bl4;
    }

    static boolean a(double d2, double d3, double d4, long l2) {
        double d5 = Math.max(0.045, Math.max(0.0, d4) - 0.043);
        double d6 = Math.max(0.0, d2 - (d3 + 0.35));
        double d7 = d6 / d5 * 50.0;
        return d7 >= (double)(l2 + 240L);
    }

    static boolean b(long l2, double d2, double d3) {
        if (l2 >= 4200L) {
            return true;
        }
        return d3 <= 0.5 && (d2 <= 6.0 && l2 >= 1600L || d2 <= 8.0 && l2 >= 2200L);
    }

    static boolean e0(long l2) {
        return l2 >= 0L && l2 < 75L;
    }

    static boolean a(boolean bl2, boolean bl3, boolean bl4, long l2, long l3) {
        return bl2 && bl3 && !bl4 && l2 >= 75L && !vl.e0(l3);
    }

    static double aD(boolean bl2) {
        double d2 = 0.04317;
        return bl2 ? d2 * 0.3 : d2;
    }

    static boolean a(boolean bl2, boolean bl3, boolean bl4, double d2, boolean bl5, double d3, long l2) {
        if (!bl2 || !bl3 || !bl4 || !Double.isFinite(d2) || d2 < 0.0 || d2 > 4.45 || !Double.isFinite(d3) || d3 < 0.0) {
            return false;
        }
        boolean bl6 = l2 >= 0L && l2 <= 950L;
        boolean bl7 = bl5 && d3 < 19.0;
        boolean bl8 = d3 <= 14.0 && bl6;
        return bl7 || bl8;
    }

    static boolean a(boolean bl2, int n2, int n3) {
        return bl2 || n3 > 0 && n2 <= 0;
    }

    static boolean f(long l2, long l3, int n2) {
        return n2 > 0 || l3 > 0L && l2 <= l3;
    }

    static long e1(long l2) {
        return l2 > 9223372036854775757L ? Long.MAX_VALUE : l2 + 50L;
    }

    static long c(int n2, double d2) {
        long l2;
        if (!Double.isFinite(d2) || d2 < 0.0 || d2 > 1.0) {
            throw new IllegalArgumentException("sampledUnitInterval must be in [0, 1]");
        }
        return l2 + Math.round((double)((switch (vl.dC(n2)) {
            case 0 -> {
                l2 = 380L;
                yield 760L;
            }
            case 1 -> {
                l2 = 300L;
                yield 640L;
            }
            case 2 -> {
                l2 = 220L;
                yield 520L;
            }
            default -> {
                l2 = 150L;
                yield 410L;
            }
        }) - l2) * d2);
    }

    static double dw(int n2) {
        return switch (vl.dC(n2)) {
            case 0 -> 0.7;
            case 1 -> 0.82;
            case 2 -> 0.92;
            default -> 1.0;
        };
    }

    static double dx(int n2) {
        return switch (vl.dC(n2)) {
            case 0 -> 0.42;
            case 1 -> 0.18;
            case 2 -> 0.0;
            default -> -0.14;
        };
    }

    static double dy(int n2) {
        return switch (vl.dC(n2)) {
            case 0 -> -0.16;
            case 1 -> -0.07;
            case 2 -> 0.04;
            default -> 0.14;
        };
    }

    static double dz(int n2) {
        return switch (vl.dC(n2)) {
            case 0 -> 1.1;
            case 1 -> 1.04;
            case 2 -> 0.96;
            default -> 0.88;
        };
    }

    static double dA(int n2) {
        return switch (vl.dC(n2)) {
            case 0 -> 0.58;
            case 1 -> 0.78;
            case 2 -> 1.0;
            default -> 1.15;
        };
    }

    static boolean a(boolean bl2, boolean bl3, boolean bl4, boolean bl5, long l2) {
        if (l2 < 0L || l2 > 400L) {
            return false;
        }
        boolean bl6 = bl2 && !bl3 && !bl5;
        boolean bl7 = bl4 && !bl5;
        return bl6 || bl7;
    }

    static boolean k(boolean bl2, boolean bl3) {
        return bl2 || bl3;
    }

    static long h(double d2, double d3) {
        long l2;
        long l3;
        if (!Double.isFinite(d3) || d3 < 0.0 || d3 > 1.0) {
            throw new IllegalArgumentException("sampledUnitInterval must be in [0, 1]");
        }
        if (d2 <= 6.0) {
            l3 = 500L;
            l2 = 1000L;
        } else if (d2 <= 12.0) {
            l3 = 1000L;
            l2 = 1500L;
        } else {
            l3 = 1000L;
            l2 = 2000L;
        }
        return l3 + Math.round((double)(l2 - l3) * d3);
    }

    static boolean l(boolean bl2, boolean bl3) {
        return bl3 && !bl2;
    }

    static boolean a(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, double d2, long l2, long l3, int n2, int n3) {
        return bl2 && bl3 && bl4 && !bl5 && !bl6 && d2 > 8.0 && l2 >= l3 && n2 > 0 && n2 != n3;
    }

    static int dB(int n2) {
        return switch (Math.max(0, Math.min(3, n2))) {
            case 0 -> 3;
            case 1 -> 5;
            case 2 -> 7;
            default -> 9;
        };
    }

    static long f0(long l2) {
        return l2 > 9223372036854765807L ? Long.MAX_VALUE : l2 + 10000L;
    }

    static boolean a(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8) {
        return bl2 && !bl3 && !bl4 && !bl5 && !bl6 && !bl7 && !bl8;
    }

    static boolean d(int n2, long l2, long l3) {
        return n2 <= 0 && l3 > l2;
    }

    static boolean an(int n2, int n3) {
        if (n3 < 0 || n3 >= 100) {
            throw new IllegalArgumentException("sampledBucket must be in [0, 99]");
        }
        int n4 = Math.max(0, Math.min(100, n2));
        return n4 >= 100 || n4 > 0 && n3 < n4;
    }

    static boolean a(boolean bl2, double d2, boolean bl3, boolean bl4, boolean bl5) {
        return bl2 && Double.isFinite(d2) && d2 >= 0.0 && d2 <= 22.0 && bl3 && (bl4 || bl5);
    }

    static long ao(int n2, int n3) {
        int n4 = Math.max(1, n3 / 2);
        if (n2 <= n4) {
            return 0L;
        }
        return (long)(n2 - n4 + 1) * 50L;
    }

    static long i(double d2, double d3) {
        if (!Double.isFinite(d2) || d2 <= 0.0 || !Double.isFinite(d3)) {
            return 550L;
        }
        double d4 = Math.max(0.0, Math.min(1.0, d3));
        return Math.max(50L, Math.min(2000L, Math.round(d2 * 50.0 * d4)));
    }

    static long ah(long l2, long l3) {
        long l4 = Math.max(125L, Math.min(425L, l3));
        if (l2 > Long.MAX_VALUE - l4) {
            return Long.MAX_VALUE;
        }
        return l2 + l4;
    }

    static boolean a(boolean bl2, long l2, long l3) {
        return bl2 || l2 >= l3;
    }

    static boolean a(boolean bl2, long l2, long l3, long l4, long l5) {
        if (!bl2 || l5 <= 0L || l4 < l3 || l2 < l3) {
            return false;
        }
        long l6 = l3 > Long.MAX_VALUE - l5 ? Long.MAX_VALUE : l3 + l5;
        return l2 <= Math.min(l4, l6);
    }

    static double a(double d2, long l2, double d3, int n2) {
        if (d3 <= 0.0 || n2 <= 0) {
            return 0.0;
        }
        double d4 = Math.max(-1.0, Math.min(1.0, d2));
        double d5 = Math.pow(0.5, (double)Math.max(0L, l2) / d3);
        double d6 = Math.min(1.0, 0.45 + (double)n2 / 20.0);
        return d4 * d5 * d6;
    }

    private static int dC(int n2) {
        return Math.max(0, Math.min(3, n2));
    }
}

