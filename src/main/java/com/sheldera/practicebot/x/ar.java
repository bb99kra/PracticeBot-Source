/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.dq;

public abstract class ar {
    public static final boolean l0 = false;
    public static final boolean l1 = false;
    public static final Object m0 = aq.h0;
    public static int h1 = 100;
    public static int i0;
    public static int i1;
    public static int j0;
    public static boolean j1;
    public static int k0;
    public static int k1;

    private ar() {
    }

    public static void h(int n2) {
        if (n2 == 0) {
            i1 = 63;
            i0 = 1;
            j0 = 1;
        } else {
            i1 = 64 * n2 - 1;
            i0 = n2;
            j0 = 2 * n2 - 1;
        }
    }

    public static void f(boolean bl2) {
        j1 = bl2;
    }

    public static final void f0() {
    }

    @Deprecated
    public static final int j(int n2) {
        return (int)(8.0 * Math.ceil((double)n2 / 8.0));
    }

    public static final long[] k(int n2) {
        return new long[1 + (n2 - 1 >>> 6)];
    }

    @Deprecated
    public static final int b(long[] lArray, long[] lArray2, int n2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static final int a(long[] lArray, long[] lArray2, long[] lArray3) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static final long a(long[] lArray, int n2, int n3) {
        long l2 = 1L << n3 - 1 - n2;
        long l3 = 0L;
        for (long l4 : lArray) {
            l3 <<= 1;
            if ((l2 & l4) == 0L) continue;
            l3 |= 1L;
        }
        return l3;
    }

    @Deprecated
    public static final long[] c(long[] lArray, int n2) {
        long l2 = 1L << n2;
        long[] lArray2 = ar.k(lArray.length);
        int n3 = dq.l1(lArray.length);
        int n4 = 0;
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            long l3 = 0L;
            for (int i3 = 0; i3 < n3; ++i3) {
                l3 <<= 1;
                l3 |= (l2 & lArray[n4++]) >>> n2;
            }
            lArray2[i2] = l3;
            n3 = 64;
        }
        return lArray2;
    }

    public static final void a(long[] lArray, int n2, long[] lArray2) {
        long l2 = 1L << n2;
        int n3 = dq.l1(lArray.length);
        int n4 = 0;
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            long l3 = 0L;
            for (int i3 = 0; i3 < n3; ++i3) {
                l3 <<= 1;
                l3 |= (l2 & lArray[n4++]) >>> n2;
            }
            lArray2[i2] = l3;
            n3 = 64;
        }
    }

    @Deprecated
    public static long[] b(long[] lArray, int n2) {
        long[] lArray2 = new long[n2];
        long l2 = 1L << n2 - 1;
        int n3 = n2 - 1;
        for (int i2 = 0; i2 < n2; ++i2) {
            long l3 = 0L;
            for (long l4 : lArray) {
                l3 <<= 1;
                l3 |= (l2 & l4) >>> n3;
            }
            lArray2[i2] = l3;
            l2 >>>= 1;
            --n3;
        }
        return lArray2;
    }

    public static void b(long[] lArray, int n2, long[] lArray2) {
        long l2 = 1L << n2;
        int n3 = dq.l1(lArray2.length);
        int n4 = lArray2.length - 1;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            long l3 = Long.rotateLeft(lArray[i2], n2);
            for (int i3 = n3 - 1; i3 >= 0; --i3) {
                lArray2[n4] = lArray2[n4] & (l2 ^ 0xFFFFFFFFFFFFFFFFL) | l2 & l3;
                l3 = Long.rotateRight(l3, 1);
                --n4;
            }
            n3 = 64;
        }
    }

    static {
        ar.h(1);
        j1 = true;
        k0 = 10000;
        k1 = 100;
    }
}

