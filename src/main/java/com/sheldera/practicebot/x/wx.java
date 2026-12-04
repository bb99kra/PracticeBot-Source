/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public class wx {
    public static long e(double d2) {
        long l2 = Double.doubleToRawLongBits(d2);
        return l2 >= 0L ? l2 : l2 ^ Long.MAX_VALUE;
    }

    public static long a(float f2) {
        int n2 = Float.floatToRawIntBits(f2);
        return n2 >= 0 ? (long)n2 : (long)(n2 ^ Integer.MAX_VALUE);
    }

    public static double g(long l2) {
        return Double.longBitsToDouble((double)l2 >= 0.0 ? l2 : l2 ^ Long.MAX_VALUE);
    }

    public static float h(long l2) {
        int n2 = (int)l2;
        return Float.intBitsToFloat((double)n2 >= 0.0 ? n2 : n2 ^ Integer.MAX_VALUE);
    }

    public static long[] b(double[] dArray, long[] lArray) {
        for (int i2 = 0; i2 < dArray.length; ++i2) {
            long l2 = Double.doubleToRawLongBits(dArray[i2]);
            lArray[i2] = l2 >= 0L ? l2 : l2 ^ Long.MAX_VALUE;
        }
        return lArray;
    }

    public static long[] a(float[] fArray, long[] lArray) {
        for (int i2 = 0; i2 < fArray.length; ++i2) {
            int n2 = Float.floatToRawIntBits(fArray[i2]);
            lArray[i2] = n2 >= 0 ? (long)n2 : (long)(n2 ^ Integer.MAX_VALUE);
        }
        return lArray;
    }

    public static double[] b(long[] lArray, double[] dArray) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            dArray[i2] = Double.longBitsToDouble((double)lArray[i2] >= 0.0 ? lArray[i2] : lArray[i2] ^ Long.MAX_VALUE);
        }
        return dArray;
    }

    public static float[] a(long[] lArray, float[] fArray) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            int n2 = (int)lArray[i2];
            fArray[i2] = Float.intBitsToFloat((double)n2 >= 0.0 ? n2 : n2 ^ Integer.MAX_VALUE);
        }
        return fArray;
    }

    public static long a(String string) {
        int n2;
        long l2 = 0L;
        for (n2 = 0; n2 < 6 && n2 < string.length(); ++n2) {
            l2 |= (long)((byte)string.charAt(n2));
            l2 <<= 8;
        }
        while (n2 < 6) {
            l2 <<= 8;
            ++n2;
        }
        l2 <<= 8;
        return l2 |= (long)(0xFFFF & string.hashCode());
    }

    public static long a(long l2, int n2) {
        long l3 = Long.reverse(l2);
        return l3 >>>= 64 - n2;
    }

    public static void a(long l2, long[] lArray, int n2, int n3, int n4) {
        long l3 = 1L << n4 - 1;
        long l4 = 0L;
        long l5 = 0L;
        for (int i2 = 0; i2 < n4; ++i2) {
            if ((i2 & 1) == 0) {
                l4 <<= 1;
                if ((l2 & l3) != 0L) {
                    l4 |= 1L;
                }
            } else {
                l5 <<= 1;
                if ((l2 & l3) != 0L) {
                    l5 |= 1L;
                }
            }
            l3 >>>= 1;
        }
        lArray[n2] = l4;
        lArray[n3] = l5;
    }

    public static long a(long[] lArray, int n2, int n3, int n4) {
        long l2 = 1L;
        long l3 = 0L;
        long l4 = lArray[n2];
        long l5 = lArray[n3];
        for (int i2 = n4 - 1; i2 >= 0; --i2) {
            if ((i2 & 1) == 0) {
                if ((l4 & 1L) == 1L) {
                    l3 |= l2;
                }
                l4 >>>= 1;
            } else {
                if ((l5 & 1L) == 1L) {
                    l3 |= l2;
                }
                l5 >>>= 1;
            }
            l2 <<= 1;
        }
        return l3;
    }

    public static long[] d(int n2, long[] lArray) {
        int n3 = lArray.length;
        int n4 = lArray.length * n2 + 63 >>> 6;
        long[] lArray2 = new long[n4];
        long l2 = 1L << n2 - 1;
        long l3 = Long.MIN_VALUE;
        int n5 = 0;
        int n6 = 0;
        for (int i2 = 0; i2 < n2 * n3; ++i2) {
            if ((lArray[n5] & l2) != 0L) {
                int n7 = n6;
                lArray2[n7] = lArray2[n7] | l3;
            } else {
                int n8 = n6;
                lArray2[n8] = lArray2[n8] & (l3 ^ 0xFFFFFFFFFFFFFFFFL);
            }
            if ((l3 >>>= 1) == 0L) {
                l3 = Long.MIN_VALUE;
                ++n6;
            }
            if (++n5 != n3) continue;
            n5 = 0;
            l2 >>>= 1;
        }
        return lArray2;
    }

    public static long[] a(int n2, int n3, long[] lArray) {
        long[] lArray2 = new long[n2];
        long l2 = 1L << n3 - 1;
        for (int i2 = 0; i2 < n3; ++i2) {
            for (int i3 = 0; i3 < lArray2.length; ++i3) {
                int n4 = i2 * lArray2.length + i3;
                boolean bl2 = wx.d(lArray, n4);
                if (!bl2) continue;
                int n5 = i3;
                lArray2[n5] = lArray2[n5] | l2;
            }
            l2 >>>= 1;
        }
        return lArray2;
    }

    public static boolean d(long[] lArray, int n2) {
        int n3 = n2 >>> 6;
        return (lArray[n3] & Long.MIN_VALUE >>> (n2 &= 0x3F)) != 0L;
    }

    public static boolean q(long l2, int n2) {
        return (l2 & Long.MIN_VALUE >>> n2) != 0L;
    }

    public static boolean g(long[] lArray, int n2, long[] lArray2) {
        int n3 = n2 >>> 6;
        long l2 = Long.MIN_VALUE >>> (n2 &= 0x3F);
        if ((lArray[n3] & l2) != 0L) {
            int n4 = n3;
            lArray2[n4] = lArray2[n4] | l2;
            return true;
        }
        int n5 = n3;
        lArray2[n5] = lArray2[n5] & (l2 ^ 0xFFFFFFFFFFFFFFFFL);
        return false;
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

    public static long a(long l2, int n2, boolean bl2) {
        if (bl2) {
            return l2 | Long.MIN_VALUE >>> n2;
        }
        return l2 & (Long.MIN_VALUE >>> n2 ^ 0xFFFFFFFFFFFFFFFFL);
    }

    public static long r(long l2, int n2) {
        return l2 | Long.MIN_VALUE >>> n2;
    }

    public static long s(long l2, int n2) {
        return l2 & (Long.MIN_VALUE >>> n2 ^ 0xFFFFFFFFFFFFFFFFL);
    }

    public static String e(long[] lArray, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (long l2 : lArray) {
            stringBuilder.append(wx.b(l2, n2));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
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
}

