/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public class l0 {
    public static final int cj = 3;
    public static final int ck = 8;
    public static final int cl = 7;
    public static final int cm = 255;
    public static final int cn = 65280;

    public static long a(byte[] byArray, int n2, int n3) {
        int n4 = n2 >>> 3;
        int n5 = 8 - (n2 & 7);
        long l2 = 0L;
        int n6 = 0;
        while (n6 < n3) {
            int n7 = (1 << n5) - 1;
            if (n6 + n5 > n3) {
                int n8 = n6 + n5 - n3;
                int n9 = (1 << n8) - 1;
                n6 += 100000;
                l2 <<= 8 - n8;
                l2 |= (long)((byArray[n4] & (n7 &= ~n9)) >>> n8);
            } else {
                n6 += n5;
                l2 <<= 8;
                l2 |= (long)(byArray[n4] & n7);
            }
            n5 = 8;
            ++n4;
        }
        return l2;
    }

    public static void a(byte[] byArray, int n2, int n3, long l2) {
        int n4;
        int n5 = n2 >>> 3;
        int n6 = 8 - (n2 & 7);
        for (int i2 = 0; i2 < n3; i2 += n4) {
            int n7;
            int n8 = (1 << n6) - 1;
            n4 = n6;
            if (i2 + n4 > n3) {
                n7 = i2 + n6 - n3;
                int n9 = (1 << n7) - 1;
                n8 &= ~n9;
                n4 -= n7;
            }
            int n10 = n5;
            byArray[n10] = (byte)(byArray[n10] & (byte)(~n8));
            n7 = n3 - (i2 + n6);
            long l3 = n7 > 0 ? l2 >>> n7 : l2 << -n7;
            long l4 = (1L << n6) - 1L;
            int n11 = n5++;
            byArray[n11] = (byte)(byArray[n11] | (byte)(l3 &= l4));
            n6 = 8;
        }
    }

    public static void b(byte[] byArray, int n2, int n3) {
        if (n3 == 0) {
            return;
        }
        if (n3 < 0) {
            throw new IllegalArgumentException();
        }
        int n4 = byArray.length * 8 - n2 - n3;
        for (int i2 = 0; i2 < n4; ++i2) {
            int n5 = byArray.length * 8 - n3 - i2 - 1;
            int n6 = byArray.length * 8 - i2 - 1;
            l0.a(byArray, n6, l0.a(byArray, n5));
        }
    }

    public static void c(byte[] byArray, int n2, int n3) {
        if (n3 == 0) {
            return;
        }
        if (n3 < 0) {
            throw new IllegalArgumentException();
        }
        l0.a(byArray, n2 + n3, byArray, n2, byArray.length * 8 - n2 - n3);
    }

    public static void a(byte[] byArray, int n2, byte[] byArray2, int n3) {
        int n4 = byArray.length * 8 - n2;
        l0.a(byArray, n2, byArray2, n3, n4);
    }

    public static void a(byte[] byArray, int n2, byte[] byArray2, int n3, int n4) {
        int n5;
        int n6;
        if (n4 == 0) {
            return;
        }
        boolean bl2 = false;
        if (n2 < 0 || n3 < 0) {
            throw new IllegalArgumentException("s=" + n2 + " t=" + n3);
        }
        if (n2 + n4 > byArray.length * 8 || n3 + n4 > byArray2.length * 8) {
            throw new IllegalArgumentException("s=" + n2 + " t=" + n3 + " len=" + n4);
        }
        long l2 = 0L;
        int n7 = n2 >>> 3;
        int n8 = 8 - (n2 & 7);
        int n9 = n3 >>> 3;
        int n10 = n3 & 7;
        int n11 = 8 - (n3 & 7);
        int n12 = 0;
        int n13 = n4;
        int n14 = 0;
        int n15 = 0;
        if (n8 != 8) {
            n6 = (1 << n8) - 1;
            l2 |= (long)(byArray[n7] & n6);
            n12 = n8;
            n14 = n8;
            ++n7;
            if (n14 > n13) {
                l2 >>>= n14 - n13;
                n14 = n13;
                n12 = n13;
            }
        }
        n6 = (1 << n11) - 1;
        n6 ^= 0xFFFFFFFF;
        int n16 = n11 < n4 ? n11 : n4;
        boolean bl3 = false;
        boolean bl4 = false;
        while (!bl3 || !bl4) {
            if (n14 < n13) {
                l2 <<= 8;
                l2 |= (long)(byArray[n7] & 0xFF);
                n12 += 8;
                if ((n14 += 8) >= n13) {
                    bl3 = true;
                    if (n14 > n13) {
                        n5 = n14 - n13;
                        l2 >>>= n5;
                        n14 -= n5;
                        n12 -= n5;
                    }
                }
            } else {
                bl3 = true;
            }
            if (n10 + n12 < 8) break;
            long l3 = l2;
            l3 >>>= n12 - n16;
            int n17 = n9;
            byArray2[n17] = (byte)(byArray2[n17] & (byte)n6);
            n11 = 8;
            int n18 = n9++;
            byArray2[n18] = (byte)(byArray2[n18] | (byte)(l3 &= 0xFFL));
            n6 = 0;
            n12 -= n16;
            n16 = 8;
            ++n7;
            if (n13 - (n15 += n16) > 8) continue;
            bl4 = true;
        }
        if (n15 < n13) {
            n5 = n13 - n15;
            if (n15 == 0) {
                n6 = 255 >>> n5 | 0xFF00;
                n6 >>>= 8 - n11;
                l2 <<= n11 - n5;
            } else {
                n6 = 255 >>> n5;
                l2 <<= 8 - n5;
            }
            int n19 = n9;
            byArray2[n19] = (byte)(byArray2[n19] & (byte)n6);
            int n20 = n9;
            byArray2[n20] = (byte)(byArray2[n20] | (byte)l2);
        }
    }

    public static void b(byte[] byArray, int n2, byte[] byArray2, int n3, int n4) {
        if (n4 == 0) {
            return;
        }
        boolean bl2 = false;
        if (n2 < 0 || n3 < 0) {
            throw new IllegalArgumentException("s=" + n2 + " t=" + n3);
        }
        if (n2 + n4 > byArray.length * 8 || n3 + n4 > byArray2.length * 8) {
            throw new IllegalArgumentException("s=" + n2 + " t=" + n3 + " len=" + n4);
        }
        long l2 = 0L;
        int n5 = 8 - (n2 & 7);
        int n6 = n3 & 7;
        int n7 = 8 - (n3 & 7);
        boolean bl3 = false;
        int n8 = n4;
        boolean bl4 = false;
        boolean bl5 = false;
        int n9 = n2 + n4 - 1 >>> 3;
        int n10 = n3 + n4 - 1 >>> 3;
        int n11 = n2 + n4 - 1 & 7;
        int n12 = n3 + n4 - 1 & 7;
        if (n11 != 7 && n11 + 1 - n8 >= 0) {
            l2 = byArray[n9] & 0xFF;
            long l3 = 255 >>> n4 | 0xFF00;
            l2 >>>= n12 - n11;
            int n13 = n10;
            byArray2[n13] = (byte)(byArray2[n13] & (byte)l3);
            int n14 = n10;
            byArray2[n14] = (byte)(byArray2[n14] | (byte)(l2 &= (l3 >>>= n12 + 1 - n4) ^ 0xFFFFFFFFFFFFFFFFL));
            return;
        }
        throw new RuntimeException();
    }

    public static boolean a(byte[] byArray, int n2) {
        int n3 = n2 >>> 3;
        return ((long)byArray[n3] & 1L << 7 - (n2 &= 7)) != 0L;
    }

    public static void a(byte[] byArray, int n2, boolean bl2) {
        int n3 = n2 >>> 3;
        n2 &= 7;
        if (bl2) {
            int n4 = n3;
            byArray[n4] = (byte)(byArray[n4] | (byte)(1L << 7 - n2));
        } else {
            int n5 = n3;
            byArray[n5] = (byte)(byArray[n5] & (byte)(1L << 7 - n2 ^ 0xFFFFFFFFFFFFFFFFL));
        }
    }

    public static int a(byte[] byArray, int n2, int n3, int n4, int n5) {
        int n6 = 0;
        int n7 = n3 - 1;
        while (n6 <= n7) {
            int n8 = n6 + n7 >>> 1;
            long l2 = l0.a(byArray, n8 * n5 + n2, n5);
            if (l2 < (long)n4) {
                n6 = n8 + 1;
                continue;
            }
            if (l2 > (long)n4) {
                n7 = n8 - 1;
                continue;
            }
            return n8;
        }
        return -(n6 + 1);
    }

    public static String a(byte[] byArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (byte by2 : byArray) {
            for (int i2 = 0; i2 < 8; ++i2) {
                long l2 = 1L << (int)((long)(8 - i2 - 1));
                if (((long)by2 & l2) != 0L) {
                    stringBuilder.append("1");
                    continue;
                }
                stringBuilder.append("0");
            }
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static String i(long l2) {
        int n2 = 32;
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < 32; ++i2) {
            long l3 = 1L << 32 - i2 - 1;
            if ((l2 & l3) != 0L) {
                stringBuilder.append("1");
            } else {
                stringBuilder.append("0");
            }
            if (i2 % 8 != 0) continue;
            stringBuilder.append('.');
        }
        return stringBuilder.toString();
    }
}

