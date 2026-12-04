/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.dq;
import com.sheldera.practicebot.x.k0;

public class N {
    private static final int ek = 6;
    private static final int el = 64;
    private static final int em = 63;
    private static final long en = -1L;
    private static final long eo = Long.MIN_VALUE;
    private static final int ep = 8;

    public static long f(long[] lArray, int n2, int n3) {
        int n4 = n2 >>> 6;
        long l2 = lArray[n4];
        int n5 = (n2 & 0x3F) + n3;
        if (n5 <= 64) {
            l2 >>>= 64 - n5;
        } else {
            l2 <<= (n5 -= 64);
            l2 |= Long.rotateRight(lArray[n4 + 1], n5);
        }
        l2 = n3 == 64 ? l2 : l2 & (-1L << n3 ^ 0xFFFFFFFFFFFFFFFFL);
        return l2;
    }

    public static long g(long[] lArray, int n2, int n3) {
        if (n3 == 0) {
            return 0L;
        }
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

    public static void c(long[] lArray, int n2, int n3, long l2) {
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

    public static void h(long[] lArray, int n2, int n3) {
        if (n3 == 0) {
            return;
        }
        long l2 = System.currentTimeMillis();
        int n4 = lArray.length * 64 - n2 - n3;
        for (int i2 = 0; i2 < n4; ++i2) {
            int n5 = lArray.length * 64 - n3 - i2 - 1;
            int n6 = lArray.length * 64 - i2 - 1;
            N.a(lArray, n6, N.d(lArray, n5));
        }
        long l3 = System.currentTimeMillis();
    }

    public static void c(long[] lArray, int n2, int n3) {
        int n4;
        if (n3 == 0 || n2 + n3 >= lArray.length * 64) {
            return;
        }
        int n5 = n2 >>> 6;
        int n6 = n2 & 0x3F;
        int n7 = n2 + n3 >>> 6;
        int n8 = n2 + n3 & 0x3F;
        int n9 = n3 & 0x3F;
        int n10 = n3 >>> 6;
        if (n9 > 0) {
            for (n4 = lArray.length - 1; n4 > n7; --n4) {
                lArray[n4] = lArray[n4 - n10] >>> n9 | lArray[n4 - n10 - 1] << -n9;
            }
        } else {
            for (n4 = lArray.length - 1; n4 > n7; --n4) {
                lArray[n4] = lArray[n4 - n10];
            }
        }
        long l2 = -1L >>> n8;
        if (n8 < n6) {
            long l3 = lArray[n5 + 1];
            lArray[n7] = lArray[n7] & (l2 ^ 0xFFFFFFFFFFFFFFFFL) | Long.rotateRight(lArray[n5], n9) & l2;
            long l4 = l2 >>> -n6;
            lArray[n7] = lArray[n7] & (l4 ^ 0xFFFFFFFFFFFFFFFFL) | l3 >>> n9 & l4;
        } else {
            lArray[n7] = lArray[n7] & (l2 ^ 0xFFFFFFFFFFFFFFFFL) | Long.rotateRight(lArray[n5], n9) & l2;
        }
    }

    public static void d(long[] lArray, int n2, int n3) {
        if (n3 == 0 || n2 + n3 >= lArray.length * 64) {
            return;
        }
        int n4 = n2 + n3 >>> 6;
        int n5 = n2 + n3 & 0x3F;
        int n6 = n2 >>> 6;
        int n7 = n2 & 0x3F;
        int n8 = n3 & 0x3F;
        long l2 = -1L >>> n7;
        if (n7 <= n5) {
            lArray[n6] = (lArray[n6] & (l2 ^ 0xFFFFFFFFFFFFFFFFL) | Long.rotateLeft(lArray[n4], n8) & l2) & -1L << n8;
        } else {
            lArray[n6] = lArray[n6] & (l2 ^ 0xFFFFFFFFFFFFFFFFL) | Long.rotateLeft(lArray[n4], n8) & l2;
            lArray[++n6] = lArray[n4] << n8;
            int n9 = n6;
            lArray[n9] = lArray[n9] & -1L << 64 - n7;
        }
        if (n8 > 0) {
            for (int i2 = n4 + 1; i2 < lArray.length; ++i2) {
                int n10 = n6++;
                lArray[n10] = lArray[n10] | lArray[i2] >>> -n8;
                lArray[n6] = lArray[i2] << n8;
            }
        } else {
            for (int i3 = n4 + 1; i3 < lArray.length; ++i3) {
                lArray[++n6] = lArray[i3];
            }
        }
    }

    public static void d(long[] lArray, int n2, long[] lArray2, int n3, int n4) {
        int n5;
        int n6;
        if (n4 == 0) {
            return;
        }
        int n7 = n2 >>> 6;
        int n8 = n2 & 0x3F;
        int n9 = n3 >>> 6;
        int n10 = n3 & 0x3F;
        if (n8 + n4 <= 64) {
            N.c(lArray2, n3, n4, lArray[n7] >>> 64 - n4 - n8);
            return;
        }
        if (n10 + n4 <= 64) {
            int n11 = 64 - n8;
            N.c(lArray2, n3, n11, lArray[n7]);
            N.c(lArray2, n3 + n11, n4 - n11, lArray[n7 + 1] >>> 64 - n4 + n11);
            return;
        }
        if (n2 == n3) {
            if (n8 != 0) {
                long l2 = -1L >>> n8;
                lArray2[n9] = lArray2[n9] & (l2 ^ 0xFFFFFFFFFFFFFFFFL) | lArray[n7] & l2;
                ++n9;
                ++n7;
                n4 = n4 - 64 + n8;
            }
            int n12 = n4 >>> 6;
            System.arraycopy(lArray, n7, lArray2, n9, n12);
            int n13 = n4 & 0x3F;
            if (n13 > 0) {
                long l3 = -1L >>> n13;
                lArray2[n9 += n12] = lArray2[n9] & l3 | lArray[n7 += n12] & (l3 ^ 0xFFFFFFFFFFFFFFFFL);
            }
            return;
        }
        long l4 = -1L >>> n10;
        if (n10 < n8) {
            n6 = n8 - n10;
            lArray2[n9] = lArray2[n9] & (l4 ^ 0xFFFFFFFFFFFFFFFFL) | Long.rotateLeft(lArray[n7], n6) & l4;
            ++n7;
            n5 = 64 - n8;
            n8 = 0;
            n2 += n5;
            n3 += n5;
            n4 -= n5;
            l4 = -1L >>> (n10 += n5);
        }
        n6 = n10 - n8;
        lArray2[n9] = lArray2[n9] & (l4 ^ 0xFFFFFFFFFFFFFFFFL) | Long.rotateRight(lArray[n7], n6) & l4;
        ++n9;
        n5 = (n2 + n4 >>> 6) - 1;
        long l5 = -1L >>> n6;
        while (n7 < n5) {
            lArray2[n9] = lArray2[n9] & l5 | Long.rotateRight(lArray[n7], n6) & (l5 ^ 0xFFFFFFFFFFFFFFFFL);
            lArray2[n9] = lArray2[n9] & (l5 ^ 0xFFFFFFFFFFFFFFFFL) | Long.rotateRight(lArray[++n7], n6) & l5;
            ++n9;
        }
        if (n9 >= lArray2.length) {
            return;
        }
        int n14 = n3 + n4;
        if (n7 > n5) {
            long l6 = -1L >>> (n14 & 0x3F);
            lArray2[n9] = lArray2[n9] & l6 | Long.rotateRight(lArray[n7], n6) & (l6 ^ 0xFFFFFFFFFFFFFFFFL);
            return;
        }
        lArray2[n9] = lArray2[n9] & l5 | Long.rotateRight(lArray[n7], n6) & (l5 ^ 0xFFFFFFFFFFFFFFFFL);
        if (++n7 * 64 > n2 + n4 - 1) {
            return;
        }
        long l7 = -1L >>> (n14 & 0x3F);
        if (n9 < n14 - 1 >>> 6) {
            lArray2[n9] = lArray2[n9] & (l5 ^ 0xFFFFFFFFFFFFFFFFL) | Long.rotateRight(lArray[n7], n6) & l5;
            lArray2[++n9] = lArray2[n9] & l7 | Long.rotateRight(lArray[n7], n6) & (l7 ^ 0xFFFFFFFFFFFFFFFFL);
        } else if (l7 != -1L) {
            long l8 = (l7 ^ 0xFFFFFFFFFFFFFFFFL) & l5;
            lArray2[n9] = lArray2[n9] & (l8 ^ 0xFFFFFFFFFFFFFFFFL) | Long.rotateRight(lArray[n7], n6) & l8;
        } else {
            lArray2[n9] = lArray2[n9] & (l5 ^ 0xFFFFFFFFFFFFFFFFL) | Long.rotateRight(lArray[n7], n6) & l5;
        }
    }

    public static boolean d(long[] lArray, int n2) {
        int n3 = n2 >>> 6;
        return (lArray[n3] & Long.MIN_VALUE >>> (n2 &= 0x3F)) != 0L;
    }

    public static long k(long[] lArray, int n2) {
        int n3 = n2 >>> 6;
        return (lArray[n3] & Long.MIN_VALUE >>> (n2 &= 0x3F)) != 0L ? 1L : 0L;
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

    public static int i(long[] lArray, int n2, int n3) {
        int n4 = n2 >>> 6;
        int n5 = n2 & 0x3F;
        long l2 = lArray[n4] << n5;
        if (l2 != 0L) {
            return Long.numberOfLeadingZeros(l2) + n5;
        }
        int n6 = n3 >>> 6;
        while (lArray[++n4] == 0L && n4 < n6) {
        }
        int n7 = Long.numberOfLeadingZeros(lArray[n4]);
        int n8 = n4 * 64 + n7;
        return n8 <= n3 ? n8 : -1;
    }

    public static int a(long[] lArray, int n2, int n3, long l2, int n4, int n5) {
        int n6 = n4 + n5;
        int n7 = 0;
        int n8 = n3 - 1;
        while (n7 <= n8) {
            int n9 = n7 + n8 >>> 1;
            long l3 = N.g(lArray, n9 * n6 + n2, n4);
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

    public static boolean a(long l2, long l3, int n2) {
        int n3 = dq.l0(n2);
        long l4 = n3 == 63 ? -1L : -1L << n3 + 1 ^ 0xFFFFFFFFFFFFFFFFL;
        long l5 = (l2 ^ l3) & l4;
        return l5 != 0L;
    }

    public static int b(long l2, long l3, int n2) {
        int n3 = dq.l0(n2);
        long l4 = n3 == 63 ? -1L : -1L << n3 + 1 ^ 0xFFFFFFFFFFFFFFFFL;
        long l5 = (l2 ^ l3) & l4;
        return 64 - Long.numberOfLeadingZeros(l5);
    }

    public static int a(long l2, long l3, int n2, int n3) {
        int n4 = dq.l0(n3);
        long l4 = n4 == 63 ? -1L : -1L << n4 + 1 ^ 0xFFFFFFFFFFFFFFFFL;
        long l5 = (l2 ^ l3) & l4;
        int n5 = 64 - Long.numberOfLeadingZeros(l5);
        return n5 > n2 ? n5 : 0;
    }

    public static boolean b(long l2, long l3, int n2, int n3) {
        int n4 = dq.l0(n3);
        long l4 = n4 == 63 ? -1L : -1L << n4 + 1 ^ 0xFFFFFFFFFFFFFFFFL;
        long l5 = (l2 ^ l3) & l4;
        int n5 = 64 - Long.numberOfLeadingZeros(l5);
        return n5 > n2;
    }

    public static boolean d(long[] lArray, long[] lArray2, long[] lArray3) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            long l2 = lArray[i2];
            if (l2 >= lArray2[i2] && l2 <= lArray3[i2]) continue;
            return false;
        }
        return true;
    }

    public static boolean f(long[] lArray, long[] lArray2, int n2) {
        if (n2 == 64) {
            return true;
        }
        long l2 = -1L << n2;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            if (((lArray[i2] ^ lArray2[i2]) & l2) == 0L) continue;
            return false;
        }
        return true;
    }

    public static int s(int n2) {
        int n3 = n2 + aq.i1 >>> 6;
        int n4 = aq.i0;
        n3 = n3 / n4 * n4;
        return n3;
    }

    public static int n(long[] lArray) {
        return lArray.length * 8;
    }

    public static int u(int n2) {
        return n2 * 8;
    }

    public static void c(long[] lArray, int n2, long[] lArray2, int n3, int n4) {
        if (n4 < 10) {
            for (int i2 = 0; i2 < n4; ++i2) {
                lArray2[n3 + i2] = lArray[n2 + i2];
            }
        } else {
            System.arraycopy(lArray, n2, lArray2, n3, n4);
        }
    }

    public static String i(long l2) {
        return N.b(l2, 64);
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
            if ((i2 + 1) % 8 != 0 || i2 + 1 >= n2) continue;
            stringBuilder.append('.');
        }
        return stringBuilder.toString();
    }

    public static String e(long[] lArray, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (long l2 : lArray) {
            stringBuilder.append(N.b(l2, n2));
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
            stringBuilder.append(N.b(l2, n2));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static String l(long[] lArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (long l2 : lArray) {
            stringBuilder.append(N.b(l2, 64));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static String h(double[] dArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (double d2 : dArray) {
            stringBuilder.append(N.b(k0.e(d2), 64));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }
}

