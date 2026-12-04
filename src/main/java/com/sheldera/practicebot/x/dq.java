/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.m0;
import java.util.Arrays;

public class dq {
    private static final long mB = -1L;

    public static int l0(int n2) {
        return n2 & 0x3F;
    }

    public static int l1(int n2) {
        return 1 + (n2 - 1 & 0x3F);
    }

    public static int m0(int n2) {
        return n2 >> 6;
    }

    public static int z(long[] lArray, long[] lArray2) {
        int n2 = 0;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            n2 += Long.bitCount(lArray[i2] ^ lArray2[i2]);
        }
        return n2;
    }

    public static int a(long[][] lArray, int n2, int n3, long[] lArray2) {
        int n4 = n2;
        int n5 = n3 - 1;
        int n6 = lArray2.length - 1;
        block0: while (n4 <= n5) {
            int n7 = n4 + n5 >>> 1;
            int n8 = n7 + n2;
            long[] lArray3 = lArray[n8];
            for (int i2 = 0; i2 <= n6; ++i2) {
                int n9 = Long.compareUnsigned(lArray3[i2], lArray2[i2]);
                if (n9 < 0) {
                    n4 = n7 + 1;
                    continue block0;
                }
                if (n9 > 0) {
                    n5 = n7 - 1;
                    continue block0;
                }
                if (i2 != n6) continue;
                return n7;
            }
        }
        return -(n4 + 1);
    }

    public static boolean aa(long[] lArray, long[] lArray2) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            if (lArray[i2] == lArray2[i2]) continue;
            return Long.compareUnsigned(lArray[i2], lArray2[i2]) < 0;
        }
        return false;
    }

    public static boolean ab(long[] lArray, long[] lArray2) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            if (lArray[i2] == lArray2[i2]) continue;
            return Long.compareUnsigned(lArray[i2], lArray2[i2]) < 0;
        }
        return true;
    }

    public static boolean ac(long[] lArray, long[] lArray2) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            if (lArray[i2] == lArray2[i2]) continue;
            return false;
        }
        return true;
    }

    public static void a(long[] lArray, int n2, int n3, long[] lArray2) {
        if (n3 == 0) {
            return;
        }
        int n4 = dq.l1(n3);
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            m0.c(lArray, n2, n4, lArray2[i2]);
            n2 += n4;
            n4 = 64;
        }
    }

    public static long[] m1(int n2) {
        return new long[1 + (n2 - 1 >>> 6)];
    }

    public static void b(long[] lArray, long[] lArray2) {
        System.arraycopy(lArray2, 0, lArray, 0, lArray2.length);
    }

    public static void v(long[] lArray) {
        Arrays.fill(lArray, 0L);
    }

    public static boolean f(long[] lArray, long[] lArray2, long[] lArray3) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            if (((lArray[i2] | lArray2[i2]) & lArray3[i2]) == lArray[i2]) continue;
            return false;
        }
        return true;
    }

    public static long[] w(long[] lArray) {
        for (int i2 = lArray.length - 1; i2 >= 0; --i2) {
            long l2;
            int n2 = i2;
            lArray[n2] = lArray[n2] + 1L;
            if (Long.compareUnsigned(l2, lArray[i2]) >= 0) continue;
            return lArray;
        }
        return lArray;
    }

    public static long[] x(long[] lArray) {
        for (int i2 = lArray.length - 1; i2 >= 0; --i2) {
            long l2;
            int n2 = i2;
            lArray[n2] = lArray[n2] - 1L;
            if (Long.compareUnsigned(l2, lArray[i2]) <= 0) continue;
            return lArray;
        }
        return lArray;
    }

    public static boolean g(long[] lArray, long[] lArray2, long[] lArray3) {
        int n2;
        for (int i2 = n2 = lArray.length - 1; i2 >= 0; --i2) {
            long l2;
            long l3 = lArray[i2];
            lArray[i2] = l2 = dq.a(l3, lArray2[i2], lArray3[i2]);
            if (Long.compareUnsigned(l2, l3) <= 0) continue;
            return true;
        }
        return false;
    }

    static long a(long l2, long l3, long l4) {
        long l5 = l2 | l4 ^ 0xFFFFFFFFFFFFFFFFL;
        return ++l5 & l4 | l3;
    }

    public static int g(long[] lArray, long[] lArray2, int n2) {
        int n3 = dq.l1(n2);
        long l2 = n3 == 64 ? -1L : -1L << n2 ^ 0xFFFFFFFFFFFFFFFFL;
        int n4 = 0;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            n4 += Long.bitCount(lArray[i2] | (lArray2[i2] ^ 0xFFFFFFFFFFFFFFFFL) & l2);
            l2 = -1L;
        }
        return n4;
    }

    public static int a(long[] lArray, long[] lArray2, int n2) {
        int n3 = lArray.length - dq.m0(n2) - 1;
        int n4 = dq.l0(n2);
        long l2 = n4 == 63 ? -1L : -1L << n4 + 1 ^ 0xFFFFFFFFFFFFFFFFL;
        for (int i2 = n3; i2 < lArray.length; ++i2) {
            long l3 = (lArray[i2] ^ lArray2[i2]) & l2;
            if (l3 != 0L) {
                int n5 = 64 - Long.numberOfLeadingZeros(l3);
                return n5 += 64 * (lArray.length - i2 - 1);
            }
            l2 = -1L;
        }
        return 0;
    }

    public static int a(long[] lArray, long[] lArray2, int n2, int n3) {
        int n4 = lArray.length - dq.m0(n3) - 1;
        int n5 = lArray.length - dq.m0(n2 + 1);
        int n6 = dq.l0(n3);
        long l2 = n6 == 63 ? -1L : -1L << n6 + 1 ^ 0xFFFFFFFFFFFFFFFFL;
        for (int i2 = n4; i2 < n5; ++i2) {
            long l3 = (lArray[i2] ^ lArray2[i2]) & l2;
            if (l3 != 0L) {
                int n7 = 64 - Long.numberOfLeadingZeros(l3);
                return (n7 += 64 * (lArray.length - i2 - 1)) > n2 ? n7 : 0;
            }
            l2 = -1L;
        }
        return 0;
    }

    public static boolean h(long[] lArray, long[] lArray2, int n2) {
        int n3 = lArray.length - dq.m0(n2) - 1;
        int n4 = dq.l0(n2);
        long l2 = n4 == 63 ? -1L : -1L << n4 + 1 ^ 0xFFFFFFFFFFFFFFFFL;
        for (int i2 = n3; i2 < lArray.length; ++i2) {
            long l3 = (lArray[i2] ^ lArray2[i2]) & l2;
            if (l3 != 0L) {
                return true;
            }
            l2 = -1L;
        }
        return false;
    }

    public static boolean b(long[] lArray, long[] lArray2, int n2, int n3) {
        int n4 = lArray.length - dq.m0(n3) - 1;
        int n5 = lArray.length - dq.m0(n2 + 1);
        int n6 = dq.l0(n3);
        long l2 = n6 == 63 ? -1L : -1L << n6 + 1 ^ 0xFFFFFFFFFFFFFFFFL;
        for (int i2 = n4; i2 < n5; ++i2) {
            long l3 = (lArray[i2] ^ lArray2[i2]) & l2;
            if (l3 != 0L) {
                int n7 = 64 - Long.numberOfLeadingZeros(l3);
                return (n7 += 64 * (lArray.length - i2 - 1)) > n2;
            }
            l2 = -1L;
        }
        return false;
    }
}

