/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.k1;

public class n0 {
    static final int cN = 6;
    public static final int cO = 64;
    private static final int cP = 63;
    private static final long cQ = -1L;
    private static final long cR = Long.MIN_VALUE;
    private static final int cS = 8;
    static int cu = 0;
    static int cv = 0;
    static int cw = 0;
    static int cx = 0;
    static int cG = 0;

    public static long j(long[] lArray, int n2) {
        return lArray[n2];
    }

    public static void c(long[] lArray, int n2, long[] lArray2) {
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            lArray2[i2] = lArray[n2 + i2];
        }
    }

    public static long b(long[] lArray, int n2, int n3) {
        int n4 = n2 >>> 6;
        int n5 = n2 & 0x3F;
        long l2 = -1L >>> n5;
        long l3 = lArray[n4] & l2;
        int n6 = n2 + n3 - 1 & 0x3F;
        ++n6;
        if (n5 + n3 > 64) {
            l3 <<= n6;
            long l4 = -1L >>> n6;
            l3 |= Long.rotateLeft(lArray[n4 + 1] & (l4 ^ 0xFFFFFFFFFFFFFFFFL), n6);
        } else {
            l3 >>>= 64 - n6;
        }
        return l3;
    }

    public static void a(long[] lArray, int n2, long l2) {
        lArray[n2] = l2;
    }

    public static void d(long[] lArray, int n2, long[] lArray2) {
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            lArray[n2 + i2] = lArray2[i2];
        }
    }

    public static void a(long[] lArray, int n2, int n3, long l2) {
        long l3;
        if (n3 == 0) {
            return;
        }
        int n4 = n2 >>> 6;
        int n5 = n2 & 0x3F;
        int n6 = n2 + n3 - 1;
        int n7 = n6 & 0x3F;
        long l4 = -1L >>> n5;
        long l5 = l3 = ++n7 == 64 ? 0L : -1L >>> n7;
        if (n7 <= n5) {
            int n8 = n4;
            lArray[n8] = lArray[n8] & (l4 ^ 0xFFFFFFFFFFFFFFFFL);
            int n9 = n4;
            lArray[n9] = lArray[n9] | l2 >>> n2 + n3 & l4;
            int n10 = n4 + 1;
            lArray[n10] = lArray[n10] & l3;
            int n11 = n4 + 1;
            lArray[n11] = lArray[n11] | Long.rotateRight(l2, n7) & (l3 ^ 0xFFFFFFFFFFFFFFFFL);
        } else {
            long l6 = l4 & (l3 ^ 0xFFFFFFFFFFFFFFFFL);
            int n12 = n4;
            lArray[n12] = lArray[n12] & (l6 ^ 0xFFFFFFFFFFFFFFFFL);
            int n13 = n4;
            lArray[n13] = lArray[n13] | l2 << 64 - n7 & l6;
        }
    }

    public static void c(long[] lArray, int n2, int n3) {
        if (n3 == 0 || n2 + n3 >= lArray.length * 64) {
            return;
        }
        int n4 = n2;
        int n5 = n2 + n3;
        int n6 = lArray.length - n5;
        if (n6 > 16) {
            System.arraycopy(lArray, n4, lArray, n5, n6);
        } else {
            for (int i2 = n6 - 1; i2 >= 0; --i2) {
                lArray[n5 + i2] = lArray[n4 + i2];
            }
        }
    }

    public static void d(long[] lArray, int n2, int n3) {
        if (n3 == 0 || n2 + n3 >= lArray.length * 64) {
            return;
        }
        int n4 = n2 + n3;
        int n5 = n2;
        int n6 = lArray.length - n4;
        if (n6 > 16) {
            System.arraycopy(lArray, n4, lArray, n5, n6);
        } else {
            for (int i2 = 0; i2 < n6; ++i2) {
                lArray[n5 + i2] = lArray[n4 + i2];
            }
        }
    }

    public static void a(long[] lArray, int n2, long[] lArray2, int n3, int n4) {
        if (n4 == 0) {
            return;
        }
        if (n4 >= 16) {
            System.arraycopy(lArray, n2, lArray2, n3, n4);
        } else {
            for (int i2 = 0; i2 < n4; ++i2) {
                lArray2[n3 + i2] = lArray[n2 + i2];
            }
        }
    }

    public static boolean d(long[] lArray, int n2) {
        int n3 = n2 >>> 6;
        return (lArray[n3] & Long.MIN_VALUE >>> (n2 &= 0x3F)) != 0L;
    }

    public static void a(long[] lArray, int n2, boolean bl2) {
        int n3 = n2 >>> 6;
        n2 &= 0x3F;
        if (bl2) {
            int n4 = n3;
            lArray[n4] = lArray[n4] | Long.MIN_VALUE >>> n2;
        } else {
            int n5 = n3;
            lArray[n5] = lArray[n5] & (Long.MIN_VALUE >>> n2 ^ 0xFFFFFFFFFFFFFFFFL);
        }
    }

    public static int a(long[] lArray, int n2, int n3, long l2, int n4, int n5) {
        int n6 = n4 + n5;
        int n7 = 0;
        int n8 = n3 - 1;
        while (n7 <= n8) {
            int n9 = n7 + n8 >>> 1;
            long l3 = lArray[n9 * n6 + n2];
            if (l3 < l2) {
                n7 = n9 + 1;
                continue;
            }
            if (l3 > l2) {
                n8 = n9 - 1;
                continue;
            }
            return n9;
        }
        return -(n7 + 1);
    }

    public static int b(long[] lArray, int n2, int n3, long l2) {
        int n4 = 0;
        int n5 = n3 - 1;
        while (n4 <= n5) {
            int n6 = n4 + n5 >>> 1;
            long l3 = lArray[n6 + n2];
            if (l3 < l2) {
                n4 = n6 + 1;
                continue;
            }
            if (l3 > l2) {
                n5 = n6 - 1;
                continue;
            }
            return n6;
        }
        return -(n4 + 1);
    }

    public static int s(int n2) {
        return n2;
    }

    public static long[] f(long[] lArray, int n2) {
        long[] lArray2 = new long[n0.s(n2)];
        n0.a(lArray, 0, lArray2, 0, lArray.length);
        return lArray2;
    }

    public static long[] v(int n2) {
        long[] lArray = new long[n0.s(n2)];
        return lArray;
    }

    public static long[] g(long[] lArray, int n2) {
        if (n0.h(lArray, n2)) {
            return lArray;
        }
        return n0.f(lArray, n2);
    }

    public static boolean h(long[] lArray, int n2) {
        return lArray.length >= n2;
    }

    public static long[] i(long[] lArray, int n2) {
        int n3 = n0.s(n2);
        if (lArray.length == n3) {
            return lArray;
        }
        long[] lArray2 = new long[n3];
        n0.a(lArray, 0, lArray2, 0, n3);
        return lArray2;
    }

    public static int n(long[] lArray) {
        return lArray.length * 8;
    }

    public static int u(int n2) {
        return n2 * 8;
    }

    public static String i(long l2) {
        return n0.b(l2, 64);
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
            stringBuilder.append(n0.b(l2, n2));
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
            stringBuilder.append(n0.b(l2, n2));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static String l(long[] lArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (long l2 : lArray) {
            stringBuilder.append(n0.b(l2, 64));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static String F() {
        return "Array create: " + k1.cu + "  exp:" + k1.cv + "  trm:" + k1.cw + "  oldRS:" + k1.cx + " / " + k1.cG;
    }
}

