/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import java.util.Arrays;

public class M {
    private static final long[][] eg = new long[0][];
    private final int eh;
    private final int ei;
    private long[][][][] ej;
    private int[] cL;

    public static M aV() {
        if (aq.j1) {
            return new M(aq.k0, aq.k1);
        }
        return new M(0, 0);
    }

    private M(int n2, int n3) {
        this.eh = n2;
        this.ei = n3;
        this.ej = new long[n2 + 1][n3][][];
        this.cL = new int[n2 + 1];
    }

    private long[][] aq(int n2) {
        if (n2 == 0) {
            return eg;
        }
        if (n2 > this.eh) {
            return new long[n2][];
        }
        int n3 = this.cL[n2];
        if (n3 > 0) {
            int n4 = n2;
            this.cL[n4] = this.cL[n4] - 1;
            long[][] lArray = this.ej[n2][n3 - 1];
            this.ej[n2][n3 - 1] = null;
            return lArray;
        }
        return new long[n2][];
    }

    private void a(long[][] lArray) {
        int n2 = lArray.length;
        if (n2 == 0 || n2 > this.eh) {
            return;
        }
        int n3 = this.cL[n2];
        if (n3 < this.ei) {
            Arrays.fill((Object[])lArray, null);
            this.ej[n2][n3] = lArray;
            int n4 = n2;
            this.cL[n4] = this.cL[n4] + 1;
        }
    }

    public int s(int n2) {
        int n3 = n2 + aq.j0;
        int n4 = aq.i0 * 2;
        n3 = n3 / n4 * n4;
        return n3;
    }

    public long[][] a(long[][] lArray, int n2) {
        long[][] lArray2 = this.ar(n2);
        System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
        this.a(lArray);
        return lArray2;
    }

    public long[][] ar(int n2) {
        return this.aq(this.s(n2));
    }

    public long[][] a(long[][] lArray, long[][] lArray2) {
        if (lArray != null) {
            this.a(lArray);
        }
        return lArray2;
    }

    public void b(long[][] lArray) {
        if (lArray != null) {
            this.a(lArray);
        }
    }

    public long[][] c(long[][] lArray) {
        long[][] lArray2 = this.ar(lArray.length);
        System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
        return lArray2;
    }
}

