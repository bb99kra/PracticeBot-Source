/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public class n1 {
    private static final int cT = 4;
    private static final int cU = 16;
    private static final int cV = 15;
    private static final long cW = 65535L;
    private static final long cX = -65536L;
    private static final int cY = 2;
    static int cu = 0;
    static int cv = 0;
    static int cw = 0;
    static int cx = 0;
    static long cy = 0L;

    public static long a(short[] sArray, int n2, int n3) {
        int n4 = n2 >>> 4;
        int n5 = 16 - (n2 & 0xF);
        long l2 = 0L;
        int n6 = 0;
        while (n6 < n3) {
            long l3 = (1L << n5) - 1L;
            if (n6 + n5 > n3) {
                int n7 = n6 + n5 - n3;
                long l4 = (1L << n7) - 1L;
                n6 += 100000;
                l2 <<= 16 - n7;
                l2 |= ((long)sArray[n4] & (l3 &= l4 ^ 0xFFFFFFFFFFFFFFFFL)) >>> n7;
            } else {
                n6 += n5;
                l2 <<= 16;
                l2 |= (long)sArray[n4] & l3;
            }
            n5 = 16;
            ++n4;
        }
        return l2;
    }

    public static void a(short[] sArray, int n2, int n3, long l2) {
        int n4;
        int n5 = n2 >>> 4;
        int n6 = 16 - (n2 & 0xF);
        for (int i2 = 0; i2 < n3; i2 += n4) {
            long l3;
            int n7;
            long l4 = (1L << n6) - 1L;
            n4 = n6;
            if (i2 + n4 > n3) {
                n7 = i2 + n6 - n3;
                l3 = (1L << n7) - 1L;
                l4 &= l3 ^ 0xFFFFFFFFFFFFFFFFL;
                n4 -= n7;
            }
            int n8 = n5;
            sArray[n8] = (short)(sArray[n8] & (short)(l4 ^ 0xFFFFFFFFFFFFFFFFL));
            n7 = n3 - (i2 + n6);
            l3 = n7 > 0 ? l2 >>> n7 : l2 << -n7;
            long l5 = (1L << n6) - 1L;
            int n9 = n5++;
            sArray[n9] = (short)(sArray[n9] | (short)(l3 &= l5));
            n6 = 16;
        }
    }

    public static void b(short[] sArray, int n2, int n3) {
        if (n3 == 0) {
            return;
        }
        if (n3 < 0) {
            throw new IllegalArgumentException();
        }
        ++cx;
        long l2 = System.currentTimeMillis();
        int n4 = sArray.length * 16 - n2 - n3;
        for (int i2 = 0; i2 < n4; ++i2) {
            int n5 = sArray.length * 16 - n3 - i2 - 1;
            int n6 = sArray.length * 16 - i2 - 1;
            n1.a(sArray, n6, n1.a(sArray, n5));
        }
        long l3 = System.currentTimeMillis();
        cy += l3 - l2;
    }

    public static void c(short[] sArray, int n2, int n3) {
        int n4;
        if (n3 == 0) {
            return;
        }
        if (n3 < 0) {
            throw new IllegalArgumentException();
        }
        ++cx;
        long l2 = System.currentTimeMillis();
        int n5 = (int)Math.ceil((double)n3 / 16.0);
        int n6 = n2 >> 4;
        int n7 = sArray.length - (n6 + n5);
        short s2 = sArray[sArray.length - n5];
        if (n7 != 0) {
            System.arraycopy(sArray, n6, sArray, n6 + n5, n7);
            n4 = n5 * 16 - n3;
            n1.d(sArray, n2 + n3, n4);
            int n8 = 16 - n4;
            n1.a(new short[]{s2}, 0, sArray, (sArray.length - 1) * 16 + n8, n4);
        } else {
            n4 = n2 & 0xF;
            if (n2 + n3 < sArray.length * 16) {
                int n9 = n2 + n3 & 0xF;
                int n10 = 16 - n9;
                n1.a(new short[]{s2}, n4, sArray, (sArray.length - 1) * 16 + n9, n10);
            }
        }
        long l3 = System.currentTimeMillis();
        cy += l3 - l2;
    }

    public static void d(short[] sArray, int n2, int n3) {
        if (n3 == 0) {
            return;
        }
        if (n3 < 0) {
            throw new IllegalArgumentException("nBits = " + n3);
        }
        n1.a(sArray, n2 + n3, sArray, n2, sArray.length * 16 - n2 - n3);
    }

    public static void a(short[] sArray, int n2, short[] sArray2, int n3) {
        int n4 = sArray.length * 16 - n2;
        n1.a(sArray, n2, sArray2, n3, n4);
    }

    public static void a(short[] sArray, int n2, short[] sArray2, int n3, int n4) {
        int n5;
        long l2;
        if (n4 == 0) {
            return;
        }
        boolean bl2 = false;
        if (n2 < 0 || n3 < 0) {
            throw new IllegalArgumentException("s=" + n2 + " t=" + n3);
        }
        if (n2 + n4 > sArray.length * 16 || n3 + n4 > sArray2.length * 16) {
            throw new IllegalArgumentException("s=" + n2 + " t=" + n3 + " len=" + n4 + "  srcLen/trgLen = " + sArray.length + " / " + sArray2.length + " // " + 16);
        }
        long l3 = 0L;
        int n6 = n2 >>> 4;
        int n7 = 16 - (n2 & 0xF);
        int n8 = n3 >>> 4;
        int n9 = n3 & 0xF;
        int n10 = 16 - (n3 & 0xF);
        int n11 = 0;
        int n12 = n4;
        int n13 = 0;
        int n14 = 0;
        if (n7 != 16) {
            l2 = (1L << n7) - 1L;
            l3 |= (long)sArray[n6] & l2;
            n11 = n7;
            n13 = n7;
            ++n6;
            if (n13 > n12) {
                l3 >>>= n13 - n12;
                n13 = n12;
                n11 = n12;
            }
        }
        l2 = (1L << n10) - 1L;
        l2 ^= 0xFFFFFFFFFFFFFFFFL;
        int n15 = Math.min(n10, n4);
        boolean bl3 = false;
        boolean bl4 = false;
        while (!bl3 || !bl4) {
            if (n13 < n12) {
                l3 <<= 16;
                l3 |= (long)sArray[n6] & 0xFFFFL;
                n11 += 16;
                if ((n13 += 16) >= n12) {
                    bl3 = true;
                    if (n13 > n12) {
                        n5 = n13 - n12;
                        l3 >>>= n5;
                        n13 -= n5;
                        n11 -= n5;
                    }
                }
            } else {
                bl3 = true;
            }
            if (n9 + n11 < 16) break;
            long l4 = l3;
            l4 >>>= n11 - n15;
            if (n15 > n11) {
                l4 = l3 << n15 - n11;
                l2 = -1L << n15 - n11 ^ 0xFFFFFFFFFFFFFFFFL;
            }
            int n16 = n8;
            sArray2[n16] = (short)(sArray2[n16] & (short)l2);
            n10 = 16;
            int n17 = n8++;
            sArray2[n17] = (short)(sArray2[n17] | (short)(l4 &= 0xFFFFL));
            l2 = 0L;
            n11 -= n15;
            n15 = 16;
            ++n6;
            if (n12 - (n14 += n15) > 16) continue;
            bl4 = true;
        }
        if (n14 < n12) {
            n5 = n12 - n14;
            if (n14 == 0) {
                l2 = 65535L >>> n5 | 0xFFFFFFFFFFFF0000L;
                l2 >>>= 16 - n10;
                l3 <<= n10 - n5;
            } else {
                l2 = 65535L >>> n5;
                l3 <<= 16 - n5;
            }
            int n18 = n8;
            sArray2[n18] = (short)(sArray2[n18] & (short)l2);
            int n19 = n8;
            sArray2[n19] = (short)(sArray2[n19] | (short)l3);
        }
    }

    public static void b(short[] sArray, int n2, short[] sArray2, int n3, int n4) {
        if (n4 == 0) {
            return;
        }
        boolean bl2 = false;
        if (n2 < 0 || n3 < 0) {
            throw new IllegalArgumentException("s=" + n2 + " t=" + n3);
        }
        if (n2 + n4 > sArray.length * 16 || n3 + n4 > sArray2.length * 16) {
            throw new IllegalArgumentException("s=" + n2 + " t=" + n3 + " len=" + n4);
        }
        long l2 = 0L;
        int n5 = 16 - (n2 & 0xF);
        int n6 = n3 & 0xF;
        int n7 = 16 - (n3 & 0xF);
        boolean bl3 = false;
        int n8 = n4;
        boolean bl4 = false;
        boolean bl5 = false;
        int n9 = n2 + n4 - 1 >>> 4;
        int n10 = n3 + n4 - 1 >>> 4;
        int n11 = n2 + n4 - 1 & 0xF;
        int n12 = n3 + n4 - 1 & 0xF;
        if (n11 != 15 && n11 + 1 - n8 >= 0) {
            l2 = (long)sArray[n9] & 0xFFFFL;
            long l3 = 65535L >>> n4 | 0xFFFFFFFFFFFF0000L;
            l2 >>>= n12 - n11;
            int n13 = n10;
            sArray2[n13] = (short)(sArray2[n13] & (short)l3);
            int n14 = n10;
            sArray2[n14] = (short)(sArray2[n14] | (short)(l2 &= (l3 >>>= n12 + 1 - n4) ^ 0xFFFFFFFFFFFFFFFFL));
            return;
        }
        throw new RuntimeException();
    }

    public static boolean a(short[] sArray, int n2) {
        int n3 = n2 >>> 4;
        return ((long)sArray[n3] & 1L << 15 - (n2 &= 0xF)) != 0L;
    }

    public static void a(short[] sArray, int n2, boolean bl2) {
        int n3 = n2 >>> 4;
        n2 &= 0xF;
        if (bl2) {
            int n4 = n3;
            sArray[n4] = (short)(sArray[n4] | (short)(1L << 15 - n2));
        } else {
            int n5 = n3;
            sArray[n5] = (short)(sArray[n5] & (short)(1L << 15 - n2 ^ 0xFFFFFFFFFFFFFFFFL));
        }
    }

    public static int a(short[] sArray, int n2, int n3, int n4, int n5) {
        int n6 = 0;
        int n7 = n3 - 1;
        while (n6 <= n7) {
            int n8 = n6 + n7 >>> 1;
            long l2 = n1.a(sArray, n8 * n5 + n2, n5);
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

    public static int s(int n2) {
        int n3 = n2 >>> 3;
        if ((n3 >>>= 3) * 8 * 8 < n2) {
            ++n3;
        }
        n3 <<= 3;
        return n3 >>>= 1;
    }

    public static short[] b(short[] sArray, int n2) {
        short[] sArray2 = new short[n1.s(n2)];
        System.arraycopy(sArray, 0, sArray2, 0, sArray.length);
        ++cv;
        return sArray2;
    }

    public static short[] x(int n2) {
        short[] sArray = new short[n1.s(n2)];
        ++cu;
        return sArray;
    }

    public static short[] c(short[] sArray, int n2) {
        if (n1.d(sArray, n2)) {
            return sArray;
        }
        return n1.b(sArray, n2);
    }

    public static boolean d(short[] sArray, int n2) {
        return sArray.length * 16 >= n2;
    }

    public static short[] e(short[] sArray, int n2) {
        int n3 = n1.s(n2);
        if (sArray.length == n3) {
            return sArray;
        }
        if (sArray.length < n3) {
            throw new IllegalStateException();
        }
        short[] sArray2 = new short[n3];
        System.arraycopy(sArray, 0, sArray2, 0, n3);
        ++cw;
        return sArray2;
    }

    public static int a(short[] sArray) {
        return sArray.length * 2;
    }

    public static int u(int n2) {
        return n2 * 2;
    }

    public static String i(long l2) {
        return n1.b(l2, 32);
    }

    public static String b(long l2, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < n2; ++i2) {
            long l3 = 1L << n2 - i2 - 1;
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
            stringBuilder.append(n1.b(l2, n2));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static String b(short[] sArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (short s2 : sArray) {
            stringBuilder.append(n1.b(s2, 16));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }
}

