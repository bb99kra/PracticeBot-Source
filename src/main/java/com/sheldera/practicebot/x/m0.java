/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.N;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.k0;
import com.sheldera.practicebot.x.k1;
import com.sheldera.practicebot.x.m1;

public class m0
extends N {
    public static final long[] cz = new long[0];
    static final int cA = 6;
    static final int cB = 64;
    private static final int cC = 63;
    private static final long cD = -1L;
    private static final long cE = Long.MIN_VALUE;
    private static final int cF = 8;
    static int cu = 0;
    static int cv = 0;
    static int cw = 0;
    static int cx = 0;
    static int cG = 0;
    public static final m1 cH = new m1(aq.k0, aq.k1);

    public static int s(int n2) {
        int n3 = n2 + aq.i1 >>> 6;
        int n4 = aq.i0;
        n3 = n3 / n4 * n4;
        return n3;
    }

    public static long[] f(long[] lArray, int n2) {
        long[] lArray2 = cH.w(m0.s(n2));
        if (n2 > 0) {
            System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
        }
        cH.o(lArray);
        ++cv;
        return lArray2;
    }

    public static long[] v(int n2) {
        long[] lArray = cH.w(m0.s(n2));
        ++cu;
        return lArray;
    }

    public static long[] o(long[] lArray, long[] lArray2) {
        cH.o(lArray);
        return lArray2;
    }

    public static long[] m(long[] lArray) {
        long[] lArray2 = cH.w(lArray.length);
        System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
        ++cu;
        return lArray2;
    }

    public static long[] g(long[] lArray, int n2) {
        if (m0.h(lArray, n2)) {
            return lArray;
        }
        return m0.f(lArray, n2);
    }

    public static boolean h(long[] lArray, int n2) {
        return lArray.length * 64 >= n2;
    }

    public static long[] i(long[] lArray, int n2) {
        int n3 = m0.s(n2);
        if (lArray.length == n3) {
            return lArray;
        }
        if (n3 == 0) {
            return cz;
        }
        long[] lArray2 = cH.w(n3);
        System.arraycopy(lArray, 0, lArray2, 0, n3);
        cH.o(lArray);
        ++cw;
        return lArray2;
    }

    public static int n(long[] lArray) {
        return lArray.length * 8;
    }

    public static int u(int n2) {
        return n2 * 8;
    }

    public static String i(long l2) {
        return m0.b(l2, 64);
    }

    public static String b(long l2, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < n2; ++i2) {
            long l3 = 1L << (int)((long)(n2 - i2 - 1));
            if ((l2 & l3) != 0L) {
                stringBuilder.append("1");
            } else {
                stringBuilder.append("0");
            }
            if ((i2 + 1) % 8 == 0 && i2 + 1 < n2) {
                stringBuilder.append('.');
            }
            l3 >>>= 1;
        }
        return stringBuilder.toString();
    }

    public static String e(long[] lArray, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (long l2 : lArray) {
            stringBuilder.append(m0.b(l2, n2));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static String f(int[] nArray, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        int[] nArray2 = nArray;
        int n3 = nArray2.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            long l2 = nArray2[i2];
            stringBuilder.append(m0.b(l2, n2));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static String l(long[] lArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (long l2 : lArray) {
            stringBuilder.append(m0.b(l2, 64));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static String h(double[] dArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (double d2 : dArray) {
            stringBuilder.append(m0.b(k0.e(d2), 64));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static String F() {
        return "Array create: " + k1.cu + "  exp:" + k1.cv + "  trm:" + k1.cw + "  oldRS:" + k1.cx + " / " + k1.cG;
    }
}

