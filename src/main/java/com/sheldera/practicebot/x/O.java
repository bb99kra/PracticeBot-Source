/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import java.util.Arrays;

public class O {
    private static final long[] eq = new long[0];
    private static final int er = 6;
    private static final int es = 64;
    private final int et;
    private final int eu;
    private long[][][] cK;
    private int[] cL;
    private int[] cM;

    public static O aW() {
        if (aq.j1) {
            return new O(aq.k0, aq.k1);
        }
        return new O(0, 0);
    }

    public static O d(int n2, int n3) {
        if (aq.j1) {
            return new O(n2, n3);
        }
        return new O(0, 0);
    }

    private O(int n2, int n3) {
        this.et = n2;
        this.eu = n3;
        this.cK = new long[n2 + 1][n3][];
        this.cL = new int[n2 + 1];
    }

    public long[] w(int n2) {
        if (n2 == 0) {
            return eq;
        }
        if (n2 > this.et) {
            return new long[n2];
        }
        int n3 = this.cL[n2];
        if (n3 > 0) {
            int n4 = n2;
            this.cL[n4] = this.cL[n4] - 1;
            long[] lArray = this.cK[n2][n3 - 1];
            Arrays.fill(lArray, 0L);
            return lArray;
        }
        return new long[n2];
    }

    public void o(long[] lArray) {
        int n2 = lArray.length;
        if (n2 == 0 || n2 > this.et) {
            return;
        }
        int n3 = this.cL[n2];
        if (n3 < this.eu) {
            this.cK[n2][n3] = lArray;
            int n4 = n2;
            this.cL[n4] = this.cL[n4] + 1;
        }
    }

    public static int s(int n2) {
        int n3 = n2 + aq.i1 >>> 6;
        int n4 = aq.i0;
        n3 = n3 / n4 * n4;
        return n3;
    }

    public long[] f(long[] lArray, int n2) {
        long[] lArray2 = this.w(O.s(n2));
        if (n2 > 0) {
            System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
        }
        this.o(lArray);
        return lArray2;
    }

    public long[] v(int n2) {
        return this.w(O.s(n2));
    }

    public long[] o(long[] lArray, long[] lArray2) {
        this.o(lArray);
        return lArray2;
    }

    public long[] m(long[] lArray) {
        long[] lArray2 = this.w(lArray.length);
        System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
        return lArray2;
    }

    public long[] g(long[] lArray, int n2) {
        if (this.h(lArray, n2)) {
            return lArray;
        }
        return this.f(lArray, n2);
    }

    private boolean h(long[] lArray, int n2) {
        return lArray.length * 64 >= n2;
    }

    public long[] i(long[] lArray, int n2) {
        int n3 = O.s(n2);
        if (lArray.length == n3) {
            return lArray;
        }
        if (n3 == 0) {
            return eq;
        }
        long[] lArray2 = this.w(n3);
        System.arraycopy(lArray, 0, lArray2, 0, n3);
        this.o(lArray);
        return lArray2;
    }
}

