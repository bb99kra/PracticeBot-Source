/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.k1;

public class l1 {
    static final int co = 5;
    static final int cp = 32;
    private static final int cq = 31;
    private static final long cr = 0xFFFFFFFFL;
    private static final long cs = -4294967296L;
    private static final int ct = 4;
    static int cu = 0;
    static int cv = 0;
    static int cw = 0;
    static int cx = 0;
    static long cy = 0L;

    public static long a(int[] nArray, int n2, int n3) {
        int n4 = n2 >>> 5;
        long l2 = (long)nArray[n4] & 0xFFFFFFFFL;
        int n5 = (n2 & 0x1F) + n3;
        if (n5 <= 32) {
            l2 >>>= 32 - n5;
        } else {
            l2 <<= 32;
            l2 |= (long)nArray[n4 + 1] & 0xFFFFFFFFL;
            if ((n5 -= 32) <= 32) {
                l2 >>>= 32 - n5;
            } else {
                int n6 = nArray[n4 + 2] >>> 32 - (n5 -= 32);
                l2 <<= n5;
                l2 |= (long)n6 & 0xFFFFFFFFL;
            }
        }
        return l2 &= -1L << n3 ^ 0xFFFFFFFFFFFFFFFFL;
    }

    public static void a(int[] nArray, int n2, int n3, long l2) {
        int n4;
        int n5 = n2 >>> 5;
        int n6 = 32 - (n2 & 0x1F);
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
            nArray[n8] = nArray[n8] & (int)(l4 ^ 0xFFFFFFFFFFFFFFFFL);
            n7 = n3 - (i2 + n6);
            l3 = n7 > 0 ? l2 >>> n7 : l2 << -n7;
            long l5 = (1L << n6) - 1L;
            int n9 = n5++;
            nArray[n9] = nArray[n9] | (int)(l3 &= l5);
            n6 = 32;
        }
    }

    public static void b(int[] nArray, int n2, int n3) {
        if (n3 == 0) {
            return;
        }
        ++cx;
        long l2 = System.currentTimeMillis();
        int n4 = nArray.length * 32 - n2 - n3;
        for (int i2 = 0; i2 < n4; ++i2) {
            int n5 = nArray.length * 32 - n3 - i2 - 1;
            int n6 = nArray.length * 32 - i2 - 1;
            l1.a(nArray, n6, l1.a(nArray, n5));
        }
        long l3 = System.currentTimeMillis();
        cy += l3 - l2;
    }

    public static void c(int[] nArray, int n2, int n3) {
        int n4;
        if (n3 == 0 || n2 + n3 >= nArray.length * 32) {
            return;
        }
        int n5 = n2 >>> 5;
        int n6 = n2 & 0x1F;
        int n7 = n2 + n3 >>> 5;
        int n8 = n2 + n3 & 0x1F;
        int n9 = n3 & 0x1F;
        int n10 = n3 >>> 5;
        if (n9 > 0) {
            for (n4 = nArray.length - 1; n4 > n7; --n4) {
                nArray[n4] = nArray[n4 - n10] >>> n9 | nArray[n4 - n10 - 1] << -n9;
            }
        } else {
            for (n4 = nArray.length - 1; n4 > n7; --n4) {
                nArray[n4] = nArray[n4 - n10];
            }
        }
        n4 = (int)(0xFFFFFFFFL >>> n8);
        if (n8 < n6) {
            int n11 = nArray[n5 + 1];
            nArray[n7] = nArray[n7] & ~n4 | Integer.rotateRight(nArray[n5], n9) & n4;
            int n12 = n4 >>> -n6;
            nArray[n7] = nArray[n7] & ~n12 | n11 >>> n9 & n12;
        } else {
            nArray[n7] = nArray[n7] & ~n4 | Integer.rotateRight(nArray[n5], n9) & n4;
        }
    }

    public static void d(int[] nArray, int n2, int n3) {
        int n4;
        if (n3 == 0) {
            return;
        }
        ++cx;
        long l2 = System.currentTimeMillis();
        int n5 = (int)Math.ceil((double)n3 / 32.0);
        int n6 = n2 >> 5;
        int n7 = nArray.length - (n6 + n5);
        int n8 = nArray[nArray.length - n5];
        if (n7 != 0) {
            System.arraycopy(nArray, n6, nArray, n6 + n5, n7);
            n4 = n5 * 32 - n3;
            l1.f(nArray, n2 + n3, n4);
            int n9 = 32 - n4;
            l1.b(new int[]{n8}, 0, nArray, (nArray.length - 1) * 32 + n9, n4);
        } else {
            n4 = n2 & 0x1F;
            if (n2 + n3 < nArray.length * 32) {
                int n10 = n2 + n3 & 0x1F;
                int n11 = 32 - n10;
                l1.b(new int[]{n8}, n4, nArray, (nArray.length - 1) * 32 + n10, n11);
            }
        }
        long l3 = System.currentTimeMillis();
        cy += l3 - l2;
    }

    public static void e(int[] nArray, int n2, int n3) {
        if (n3 == 0) {
            return;
        }
        l1.b(nArray, n2 + n3, nArray, n2, nArray.length * 32 - n2 - n3);
    }

    public static void f(int[] nArray, int n2, int n3) {
        if (n3 == 0 || n2 + n3 >= nArray.length * 32) {
            return;
        }
        int n4 = n2 + n3 >>> 5;
        int n5 = n2 + n3 & 0x1F;
        int n6 = n2 >>> 5;
        int n7 = n2 & 0x1F;
        int n8 = n3 & 0x1F;
        int n9 = (int)(0xFFFFFFFFL >>> n7);
        if (n7 <= n5) {
            nArray[n6] = (nArray[n6] & ~n9 | Integer.rotateLeft(nArray[n4], n8) & n9) & (int)(0xFFFFFFFFL << n8);
        } else {
            nArray[n6] = nArray[n6] & ~n9 | Integer.rotateLeft(nArray[n4], n8) & n9;
            nArray[++n6] = nArray[n4] << n8;
            int n10 = n6;
            nArray[n10] = nArray[n10] & (int)(0xFFFFFFFFL << 32 - n7);
        }
        if (n8 > 0) {
            for (int i2 = n4 + 1; i2 < nArray.length; ++i2) {
                int n11 = n6++;
                nArray[n11] = nArray[n11] | nArray[i2] >>> -n8;
                nArray[n6] = nArray[i2] << n8;
            }
        } else {
            for (int i3 = n4 + 1; i3 < nArray.length; ++i3) {
                nArray[++n6] = nArray[i3] << n8;
            }
        }
    }

    public static void a(int[] nArray, int n2, int[] nArray2, int n3, int n4) {
        if (n4 == 0) {
            return;
        }
        if (n2 < n3) {
            l1.a(nArray, n2, nArray2, n3, n4);
            return;
        }
        int n5 = n2 >>> 5;
        int n6 = n2 + n4 - 1 >>> 5;
        int n7 = n2 & 0x1F;
        int n8 = n3 >>> 5;
        int n9 = n3 & 0x1F;
        int n10 = n2 - n3 & 0x1F;
        int n11 = (int)(0xFFFFFFFFL >>> n9);
        int n12 = nArray[n5];
        if (n9 <= n7) {
            if (n9 + n4 < 32) {
                throw new UnsupportedOperationException();
            }
            int n13 = n8;
            nArray2[n13] = nArray2[n13] & ~n11;
            int n14 = n8;
            nArray2[n14] = nArray2[n14] | Integer.rotateLeft(n12, n10) & n11;
            int n15 = n8;
            nArray2[n15] = nArray2[n15] & (int)(0xFFFFFFFFL << n10);
        } else {
            int n16 = n8;
            nArray2[n16] = nArray2[n16] & ~n11;
            int n17 = n8++;
            nArray2[n17] = nArray2[n17] | Integer.rotateLeft(n12, n10) & n11;
            nArray2[n8] = n12 << n10;
            int n18 = n8;
            nArray2[n18] = nArray2[n18] & (int)(0xFFFFFFFFL << 32 - n9);
        }
        if (n6 > n5) {
            int n19;
            int n20 = (int)(0xFFFFFFFFL << n10);
            for (n19 = n5 + 1; n19 < n6; ++n19) {
                int n21 = n8++;
                nArray2[n21] = nArray2[n21] | Integer.rotateLeft(nArray[n19], n10) & ~n20;
                nArray2[n8] = nArray[n19] << n10 & n20;
            }
            n19 = n7 + n4 & 0x1F;
            int n22 = n9 + n4 & 0x1F;
            int n23 = nArray[n6];
            if (n19 <= n22) {
                int n24 = (int)(n22 == 0 ? 0xFFFFFFFFL : 0xFFFFFFFFL >>> n22 ^ 0xFFFFFFFFFFFFFFFFL);
                int n25 = (int)(0xFFFFFFFFL >>> n22 - n19);
                int n26 = n24 & n25;
                if (n10 == 0) {
                    // empty if block
                }
                int n27 = ++n8;
                nArray2[n27] = nArray2[n27] & ~n26;
                int n28 = n8;
                nArray2[n28] = nArray2[n28] | Integer.rotateLeft(n23, n10) & n26;
                int n29 = n8;
                nArray2[n29] = nArray2[n29] & (int)(0xFFFFFFFFL << n10);
            } else {
                int n30 = (int)(0xFFFFFFFFL >>> n22 ^ 0xFFFFFFFFFFFFFFFFL);
                int n31 = (int)(0xFFFFFFFFL >>> n22 - n19 + 32);
                int n32 = Integer.rotateLeft(n23, n10);
                int n33 = n8;
                nArray2[n33] = nArray2[n33] & ~n31;
                int n34 = n8++;
                nArray2[n34] = nArray2[n34] | n32 & n31;
                int n35 = n8;
                nArray2[n35] = nArray2[n35] & ~n30;
                int n36 = n8;
                nArray2[n36] = nArray2[n36] | n32 & n30;
            }
        }
    }

    public static void b(int[] nArray, int n2, int[] nArray2, int n3, int n4) {
        int n5;
        long l2;
        if (n4 == 0) {
            return;
        }
        long l3 = 0L;
        int n6 = n2 >>> 5;
        int n7 = 32 - (n2 & 0x1F);
        int n8 = n3 >>> 5;
        int n9 = n3 & 0x1F;
        int n10 = 32 - (n3 & 0x1F);
        int n11 = 0;
        int n12 = n4;
        int n13 = 0;
        int n14 = 0;
        if (n7 != 32) {
            l2 = (1L << n7) - 1L;
            l3 |= (long)nArray[n6] & l2;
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
        int n15 = n10 < n4 ? n10 : n4;
        boolean bl2 = false;
        boolean bl3 = false;
        while (!bl2 || !bl3) {
            if (n13 < n12) {
                l3 <<= 32;
                l3 |= (long)nArray[n6] & 0xFFFFFFFFL;
                n11 += 32;
                if ((n13 += 32) >= n12) {
                    bl2 = true;
                    if (n13 > n12) {
                        n5 = n13 - n12;
                        l3 >>>= n5;
                        n13 -= n5;
                        n11 -= n5;
                    }
                }
            } else {
                bl2 = true;
            }
            if (n9 + n11 < 32) break;
            long l4 = l3;
            l4 >>>= n11 - n15;
            if (n15 > n11) {
                l4 = l3 << n15 - n11;
                l2 = -1L << n15 - n11 ^ 0xFFFFFFFFFFFFFFFFL;
            }
            int n16 = n8;
            nArray2[n16] = nArray2[n16] & (int)l2;
            n10 = 32;
            int n17 = n8++;
            nArray2[n17] = nArray2[n17] | (int)(l4 &= 0xFFFFFFFFL);
            l2 = 0L;
            n14 += n15;
            n15 = 32;
            if ((n11 -= n15) > 32) {
                l4 = l3;
                l4 >>>= n11 - n15;
                int n18 = n8;
                nArray2[n18] = nArray2[n18] & (int)l2;
                int n19 = n8;
                nArray2[n19] = nArray2[n19] | (int)(l4 &= 0xFFFFFFFFL);
                n14 += n15;
                n11 -= n15;
            }
            ++n6;
            ++n8;
            if (n12 - n14 > 32) continue;
            bl3 = true;
        }
        if (n14 < n12) {
            n5 = n12 - n14;
            if (n14 == 0) {
                l2 = 0xFFFFFFFFL >>> n5 | 0xFFFFFFFF00000000L;
                l2 >>>= 32 - n10;
                l3 <<= n10 - n5;
            } else {
                l2 = 0xFFFFFFFFL >>> n5;
                l3 <<= 32 - n5;
            }
            int n20 = n8;
            nArray2[n20] = nArray2[n20] & (int)l2;
            int n21 = n8;
            nArray2[n21] = nArray2[n21] | (int)l3;
        }
    }

    public static boolean a(int[] nArray, int n2) {
        int n3 = n2 >>> 5;
        return ((long)nArray[n3] & 1L << 31 - (n2 &= 0x1F)) != 0L;
    }

    public static void a(int[] nArray, int n2, boolean bl2) {
        int n3 = n2 >>> 5;
        n2 &= 0x1F;
        if (bl2) {
            int n4 = n3;
            nArray[n4] = nArray[n4] | (int)(1L << 31 - n2);
        } else {
            int n5 = n3;
            nArray[n5] = nArray[n5] & (int)(1L << 31 - n2 ^ 0xFFFFFFFFFFFFFFFFL);
        }
    }

    public static int a(int[] nArray, int n2, int n3, long l2, int n4, int n5) {
        int n6 = n4 + n5;
        int n7 = 0;
        int n8 = n3 - 1;
        while (n7 <= n8) {
            int n9 = n7 + n8 >>> 1;
            long l3 = l1.a(nArray, n9 * n6 + n2, n4);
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

    public static int s(int n2) {
        int n3 = n2 + 63 >>> 6;
        return n3 <<= 1;
    }

    public static int[] b(int[] nArray, int n2) {
        int[] nArray2 = new int[l1.s(n2)];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        return nArray2;
    }

    public static int[] t(int n2) {
        int[] nArray = new int[l1.s(n2)];
        return nArray;
    }

    public static int[] c(int[] nArray, int n2) {
        if (l1.d(nArray, n2)) {
            return nArray;
        }
        return l1.b(nArray, n2);
    }

    public static boolean d(int[] nArray, int n2) {
        return nArray.length * 32 >= n2;
    }

    public static int[] e(int[] nArray, int n2) {
        int n3 = l1.s(n2);
        if (nArray.length == n3) {
            return nArray;
        }
        int[] nArray2 = new int[n3];
        System.arraycopy(nArray, 0, nArray2, 0, n3);
        return nArray2;
    }

    public static int a(int[] nArray) {
        return nArray.length * 4;
    }

    public static int u(int n2) {
        return n2 * 4;
    }

    public static String i(long l2) {
        return l1.b(l2, 32);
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

    public static String l(long[] lArray) {
        return l1.e(lArray, 64);
    }

    public static String e(long[] lArray, int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (long l2 : lArray) {
            stringBuilder.append(l1.b(l2, n2));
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
            stringBuilder.append(l1.b(l2, n2));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static String b(int[] nArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int n2 : nArray) {
            stringBuilder.append(l1.b(n2, 32));
            stringBuilder.append(", ");
        }
        return stringBuilder.toString();
    }

    public static String F() {
        return "Array create: " + k1.cu + "  exp:" + k1.cv + "  trm:" + k1.cw + "  oldRS:" + k1.cx + " / " + k1.cG;
    }
}

