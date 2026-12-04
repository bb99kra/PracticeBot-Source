/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pO;
import com.sheldera.practicebot.x.pm;
import com.sheldera.practicebot.x.pn;
import com.sheldera.practicebot.x.po;
import java.util.Objects;

public final class pk {
    private pk() {
    }

    public static pn ai(int n2, int n3) {
        int n4 = pk.cx(n2);
        int n5 = pk.cx(n3);
        int[] nArray = new int[]{4, 3, 2, 1};
        int[] nArray2 = new int[]{7, 6, 4, 3};
        int[] nArray3 = new int[]{3, 2, 1, 1};
        int[] nArray4 = new int[]{5, 4, 3, 2};
        int[] nArray5 = new int[]{2, 2, 1, 1};
        int[] nArray6 = new int[]{4, 3, 2, 2};
        int[] nArray7 = new int[]{5, 4, 3, 2};
        int[] nArray8 = new int[]{9, 8, 6, 5};
        double[] dArray = new double[]{0.72, 0.82, 0.91, 0.96};
        int n6 = n5 >= 2 ? 1 : 0;
        int n7 = Math.max(1, nArray[n4] - n6);
        int n8 = Math.max(n7, nArray2[n4] - n6);
        int n9 = Math.max(1, nArray3[n4] - (n5 == 3 ? 1 : 0));
        int n10 = Math.max(n9, nArray4[n4] - (n5 == 3 ? 1 : 0));
        double d2 = (double)n5 * 0.005;
        return new pn(n4, n5, n7, n8, n9, n10, nArray5[n4], nArray6[n4], nArray7[n4], nArray8[n4], dArray[n4] - d2);
    }

    public static po a(pn pn2, pO pO2, double d2, double d3, double d4) {
        pm pm2;
        Objects.requireNonNull(pn2, "profile");
        Objects.requireNonNull(pO2, "technique");
        pk.a(d2, "tempoRoll");
        pk.a(d3, "executionRoll");
        pk.a(d4, "missShapeRoll");
        int n2 = d2 < 0.2 ? -1 : (d2 > 0.8 ? 1 : 0);
        int n3 = pk.a(pn2.EV(), pn2.EW(), d2);
        int n4 = pk.a(pn2.EX(), pn2.EY(), d2);
        int n5 = pk.a(pn2.EZ(), pn2.Fa(), d2);
        int n6 = pk.a(pn2.Fb(), pn2.Fc(), d2);
        int n7 = switch (pO2) {
            default -> throw new MatchException(null, null);
            case pO.PRE_CART, pO.PEARL_CART, pO.LEDGE -> 2;
            case pO.PRE_RAIL, pO.INSTA, pO.XBOW, pO.BLOCK_CART, pO.CHAIN -> 1;
        };
        int n8 = Math.max(0, n7 + n2);
        pm pm3 = pm2 = d3 < pn2.e(pO2) ? pm.NONE : pk.z(d4);
        if (pm2 == pm.EARLY_RELEASE) {
            n8 = Math.max(0, n8 - 1);
        }
        return new po(pO2, n3, n4, n5, n8, n6, n2, pm2);
    }

    private static pm z(double d2) {
        if (d2 < 0.27) {
            return pm.EARLY_RELEASE;
        }
        if (d2 < 0.56) {
            return pm.LATE_RELEASE;
        }
        if (d2 < 0.82) {
            return pm.PLACEMENT_FUMBLE;
        }
        return pm.AIM_ABORT;
    }

    private static int a(int n2, int n3, double d2) {
        return n2 + (int)Math.round((double)(n3 - n2) * d2);
    }

    static int cx(int n2) {
        return Math.max(0, Math.min(3, n2));
    }

    static void c(int n2, int n3, String string) {
        if (n2 < 0 || n3 < n2) {
            throw new IllegalArgumentException("invalid " + string + " range");
        }
    }

    private static void a(double d2, String string) {
        if (!Double.isFinite(d2) || d2 < 0.0 || d2 > 1.0) {
            throw new IllegalArgumentException(string + " must be in [0, 1]");
        }
    }
}

