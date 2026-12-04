/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aX;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.bR;
import java.util.function.BiFunction;

public class aY {
    private static final int hx = 32;
    private static final int hy = 0;
    private static final int hz = 0;
    public static final double hA = 2.0;
    private Object[] eI;
    private int eJ = 0;
    private long[] eK = null;
    private boolean eL = false;
    private byte hB = 0;
    private byte hC = 0;
    private static int eP = 0;
    private static int eQ = 0;

    static final int bm(int n2) {
        return n2;
    }

    private aY() {
    }

    protected aY(aY aY2, bR<?> bR2) {
        if (aY2.eI != null) {
            this.eI = bR2.df().a((Object[])aY2.eI);
        }
        this.eJ = aY2.eJ;
        this.eL = aY2.eL;
        this.hB = aY2.hB;
        this.hC = aY2.hC;
        if (aY2.eK != null) {
            this.eK = bR2.dg().m(aY2.eK);
        }
    }

    static aY cM() {
        return new aY();
    }

    private void a(int n2, int n3, int n4, bR<?> bR2) {
        this.hC = (byte)(n2 + 1);
        this.hB = (byte)(n3 + 1);
        this.eJ = 0;
        this.eL = false;
        int n5 = this.e(2, n4);
        this.eK = bR2.dg().v(n5);
        this.eI = bR2.df().am(2);
    }

    static aY b(int n2, int n3, int n4, bR<?> bR2) {
        aY aY2 = bR2.de().get();
        aY2.a(n3, n4, n2, bR2);
        return aY2;
    }

    private void a(bR<?> bR2) {
        bR2.dg().o(this.eK, null);
        bR2.df().a((T[])this.eI, (T[])null);
        this.eJ = 0;
        bR2.de().p(this);
    }

    int e(int n2, int n3) {
        int n4 = this.bJ();
        n4 = this.bE() ? (n4 += (0 + n3 * this.cP()) * (1 << n3)) : (n4 += n2 * (aY.bm(n3) + n3 * this.cP()));
        return n4;
    }

    private boolean a(int n2, long l2, long[] lArray) {
        int n3 = this.a(n2, l2, lArray.length);
        if (!this.i(n3, lArray.length)) {
            this.g(l2, lArray);
            return false;
        }
        long l3 = aY.bn(this.cP());
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            lArray[i2] = l3 & lArray[i2] | aX.g(this.eK, n3, this.cP());
            n3 += this.cP();
        }
        return true;
    }

    Object a(long[] lArray, Object object, bR<?> bR2) {
        int n2;
        Object object2;
        long l2 = aq.a(lArray, this.bM());
        int n3 = this.d(l2, lArray.length);
        if (n3 < 0) {
            bR2.cw();
            this.a(l2, n3, lArray, object, bR2);
            return null;
        }
        int n4 = lArray.length;
        if (this.bE()) {
            object2 = this.eI[(int)l2];
            n2 = this.b(l2, this.bJ(), n4);
        } else {
            object2 = this.eI[n3];
            n2 = this.e(n3, this.bJ(), n4);
        }
        if (object2 instanceof aY) {
            aY aY2 = (aY)object2;
            if (this.i(n2, n4)) {
                long l3 = this.ax(aY2.bM());
                return this.a(lArray, object, object2, n3, l2, bR2, n2, l3);
            }
            return object2;
        }
        if (this.bM() > 0) {
            long l4 = this.bC();
            return this.a(lArray, object, object2, n3, l2, bR2, n2, l4);
        }
        this.eI[n3] = object;
        return object2;
    }

    Object a(long[] lArray, boolean bl2, aY aY2, long[] lArray2, int[] nArray, bR<?> bR2) {
        int n2;
        int n3;
        Object object;
        long l2 = aq.a(lArray, this.bM());
        int n4 = lArray.length;
        if (this.bE()) {
            object = this.eI[(int)l2];
            if (object == null) {
                return null;
            }
            n3 = (int)l2;
            n2 = this.b(l2, this.bJ(), n4);
        } else {
            n3 = this.d(l2, lArray.length);
            if (n3 < 0) {
                return null;
            }
            object = this.eI[n3];
            n2 = this.e(n3, this.bJ(), n4);
        }
        if (object instanceof aY) {
            long l3;
            aY aY3 = (aY)object;
            if (this.i(n2, n4) && !this.a(n2, lArray, l3 = this.ax(aY3.bM()))) {
                return null;
            }
            return object;
        }
        long l4 = this.bC();
        if (!this.a(n2, lArray, l4)) {
            return null;
        }
        if (bl2) {
            return object;
        }
        return this.a(n3, l2, lArray, aY2, lArray2, nArray, object, bR2);
    }

    <T> Object a(long[] lArray, boolean bl2, aY aY2, bR<?> bR2, BiFunction<long[], ? super T, ? extends T> biFunction) {
        int n2;
        Object object;
        long l2 = aq.a(lArray, this.bM());
        int n3 = this.d(l2, lArray.length);
        if (n3 < 0) {
            if (bl2) {
                T t2 = biFunction.apply(lArray, null);
                if (t2 != null) {
                    bR2.cw();
                    this.a(l2, n3, lArray, t2, bR2);
                }
                return t2;
            }
            return null;
        }
        int n4 = lArray.length;
        if (this.bE()) {
            object = this.eI[(int)l2];
            n2 = this.b(l2, this.bJ(), n4);
        } else {
            object = this.eI[n3];
            n2 = this.e(n3, this.bJ(), n4);
        }
        if (object instanceof aY) {
            aY aY3 = (aY)object;
            if (this.i(n2, n4)) {
                long l3 = this.ax(aY3.bM());
                return this.a(lArray, object, bl2, aY2, n3, l2, bR2, n2, l3, biFunction);
            }
            return object;
        }
        if (this.bM() > 0) {
            long l4 = this.bC();
            return this.a(lArray, object, bl2, aY2, n3, l2, bR2, n2, l4, biFunction);
        }
        T t3 = biFunction.apply(lArray, (long[])aq.k(object));
        if (t3 == null) {
            this.a(n3, l2, lArray, aY2, null, null, object, bR2);
        } else {
            this.eI[n3] = t3;
        }
        return t3;
    }

    private boolean a(int n2, long[] lArray, long l2) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            long l3 = aX.g(this.eK, n2, this.cP());
            if (((l3 ^ lArray[i2]) & l2) != 0L) {
                return false;
            }
            n2 += this.cP();
        }
        return true;
    }

    private long bC() {
        return -1L << this.bM() ^ 0xFFFFFFFFFFFFFFFFL;
    }

    private long ax(int n2) {
        long l2 = -1L << this.bM() - n2 - 1 ^ 0xFFFFFFFFFFFFFFFFL;
        return l2 << n2 + 1;
    }

    private Object a(long[] lArray, Object object, Object object2, int n2, long l2, bR<?> bR2, int n3, long l3) {
        long[] lArray2 = bR2.dg().w(lArray.length);
        int n4 = this.a(lArray, n3, lArray2, l3);
        if (n4 == 0) {
            if (!(object2 instanceof aY)) {
                this.eI[n2] = object;
            }
            bR2.dg().o(lArray2);
            return object2;
        }
        aY aY2 = this.a(lArray, object, lArray2, object2, n4, bR2);
        bR2.dg().o(lArray2);
        this.a(n2, l2, lArray, aY2, bR2);
        bR2.cw();
        return null;
    }

    private <T> Object a(long[] lArray, Object object, boolean bl2, aY aY2, int n2, long l2, bR<?> bR2, int n3, long l3, BiFunction<long[], ? super T, ? extends T> biFunction) {
        long[] lArray2 = bR2.dg().w(lArray.length);
        int n4 = this.a(lArray, n3, lArray2, l3);
        if (n4 == 0) {
            bR2.dg().o(lArray2);
            if (object instanceof aY) {
                return object;
            }
            T t2 = biFunction.apply(lArray, (long[])aq.k(object));
            if (t2 != null) {
                this.eI[n2] = t2;
                return t2;
            }
            this.a(n2, l2, lArray, aY2, null, null, null, bR2);
            return null;
        }
        if (!bl2) {
            bR2.dg().o(lArray2);
            return null;
        }
        T t3 = biFunction.apply(lArray, null);
        if (t3 == null) {
            bR2.dg().o(lArray2);
            return null;
        }
        aY aY3 = this.a(lArray, t3, lArray2, object, n4, bR2);
        bR2.dg().o(lArray2);
        this.a(n2, l2, lArray, aY3, bR2);
        bR2.cw();
        return t3;
    }

    public aY a(long[] lArray, Object object, long[] lArray2, Object object2, int n2, bR<?> bR2) {
        long l2;
        int n3 = this.bM() - n2;
        int n4 = n2 - 1;
        aY aY2 = aY.b(lArray.length, n3, n4, bR2);
        long l3 = aq.a(lArray, n4);
        if (l3 < (l2 = aq.a(lArray2, n4))) {
            aY2.a(0, l3, lArray, object, bR2);
            aY2.a(1, l2, lArray2, object2, bR2);
        } else {
            aY2.a(0, l2, lArray2, object2, bR2);
            aY2.a(1, l3, lArray, object, bR2);
        }
        aY2.bI();
        aY2.bI();
        return aY2;
    }

    private static int b(long[] lArray, long[] lArray2, long l2) {
        long l3 = 0L;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            l3 |= lArray[i2] ^ lArray2[i2];
        }
        return 64 - Long.numberOfLeadingZeros(l3 & l2);
    }

    private int a(long[] lArray, int n2, long[] lArray2, long l2) {
        long l3 = 0L;
        long[] lArray3 = this.eK;
        int n3 = n2;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            long l4 = aX.g(lArray3, n3, this.cP());
            l3 |= lArray[i2] ^ l4;
            lArray2[i2] = l4;
            n3 += this.cP();
        }
        return 64 - Long.numberOfLeadingZeros(l3 & l2);
    }

    private Object a(int n2, long l2, long[] lArray, aY aY2, long[] lArray2, int[] nArray, Object object, bR<?> bR2) {
        int n3;
        int n4;
        int n5 = lArray.length;
        if (lArray2 != null) {
            n4 = aY.b(lArray, lArray2, -1L);
            if (n4 <= this.bM()) {
                return this.c(n2, l2, lArray2);
            }
            nArray[0] = n4;
        }
        bR2.cx();
        if (aY2 == null || this.bG() > 2) {
            return this.a(l2, n2, n5, bR2);
        }
        n4 = -1;
        long l3 = -1L;
        Object object2 = null;
        if (this.bE()) {
            for (n3 = 0; n3 < 1 << lArray.length; ++n3) {
                if (this.eI[n3] == null || n3 == n2) continue;
                n4 = n3;
                l3 = n3;
                object2 = this.eI[n3];
                break;
            }
        } else {
            n4 = n2 == 0 ? 1 : 0;
            n3 = this.f(n4, this.bJ(), n5);
            l3 = aX.g(this.eK, n3, aY.bm(n5));
            object2 = this.eI[n4];
        }
        long[] lArray3 = new long[n5];
        aX.c(lArray, 0, lArray3, 0, lArray.length);
        long l4 = aq.a(lArray, aY2.bM());
        int n6 = aY2.d(l4, n5);
        if (object2 instanceof aY) {
            this.a(n4, l3, lArray3);
            aY aY3 = (aY)object2;
            int n7 = this.bL() + 1 + aY3.bL();
            aY3.az(n7);
            aY2.a(n6, l4, lArray3, aY3, bR2);
        } else {
            this.b(n4, l3, lArray3);
            aY2.b(n6, l4, lArray3, object2, bR2);
        }
        this.a(bR2);
        return object;
    }

    private Object b(int n2, long l2, long[] lArray) {
        Object object = this.eI[n2];
        if (object instanceof aY) {
            this.a(n2, l2, lArray);
        } else {
            int n3 = this.a(n2, l2, lArray.length);
            long l3 = aY.bn(this.cP());
            int n4 = 0;
            while (n4 < lArray.length) {
                int n5 = n4;
                lArray[n5] = lArray[n5] & l3;
                int n6 = n4++;
                lArray[n6] = lArray[n6] | aX.g(this.eK, n3, this.cP());
                n3 += this.cP();
            }
        }
        return object;
    }

    Object b(long l2, long[] lArray) {
        int n2 = this.d(l2, lArray.length);
        if (n2 < 0) {
            return null;
        }
        return this.b(n2, l2, lArray);
    }

    Object a(int n2, long l2, long[] lArray, long[] lArray2) {
        Object object = this.eI[n2];
        if (object == null) {
            return null;
        }
        if (object instanceof aY) {
            this.a(n2, l2, lArray);
        } else {
            int n3 = this.a(n2, l2, lArray.length);
            long l3 = aY.bn(this.cP());
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                lArray2[i2] = lArray[i2] & l3 | aX.g(this.eK, n3, this.cP());
                n3 += this.cP();
            }
        }
        return object;
    }

    private boolean f(int n2, int n3) {
        return this.h(n2, n3);
    }

    private boolean g(int n2, int n3) {
        return !this.h(n2 + 2, n3);
    }

    private boolean h(int n2, int n3) {
        long l2 = (long)(n3 * this.cP() + 0 + 32) * (1L << n3);
        long l3 = (long)(n3 * this.cP() + aY.bm(n3) + 32) * (long)n2;
        return n3 <= 31 && (double)l3 * 2.0 >= (double)l2;
    }

    private void a(int n2, long l2, long[] lArray, Object object, bR<?> bR2) {
        int n3;
        int n4 = lArray.length;
        int n5 = this.bJ();
        if (this.bE()) {
            this.eI[(int)l2] = object;
            n3 = this.b(l2, n5, n4);
        } else {
            this.eI[n2] = object;
            n3 = this.f(n2, n5, n4);
            aX.c(this.eK, n3, aY.bm(n4), l2);
            n3 += aY.bm(n4);
        }
        if (object instanceof aY) {
            aY aY2 = (aY)object;
            int n6 = this.cP() - aY2.cP() - 1;
            aY2.az(n6);
            this.a(n2, l2, lArray, aY2.cN());
        } else if (this.cP() > 0) {
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                aX.c(this.eK, n3, this.cP(), lArray[i2]);
                n3 += this.cP();
            }
        }
    }

    private Object c(int n2, long l2, long[] lArray) {
        int n3 = this.a(n2, l2, lArray.length);
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            aX.c(this.eK, n3, this.cP(), lArray[i2]);
            n3 += this.cP();
        }
        return this.eI[n2];
    }

    private void a(int n2, long l2, long[] lArray, aY aY2, bR<?> bR2) {
        this.a(n2, l2, lArray, aY2.cN());
        this.eI[n2] = aY2;
    }

    private void a(int n2, long l2, long[] lArray, boolean bl2) {
        this.c(n2, l2, lArray);
        int n3 = lArray.length;
        int n4 = this.a(n2, l2, n3) + n3 * this.cP() - 1;
        this.b(this.eK, n4, bl2);
    }

    private void b(long[] lArray, int n2, boolean bl2) {
        aX.a(lArray, n2, bl2);
    }

    private boolean i(int n2, int n3) {
        return aX.d(this.eK, n2 + n3 * this.cP() - 1);
    }

    private void b(int n2, long l2, long[] lArray, Object object, bR<?> bR2) {
        this.eI[n2] = object;
        this.c(n2, l2, lArray);
    }

    private void a(int n2, int n3, bR<?> bR2) {
        int n4 = this.bJ();
        int n5 = this.b(0L, n4, n3);
        this.g(true);
        long[] lArray = bR2.dg().v(this.e(n2 + 1, n3));
        Object[] objectArray = bR2.df().am(1 << n3);
        aX.d(this.eK, 0, lArray, 0, n4);
        int n6 = n3 * this.cP();
        for (int i2 = 0; i2 < n2; ++i2) {
            int n7 = n4 + i2 * (aY.bm(n3) + n6);
            int n8 = (int)aX.g(this.eK, n7, aY.bm(n3));
            aX.d(this.eK, n7 + aY.bm(n3), lArray, n5 + n6 * n8, n6);
            objectArray[n8] = this.eI[i2];
        }
        this.eK = bR2.dg().o(this.eK, lArray);
        this.eI = bR2.df().a((Object[])this.eI, (Object[])objectArray);
    }

    private Object a(int n2, int n3, long l2, bR<?> bR2) {
        Object object = null;
        this.g(false);
        long[] lArray = bR2.dg().v(this.e(n2 - 1, n3));
        Object[] objectArray = bR2.df().am(n2 - 1);
        int n4 = this.bJ();
        int n5 = n4 + (1 << n3) * 0;
        aX.d(this.eK, 0, lArray, 0, n4);
        int n6 = n3 * this.cP();
        int n7 = 0;
        int n8 = 0;
        while ((long)n8 < 1L << n3) {
            if ((long)n8 == l2) {
                object = this.eI[n8];
            } else if (this.eI[n8] != null) {
                objectArray[n7] = this.eI[n8];
                int n9 = n4 + n7 * (aY.bm(n3) + n6);
                aX.c(lArray, n9, aY.bm(n3), n8);
                aX.d(this.eK, n5 + n6 * n8, lArray, n9 + aY.bm(n3), n6);
                ++n7;
            }
            ++n8;
        }
        this.eK = bR2.dg().o(this.eK, lArray);
        this.eI = bR2.df().a((Object[])this.eI, (Object[])objectArray);
        return object;
    }

    void a(long l2, int n2, long[] lArray, Object object, bR<?> bR2) {
        int n3 = lArray.length;
        int n4 = this.bG();
        if (!this.bE() && this.f(n4 + 1, n3)) {
            this.a(n4, n3, bR2);
        }
        this.bI();
        int n5 = this.bJ();
        if (this.bE()) {
            int n6 = this.b(l2, n5, n3);
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                aX.c(this.eK, n6 + this.cP() * i2, this.cP(), lArray[i2]);
            }
            this.eI[(int)l2] = object;
        } else {
            n2 = -(n2 + 1);
            long[] lArray2 = this.eK = bR2.dg().g(this.eK, this.e(n4 + 1, n3));
            int n7 = this.f(n2, n5, n3);
            aX.c(lArray2, n7, aY.bm(n3) + n3 * this.hB);
            aX.c(lArray2, n7, aY.bm(n3), l2);
            n7 += aY.bm(n3);
            for (int i3 = 0; i3 < lArray.length; ++i3) {
                aX.c(lArray2, n7, this.cP(), lArray[i3]);
                n7 += this.cP();
            }
            this.eI = bR2.df().a((Object[])this.eI, n2, n4 + 1);
            this.eI[n2] = object;
        }
    }

    Object a(int n2, long l2, long[] lArray, long[] lArray2, long[] lArray3, long[] lArray4) {
        Object object = this.eI[n2];
        if (object == null) {
            return null;
        }
        if (object instanceof aY) {
            return this.a(((aY)object).bL(), n2, l2, lArray, lArray3, lArray4) ? object : null;
        }
        if (this.b(n2, l2, lArray, lArray2, lArray3, lArray4)) {
            return object;
        }
        return null;
    }

    private boolean a(int n2, int n3, long l2, long[] lArray, long[] lArray2, long[] lArray3) {
        int n4 = lArray.length;
        int n5 = this.a(n3, l2, n4);
        if (!this.i(n5, n4)) {
            this.g(l2, lArray);
            return true;
        }
        long l3 = aY.bn(this.cP());
        long l4 = aY.bn(this.cP() - n2);
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            long l5 = lArray[i2] & l3 | aX.g(this.eK, n5, this.cP());
            long l6 = l5 & l4;
            if (l6 > lArray3[i2] || (l6 | l4 ^ 0xFFFFFFFFFFFFFFFFL) < lArray2[i2]) {
                return false;
            }
            lArray[i2] = l5;
            n5 += this.cP();
        }
        return true;
    }

    private static long bn(int n2) {
        return n2 == 64 ? 0L : -1L << n2;
    }

    private void g(long l2, long[] lArray) {
        aq.a(l2, this.bM(), lArray);
    }

    private boolean b(int n2, long l2, long[] lArray, long[] lArray2, long[] lArray3, long[] lArray4) {
        long[] lArray5 = this.eK;
        int n3 = this.a(n2, l2, lArray3.length);
        long l3 = aY.bn(this.cP());
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            long l4 = lArray[i2] & l3 | aX.g(lArray5, n3, this.cP());
            if (l4 < lArray3[i2] || l4 > lArray4[i2]) {
                return false;
            }
            lArray2[i2] = l4;
            n3 += this.cP();
        }
        return true;
    }

    private Object a(long l2, int n2, int n3, bR<?> bR2) {
        Object object;
        int n4 = this.bG();
        if (this.bE() && this.g(n4, n3)) {
            Object object2 = this.a(n4, n3, l2, bR2);
            this.bH();
            return object2;
        }
        int n5 = this.bJ();
        if (this.bE()) {
            object = this.eI[(int)l2];
            this.eI[(int)l2] = null;
        } else {
            int n6 = this.f(n2, n5, n3);
            aX.d(this.eK, n6, aY.bm(n3) + n3 * this.cP());
            this.eK = bR2.dg().i(this.eK, this.e(n4 - 1, n3));
            object = this.eI[n2];
            this.eI = bR2.df().b((Object[])this.eI, n2, n4 - 1);
        }
        this.bH();
        return object;
    }

    boolean bE() {
        return this.eL;
    }

    void g(boolean bl2) {
        this.eL = bl2;
    }

    public int bG() {
        return this.eJ;
    }

    public void bH() {
        --this.eJ;
    }

    public void bI() {
        ++this.eJ;
    }

    int bJ() {
        return this.bK();
    }

    private int bK() {
        return 0;
    }

    private int b(long l2, int n2, int n3) {
        return n2 + 0 * (1 << n3) + this.cP() * n3 * (int)l2;
    }

    private int e(int n2, int n3, int n4) {
        return n3 + (aY.bm(n4) + this.cP() * n4) * n2 + aY.bm(n4);
    }

    int f(int n2, int n3, int n4) {
        return n3 + (aY.bm(n4) + this.cP() * n4) * n2;
    }

    private int a(int n2, long l2, int n3) {
        int n4 = this.bJ();
        if (this.bE()) {
            return this.b(l2, n4, n3);
        }
        return this.f(n2, n4, n3) + aY.bm(n3);
    }

    int d(long l2, int n2) {
        if (this.bE()) {
            int n3 = (int)l2;
            return this.eI[n3] != null ? n3 : -n3 - 1;
        }
        int n4 = this.bJ();
        return aX.a(this.eK, n4, this.bG(), l2, aY.bm(n2), n2 * this.cP());
    }

    int bL() {
        return this.cO() - 1;
    }

    private boolean cN() {
        return this.bL() > 0;
    }

    private int cO() {
        return this.hC;
    }

    void az(int n2) {
        this.hC = (byte)(n2 + 1);
    }

    public int bM() {
        return this.hB - 1;
    }

    public int cP() {
        return this.hB;
    }

    Object[] bO() {
        return this.eI;
    }

    long[] cQ() {
        return this.eK;
    }
}

