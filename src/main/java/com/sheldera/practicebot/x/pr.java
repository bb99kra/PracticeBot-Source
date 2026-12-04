/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ps;
import com.sheldera.practicebot.x.pt;

public final class pr {
    private pr() {
    }

    public static ps a(pt pt2, long l2) {
        if (pt2 == null) {
            throw new IllegalArgumentException("state cannot be null");
        }
        if (l2 < 0L) {
            throw new IllegalArgumentException("now cannot be negative");
        }
        if (l2 >= pt2.Fp()) {
            return ps.RESOLVE;
        }
        return pt2.Fl() && pt2.Fm() > 0 && pt2.Fn() == pt2.Fm() ? ps.RESOLVE : ps.WAIT;
    }

    public static boolean aa(double d2) {
        return Double.isFinite(d2) && d2 > 1.0E-6;
    }

    public static double a(double d2, double d3, double d4, double d5, double d6, double d7) {
        if (!pr.i(d2, d3, d4, d5, d6, d7)) {
            return 0.0;
        }
        double d8 = Math.hypot(d6, d7);
        if (d8 < 1.0E-6) {
            return 0.0;
        }
        return (d4 - d2) * (d6 / d8) + (d5 - d3) * (d7 / d8);
    }

    private static boolean i(double ... dArray) {
        for (double d2 : dArray) {
            if (Double.isFinite(d2)) continue;
            return false;
        }
        return true;
    }
}

