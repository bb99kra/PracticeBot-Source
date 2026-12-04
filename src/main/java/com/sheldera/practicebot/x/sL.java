/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.sM;
import java.util.Arrays;
import java.util.UUID;

public final class sL {
    public static final int cYL = -1;
    public static final int cYM = 0;
    public static final int cYN = 1;
    private final ThreadLocal<sM> cYO;

    public sL(int n2) {
        int n3;
        if (n2 <= 0) {
            throw new IllegalArgumentException("maxEntries must be positive");
        }
        for (n3 = 1; n3 < n2 * 2; n3 <<= 1) {
        }
        int n4 = n3;
        this.cYO = ThreadLocal.withInitial(() -> new sM(n4));
    }

    public int a(int n2, UUID uUID, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, int n12, int n13, int n14) {
        long l2;
        if (uUID == null) {
            return -1;
        }
        sM sM2 = this.cU(n2);
        long l3 = uUID.getMostSignificantBits();
        int n15 = sL.a(sM2.cYP, l3, l2 = uUID.getLeastSignificantBits(), n3, n4, n5, n6, n7, n8, n9, n10, n11, n12, n13, n14);
        if (sM2.cYQ[n15] == sM2.cZg && sL.a(sM2, n15, l3, l2, n3, n4, n5, n6, n7, n8, n9, n10, n11, n12, n13, n14)) {
            return sM2.cZf[n15] == 2 ? 1 : 0;
        }
        return -1;
    }

    public void a(int n2, UUID uUID, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, int n12, int n13, int n14, boolean bl2) {
        if (uUID == null) {
            return;
        }
        sM sM2 = this.cU(n2);
        long l2 = uUID.getMostSignificantBits();
        long l3 = uUID.getLeastSignificantBits();
        int n15 = sL.a(sM2.cYP, l2, l3, n3, n4, n5, n6, n7, n8, n9, n10, n11, n12, n13, n14);
        sM2.cYQ[n15] = sM2.cZg;
        sM2.cYR[n15] = l2;
        sM2.cYS[n15] = l3;
        sM2.cYT[n15] = n3;
        sM2.cYU[n15] = n4;
        sM2.cYV[n15] = n5;
        sM2.cYW[n15] = n6;
        sM2.cYX[n15] = n7;
        sM2.cYY[n15] = n8;
        sM2.cYZ[n15] = n9;
        sM2.cZa[n15] = n10;
        sM2.cZb[n15] = n11;
        sM2.cZc[n15] = n12;
        sM2.cZd[n15] = n13;
        sM2.cZe[n15] = n14;
        sM2.cZf[n15] = bl2 ? 2 : 1;
    }

    public static int an(double d2) {
        return (int)Math.round(d2 * 1000.0);
    }

    private sM cU(int n2) {
        sM sM2 = this.cYO.get();
        if (sM2.tick != n2) {
            sM2.tick = n2;
            if (sM2.cZg == Integer.MAX_VALUE) {
                Arrays.fill(sM2.cYQ, 0);
                sM2.cZg = 1;
            } else {
                ++sM2.cZg;
            }
        }
        return sM2;
    }

    private static boolean a(sM sM2, int n2, long l2, long l3, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, int n12, int n13, int n14) {
        return sM2.cYR[n2] == l2 && sM2.cYS[n2] == l3 && sM2.cYT[n2] == n3 && sM2.cYU[n2] == n4 && sM2.cYV[n2] == n5 && sM2.cYW[n2] == n6 && sM2.cYX[n2] == n7 && sM2.cYY[n2] == n8 && sM2.cYZ[n2] == n9 && sM2.cZa[n2] == n10 && sM2.cZb[n2] == n11 && sM2.cZc[n2] == n12 && sM2.cZd[n2] == n13 && sM2.cZe[n2] == n14;
    }

    private static int a(int n2, long l2, long l3, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, int n12, int n13, int n14) {
        int n15 = -2128831035;
        n15 = n15 * 31 + (int)(l2 ^ l2 >>> 32);
        n15 = n15 * 31 + (int)(l3 ^ l3 >>> 32);
        n15 = n15 * 31 + n3;
        n15 = n15 * 31 + n4;
        n15 = n15 * 31 + n5;
        n15 = n15 * 31 + n6;
        n15 = n15 * 31 + n7;
        n15 = n15 * 31 + n8;
        n15 = n15 * 31 + n9;
        n15 = n15 * 31 + n10;
        n15 = n15 * 31 + n11;
        n15 = n15 * 31 + n12;
        n15 = n15 * 31 + n13;
        n15 = n15 * 31 + n14;
        n15 ^= n15 >>> 16;
        return n15 & n2;
    }
}

