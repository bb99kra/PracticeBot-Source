/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public abstract class aq {
    public static final boolean g0 = false;
    public static final boolean g1 = false;
    public static final Object h0 = new Object();
    public static int h1 = 100;
    public static int i0;
    public static int i1;
    public static int j0;
    public static boolean j1;
    public static int k0;
    public static int k1;

    private aq() {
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

    public static void e1() {
    }

    public static int i(int n2) {
        return (int)(8.0 * Math.ceil((double)n2 / 8.0));
    }

    public static int a(long[] lArray, long[] lArray2, int n2) {
        if (n2 == 0) {
            return 0;
        }
        long l2 = n2 == 64 ? -1L : -1L << n2 ^ 0xFFFFFFFFFFFFFFFFL;
        return aq.a(lArray, lArray2, l2);
    }

    public static int a(long[] lArray, long[] lArray2, long l2) {
        long l3 = 0L;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            l3 |= lArray[i2] ^ lArray2[i2];
        }
        return 64 - Long.numberOfLeadingZeros(l3 &= l2);
    }

    public static long a(long[] lArray, int n2) {
        long l2 = 1L << n2;
        long l3 = 0L;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            l3 <<= 1;
            l3 |= (l2 & lArray[i2]) >>> n2;
        }
        return l3;
    }

    public static long[] b(long[] lArray, int n2) {
        long[] lArray2 = new long[n2];
        long l2 = 1L << n2 - 1;
        int n3 = n2 - 1;
        for (int i2 = 0; i2 < n2; ++i2) {
            long l3 = 0L;
            for (int i3 = 0; i3 < lArray.length; ++i3) {
                l3 <<= 1;
                l3 |= (l2 & lArray[i3]) >>> n3;
            }
            lArray2[i2] = l3;
            l2 >>>= 1;
            --n3;
        }
        return lArray2;
    }

    public static void a(long l2, int n2, long[] lArray) {
        long l3 = 1L << n2;
        l2 = Long.rotateLeft(l2, n2);
        for (int i2 = lArray.length - 1; i2 >= 0; --i2) {
            lArray[i2] = lArray[i2] & (l3 ^ 0xFFFFFFFFFFFFFFFFL) | l3 & l2;
            l2 = Long.rotateRight(l2, 1);
        }
    }

    public static <T> Object j(T t2) {
        return t2 == null ? h0 : t2;
    }

    public static <T> T k(Object object) {
        return (T)(object == h0 ? null : object);
    }

    static {
        aq.h(1);
        j1 = true;
        k0 = 10000;
        k1 = 100;
    }
}

