/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.I;
import com.sheldera.practicebot.x.cD;
import com.sheldera.practicebot.x.ct;

public class cz<T> {
    public static final int kA = 8;
    private static final long kB = 255L;
    private static final int kC = 32;
    static final int kD = 0;
    static final int kE = 0;
    private Object[] eI;
    private short hg = 0;
    long[] eK = null;
    private long[] hh = null;
    private boolean hi = false;
    private byte eM = 0;

    static final int bw(int n2) {
        return n2;
    }

    static final int bx(int n2) {
        return n2 * 64;
    }

    protected cz(cz<T> cz2) {
        this.eI = E.a(cz2.eI);
        this.hg = cz2.hg;
        this.hi = cz2.hi;
        this.eM = cz2.eM;
        this.eK = ct.m(cz2.eK);
        this.hh = I.m(cz2.hh);
    }

    private cz() {
    }

    static <T> cz<T> a(cz<T> cz2) {
        return new cz<T>(cz2);
    }

    public static <T> cz<T> by(int n2) {
        cz<?> cz2 = cD.dD();
        cz2.l(cz.bi(n2) - 1, n2);
        return cz2;
    }

    static <T> cz<T> o(int n2, int n3) {
        cz<?> cz2 = cD.dD();
        cz2.l(n2, n3);
        return cz2;
    }

    static <T> cz<T> dA() {
        return new cz<T>();
    }

    void l(int n2, int n3) {
        this.eM = (byte)n2;
        this.hg = 0;
        this.hi = false;
        int n4 = this.e(2, 8);
        this.eK = ct.v(n4);
        this.hh = I.v(this.g(2, 8, n3));
        this.eI = E.am(2);
    }

    void bA() {
        ct.o(this.eK, null);
        I.o(this.hh, null);
        E.a(this.eI, null);
        cD.b(this);
    }

    int e(int n2, int n3) {
        int n4 = this.bJ();
        n4 = this.bE() ? (n4 += (0 + n3 * this.eM) * (1 << n3)) : (n4 += n2 * (cz.bw(n3) + n3 * this.eM));
        return n4;
    }

    int g(int n2, int n3, int n4) {
        return this.bE() ? n4 * (1 << n3) : n4 * n2;
    }

    static int bi(int n2) {
        return (n2 - 1) / 8 + 1;
    }

    static long e(long l2, int n2) {
        return l2 >>> n2 * 8 & 0xFFL;
    }

    static long f(long l2, int n2) {
        return l2 >> n2 * 8;
    }

    long d(int n2, long l2) {
        int n3 = this.bM() * 8;
        int n4 = this.a(n2, l2, 8);
        return ct.g(this.eK, n4, n3);
    }

    long e(int n2, long l2) {
        int n3 = this.bM() * 8;
        int n4 = this.a(n2, l2, 8);
        return ct.g(this.eK, n4, n3);
    }

    long b(int n2, long l2, long l3) {
        int n3 = this.bM() * 8;
        int n4 = this.a(n2, l2, 8);
        long l4 = ct.g(this.eK, n4, n3);
        long l5 = -1L << n3;
        return l3 & (l5 <<= 8) | l2 << n3 | l4;
    }

    long bj(int n2) {
        if (this.bE()) {
            return n2;
        }
        int n3 = this.f(n2, this.bJ(), 8);
        return ct.g(this.eK, n3, 8);
    }

    void a(long l2, long l3, long[] lArray, Object object) {
        int n2 = this.d(l2, 8);
        this.a(n2, l2, l3, lArray, object);
    }

    void a(int n2, long l2, long l3, long[] lArray, Object object) {
        this.a(l2, n2, l3, lArray, object, 8);
    }

    void a(int n2, long l2, long l3, cz<T> cz2) {
        int n3 = this.bM() * 8;
        int n4 = this.a(n2, l2, 8);
        ct.c(this.eK, n4, n3, l3);
        this.a(n2, cz2);
    }

    Object a(int n2, long[] lArray, Object object) {
        return this.b(n2, lArray, object);
    }

    Object d(int n2, Object object) {
        Object object2 = this.eI[n2];
        this.eI[n2] = object;
        return object2;
    }

    static int c(long l2, long l3, int n2) {
        if (n2 == 0) {
            return 0;
        }
        int n3 = n2 * 8 - 1;
        int n4 = ct.b(l2, l3, n3);
        return (n4 + 8 - 1) / 8;
    }

    static boolean d(long l2, long l3, int n2) {
        if (n2 == 0) {
            return false;
        }
        int n3 = n2 * 8 - 1;
        return ct.a(l2, l3, n3);
    }

    static int c(long l2, long l3, int n2, int n3) {
        int n4 = n2 - n3 - 1;
        if (n4 == 0) {
            return 0;
        }
        int n5 = (n3 + 1) * 8;
        int n6 = n2 * 8 - 1;
        int n7 = ct.a(l2, l3, n5, n6);
        return (n7 + 8 - 1) / 8;
    }

    static boolean d(long l2, long l3, int n2, int n3) {
        int n4 = n2 - n3 - 1;
        if (n4 == 0) {
            return false;
        }
        int n5 = (n3 + 1) * 8;
        int n6 = n2 * 8 - 1;
        return ct.b(l2, l3, n5, n6);
    }

    static long a(long l2, int n2, long l3) {
        long l4 = 255L;
        int n3 = n2 * 8;
        l4 = l4 << n3 ^ 0xFFFFFFFFFFFFFFFFL;
        return l3 & l4 | l2 << n3;
    }

    long e(long l2, long l3) {
        long l4 = 255L;
        int n2 = this.eM * 8;
        l4 = l4 << n2 ^ 0xFFFFFFFFFFFFFFFFL;
        return l3 & l4 | l2 << n2;
    }

    static long b(long l2, int n2, long l3) {
        int n3 = n2 * 8;
        long l4 = -1L << n3 ^ 0xFFFFFFFFFFFFFFFFL;
        return l3 & l4 | l2;
    }

    static long a(long l2, long l3, int n2, long l4) {
        int n3 = n2 * 8;
        long l5 = -1L << n3 ^ 0xFFFFFFFFFFFFFFFFL;
        return l4 & (l5 <<= 8) | l2 << n3 | l3;
    }

    Object bk(int n2) {
        return this.eI[n2];
    }

    Object f(int n2, long[] lArray) {
        I.e(this.hh, this.n(n2, lArray.length), lArray);
        return this.eI[n2];
    }

    void g(int n2, long[] lArray) {
        I.e(this.hh, this.n(n2, lArray.length), lArray);
    }

    private boolean h(int n2, int n3, int n4) {
        return this.j(n2, n3, n4);
    }

    private boolean i(int n2, int n3, int n4) {
        return !this.j(n2 + 2, n3, n4);
    }

    private boolean j(int n2, int n3, int n4) {
        long l2 = (long)(n3 * this.eM + 0 + 32 + cz.bx(n4)) * (1L << n3);
        long l3 = (long)(n3 * this.eM + cz.bw(n3) + 32 + cz.bx(n4)) * (long)n2;
        return n3 <= 31 && (double)l3 * 1.5 >= (double)l2;
    }

    void a(int n2, long l2, long l3, int n3) {
        int n4 = this.a(n2, l2, n3);
        ct.c(this.eK, n4, this.eM * n3, l3);
    }

    void a(int n2, cz<T> cz2) {
        this.eI[n2] = cz2;
    }

    Object b(int n2, long[] lArray, Object object) {
        Object object2 = this.eI[n2];
        I.d(lArray, this.hh, this.n(n2, lArray.length));
        this.eI[n2] = object;
        return object2;
    }

    void h(int n2, long[] lArray) {
        I.e(this.hh, n2 * lArray.length, lArray);
    }

    boolean b(int n2, long[] lArray, long l2) {
        int n3 = n2 * lArray.length;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            if (((this.hh[n3++] ^ lArray[i2]) & l2) == 0L) continue;
            return false;
        }
        return true;
    }

    private void k(int n2, int n3, int n4) {
        int n5 = this.bJ();
        int n6 = this.b(0L, n5, n3);
        this.g(true);
        long[] lArray = ct.v(this.e(n2 + 1, n3));
        long[] lArray2 = I.v(this.g(n2 + 1, n3, n4));
        T[] TArray = E.am(1 << n3);
        ct.d(this.eK, 0, lArray, 0, n5);
        int n7 = n3 * this.eM;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n8 = n5 + i2 * (cz.bw(n3) + n7);
            int n9 = (int)ct.g(this.eK, n8, cz.bw(n3));
            ct.d(this.eK, n8 + cz.bw(n3), lArray, n6 + n7 * n9, n7);
            int n10 = this.m(i2, n4);
            int n11 = this.g((long)n9, n4);
            I.b(this.hh, n10, lArray2, n11, n4);
            TArray[n9] = this.eI[i2];
        }
        this.eK = ct.o(this.eK, lArray);
        this.hh = I.o(this.hh, lArray2);
        this.eI = E.a(this.eI, TArray);
    }

    private Object a(int n2, int n3, int n4, long l2) {
        Object object = null;
        this.g(false);
        long[] lArray = ct.v(this.e(n2 - 1, n3));
        long[] lArray2 = I.v(this.g(n2 - 1, n3, n4));
        T[] TArray = E.am(n2 - 1);
        int n5 = this.bJ();
        int n6 = n5 + (1 << n3) * 0;
        ct.d(this.eK, 0, lArray, 0, n5);
        int n7 = n3 * this.eM;
        int n8 = 0;
        int n9 = 0;
        while ((long)n9 < 1L << n3) {
            if ((long)n9 == l2) {
                object = this.eI[n9];
            } else if (this.eI[n9] != null) {
                TArray[n8] = this.eI[n9];
                int n10 = n5 + n8 * (cz.bw(n3) + n7);
                ct.c(lArray, n10, cz.bw(n3), n9);
                ct.d(this.eK, n6 + n7 * n9, lArray, n10 + cz.bw(n3), n7);
                int n11 = this.g((long)n9, n4);
                int n12 = this.m(n8, n4);
                I.b(this.hh, n11, lArray2, n12, n4);
                ++n8;
            }
            ++n9;
        }
        this.eK = ct.o(this.eK, lArray);
        this.hh = I.o(this.hh, lArray2);
        this.eI = E.a(this.eI, TArray);
        return object;
    }

    void a(long l2, int n2, long l3, long[] lArray, Object object, int n3) {
        int n4 = this.bG();
        int n5 = lArray.length;
        if (!this.bE() && this.h(n4 + 1, n3, lArray.length)) {
            this.k(n4, n3, lArray.length);
        }
        this.bI();
        int n6 = this.bJ();
        if (this.bE()) {
            int n7 = this.b(l2, n6, n3);
            ct.c(this.eK, n7, this.eM * n3, l3);
            int n8 = this.g(l2, n5);
            I.d(lArray, this.hh, n8);
            this.eI[(int)l2] = object;
        } else {
            int n9 = -(n2 + 1);
            long[] lArray2 = this.eK = ct.g(this.eK, this.e(n4 + 1, n3));
            int n10 = this.f(n9, n6, n3);
            ct.c(lArray2, n10, cz.bw(n3) + n3 * this.eM);
            ct.c(lArray2, n10, cz.bw(n3), l2);
            int n11 = this.m(n9, n5);
            this.hh = I.e(this.hh, lArray, n11);
            ct.c(lArray2, n10 += cz.bw(n3), this.eM * n3, l3);
            this.eI = E.a(this.eI, n9, n4 + 1);
            this.eI[n9] = object;
        }
    }

    void d(int n2, long l2, long[] lArray) {
        long[] lArray2 = this.eK;
        int n3 = this.a(n2, l2, lArray.length);
        long l3 = -1L << this.eM;
        int n4 = 0;
        while (n4 < lArray.length) {
            int n5 = n4;
            lArray[n5] = lArray[n5] & l3;
            int n6 = n4++;
            lArray[n6] = lArray[n6] | ct.g(lArray2, n3, this.eM);
            n3 += this.eM;
        }
    }

    Object a(long l2, int n2, int n3, int n4) {
        Object object;
        int n5 = this.bG();
        if (this.bE() && this.i(n5, n4, n3)) {
            Object object2 = this.a(n5, n4, n3, l2);
            this.bH();
            return object2;
        }
        int n6 = this.bJ();
        if (this.bE()) {
            object = this.eI[(int)l2];
            this.eI[(int)l2] = null;
        } else {
            int n7 = this.f(n2, n6, n4);
            ct.d(this.eK, n7, cz.bw(n4) + n4 * this.eM);
            this.eK = ct.i(this.eK, this.e(n5 - 1, n4));
            object = this.eI[n2];
            this.eI = E.b(this.eI, n2, n5 - 1);
            int n8 = this.m(n2, n3);
            this.hh = I.e(this.hh, n8, n3);
        }
        this.bH();
        return object;
    }

    boolean bE() {
        return this.hi;
    }

    void g(boolean bl2) {
        this.hi = bl2;
    }

    int bG() {
        return this.hg;
    }

    private void bH() {
        this.hg = (short)(this.hg - 1);
    }

    private void bI() {
        this.hg = (short)(this.hg + 1);
    }

    int bJ() {
        return this.bK();
    }

    int bK() {
        return 0;
    }

    private int b(long l2, int n2, int n3) {
        return n2 + 0 * (1 << n3) + this.eM * n3 * (int)l2;
    }

    int f(int n2, int n3, int n4) {
        return n3 + (cz.bw(n4) + this.eM * n4) * n2;
    }

    int a(int n2, long l2, int n3) {
        int n4 = this.bJ();
        if (this.bE()) {
            return this.b(l2, n4, n3);
        }
        return this.f(n2, n4, n3) + cz.bw(n3);
    }

    private int g(long l2, int n2) {
        return (int)(l2 * (long)n2);
    }

    private int m(int n2, int n3) {
        return n2 * n3;
    }

    private int n(int n2, int n3) {
        return n2 * n3;
    }

    int d(long l2, int n2) {
        int n3 = this.bJ();
        if (this.bE()) {
            int n4 = (int)l2;
            return this.eI[n4] != null ? n4 : -n4 - 1;
        }
        return ct.a(this.eK, n3, this.bG(), l2, cz.bw(n2), n2 * this.eM);
    }

    int bl(int n2) {
        if (this.bE()) {
            int n3 = 0;
            while ((long)n3 < 1L << n2) {
                if (this.eI[n3] != null) {
                    return n3;
                }
                ++n3;
            }
            return -1;
        }
        return 0;
    }

    int bM() {
        return this.eM;
    }

    Object[] bO() {
        return this.eI;
    }

    long[] cF() {
        return this.hh;
    }
}

