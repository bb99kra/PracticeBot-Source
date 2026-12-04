/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qT;
import com.sheldera.practicebot.x.sr;

final class sp {
    static final long cWF = 1000L;
    static final int cWG = 20;

    private sp() {
    }

    static long r(qQ qQ2) {
        long l2 = qQ2 == null ? 1000L : qQ2.HG();
        return Math.max(1000L, l2);
    }

    static sr s(qQ qQ2) {
        if (qQ2 == null) {
            return sp.KV();
        }
        return switch (qQ2.Hs()) {
            default -> throw new MatchException(null, null);
            case qT.EASY -> sp.KU();
            case qT.MEDIUM -> sp.KV();
            case qT.HARD -> sp.KW();
            case qT.PRO -> sp.KX();
            case qT.CUSTOM -> sp.at(qQ2.Hv());
        };
    }

    private static sr KU() {
        return new sr(11.5, 0.35, 1.05, 52.0f, 34.0f, 6.0f, 16.0, 20.0, 35);
    }

    private static sr KV() {
        return new sr(9.0, 0.58, 0.62, 74.0f, 48.0f, 4.5f, 18.0, 15.0, 55);
    }

    private static sr KW() {
        return new sr(7.5, 0.82, 0.28, 102.0f, 68.0f, 3.0f, 20.0, 10.0, 75);
    }

    private static sr KX() {
        return new sr(6.5, 1.0, 0.08, 138.0f, 88.0f, 1.75f, 22.0, 7.5, 90);
    }

    private static sr at(double d2) {
        double d3 = sp.d((d2 - 0.5) / 2.0, 0.0, 1.0);
        sr sr2 = sp.KU();
        sr sr3 = sp.KX();
        return new sr(sp.h(sr2.KY(), sr3.KY(), d3), sp.h(sr2.KZ(), sr3.KZ(), d3), sp.h(sr2.La(), sr3.La(), d3), (float)sp.h(sr2.Lb(), sr3.Lb(), d3), (float)sp.h(sr2.Lc(), sr3.Lc(), d3), (float)sp.h(sr2.Ld(), sr3.Ld(), d3), sp.h(sr2.Le(), sr3.Le(), d3), sp.h(sr2.Lf(), sr3.Lf(), d3), (int)Math.round(sp.h(sr2.Lg(), sr3.Lg(), d3)));
    }

    private static double h(double d2, double d3, double d4) {
        return d2 + (d3 - d2) * d4;
    }

    private static double d(double d2, double d3, double d4) {
        return Math.max(d3, Math.min(d4, d2));
    }
}

