/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.I;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.bS;
import com.sheldera.practicebot.x.cD;
import com.sheldera.practicebot.x.cb;
import com.sheldera.practicebot.x.cs;
import com.sheldera.practicebot.x.cu;
import com.sheldera.practicebot.x.cv;
import com.sheldera.practicebot.x.cx;
import com.sheldera.practicebot.x.cz;
import com.sheldera.practicebot.x.g;
import com.sheldera.practicebot.x.h;
import com.sheldera.practicebot.x.t;

public class bT {
    private static final int iK = 32;
    private static final int iL = 0;
    private static final int iM = 0;
    public static final double iN = 2.0;
    public static final int iO = 150;
    private Object[] eI;
    private int eJ = 0;
    private long[] eK = null;
    private boolean eL = false;
    private byte hB = 0;
    private byte hC = 0;
    private cz<Object> iP = null;
    private static int eP = 0;
    private static int eQ = 0;

    private static final boolean bq(int n2) {
        return n2 >= 150;
    }

    private static final boolean br(int n2) {
        return n2 <= 120;
    }

    static final int bs(int n2) {
        return n2;
    }

    private bT() {
    }

    protected bT(bT bT2) {
        if (bT2.eI != null) {
            this.eI = E.a(bT2.eI);
        }
        this.eJ = bT2.eJ;
        this.eL = bT2.eL;
        this.hB = bT2.hB;
        this.hC = bT2.hC;
        if (bT2.iP != null) {
            throw new UnsupportedOperationException();
        }
        if (bT2.eK != null) {
            this.eK = bS.m(bT2.eK);
        }
    }

    static bT di() {
        return new bT();
    }

    private void b(int n2, int n3, int n4) {
        this.hC = (byte)(n2 + 1);
        this.hB = (byte)(n3 + 1);
        this.eJ = 0;
        this.iP = null;
        this.eL = false;
        int n5 = this.e(2, n4);
        this.eK = bS.v(n5);
        this.eI = E.am(2);
    }

    static bT l(int n2, int n3, int n4) {
        bT bT2 = cb.dn();
        bT2.b(n3, n4, n2);
        return bT2;
    }

    static bT a(bT bT2) {
        return new bT(bT2);
    }

    <T> t<T> g(long[] lArray, T t2) {
        return new t<T>(lArray, t2);
    }

    private void bA() {
        bS.o(this.eK, null);
        E.a(this.eI, null);
        this.eJ = 0;
        cb.c(this);
        this.iP = null;
    }

    int e(int n2, int n3) {
        int n4 = this.bJ();
        n4 = this.bE() ? (n4 += (0 + n3 * this.cP()) * (1 << n3)) : (this.bF() ? (n4 += 0) : (n4 += n2 * (bT.bs(n3) + n3 * this.cP())));
        return n4;
    }

    private int bB() {
        return this.bJ();
    }

    boolean a(int n2, long l2, long[] lArray) {
        int n3 = this.a(n2, l2, lArray.length);
        if (!this.i(n3, lArray.length)) {
            this.g(l2, lArray);
            return false;
        }
        long l3 = bT.bn(this.cP());
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            lArray[i2] = l3 & lArray[i2] | bS.g(this.eK, n3, this.cP());
            n3 += this.cP();
        }
        return true;
    }

    Object a(long[] lArray, Object object, cs<?> cs2) {
        int n2;
        Object object2;
        long l2 = aq.a(lArray, this.bM());
        if (this.bF()) {
            Object object3 = this.d(l2, lArray, object);
            if (object3 == null) {
                cs2.cw();
            }
            return object3;
        }
        int n3 = this.d(l2, lArray.length);
        if (n3 < 0) {
            cs2.cw();
            this.a(l2, n3, lArray, object);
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
        if (object2 instanceof bT) {
            bT bT2 = (bT)object2;
            if (this.i(n2, n4)) {
                long l3 = this.ax(bT2.bM());
                return this.a(lArray, object, object2, n3, l2, cs2, n2, l3);
            }
            return object2;
        }
        if (this.bM() > 0) {
            long l4 = this.bC();
            return this.a(lArray, object, object2, n3, l2, cs2, n2, l4);
        }
        this.eI[n3] = object;
        return object2;
    }

    Object a(long[] lArray, boolean bl2, bT bT2, long[] lArray2, int[] nArray, cs<?> cs2) {
        int n2;
        int n3;
        Object object;
        long l2 = aq.a(lArray, this.bM());
        if (this.bF()) {
            if (bl2) {
                return this.c(l2, lArray);
            }
            Object object2 = this.a(l2, lArray, lArray2, nArray);
            if (object2 != null && !(object2 instanceof bT)) {
                cs2.cx();
                if (this.bG() == 1) {
                    this.a(lArray, bT2, cs2);
                }
            }
            return object2;
        }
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
        if (object instanceof bT) {
            long l3;
            bT bT3 = (bT)object;
            if (this.i(n2, n4) && !this.a(n2, lArray, l3 = this.ax(bT3.bM()))) {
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
        return this.a(n3, l2, lArray, bT2, lArray2, nArray, object, cs2);
    }

    private boolean a(int n2, long[] lArray, long l2) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            long l3 = bS.g(this.eK, n2, this.cP());
            if (((l3 ^ lArray[i2]) & l2) != 0L) {
                return false;
            }
            n2 += this.cP();
        }
        return true;
    }

    public long bC() {
        return -1L << this.bM() ^ 0xFFFFFFFFFFFFFFFFL;
    }

    public long ax(int n2) {
        long l2 = -1L << this.bM() - n2 - 1 ^ 0xFFFFFFFFFFFFFFFFL;
        return l2 << n2 + 1;
    }

    private Object a(long[] lArray, Object object, Object object2, int n2, long l2, cs<?> cs2, int n3, long l3) {
        long[] lArray2 = new long[lArray.length];
        int n4 = this.a(lArray, n3, lArray2, l3);
        if (n4 == 0) {
            if (!(object2 instanceof bT)) {
                this.eI[n2] = object;
            }
            return object2;
        }
        bT bT2 = this.b(lArray, object, lArray2, object2, n4);
        this.a(n2, l2, lArray, bT2);
        cs2.cw();
        return null;
    }

    public bT b(long[] lArray, Object object, long[] lArray2, Object object2, int n2) {
        long l2;
        int n3 = this.bM() - n2;
        int n4 = n2 - 1;
        bT bT2 = bT.l(lArray.length, n3, n4);
        long l3 = aq.a(lArray, n4);
        if (l3 < (l2 = aq.a(lArray2, n4))) {
            bT2.a(0, l3, lArray, object);
            bT2.a(1, l2, lArray2, object2);
        } else {
            bT2.a(0, l2, lArray2, object2);
            bT2.a(1, l3, lArray, object);
        }
        bT2.bI();
        bT2.bI();
        return bT2;
    }

    public static int b(long[] lArray, long[] lArray2, long l2) {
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
            long l4 = bS.g(lArray3, n3, this.cP());
            l3 |= lArray[i2] ^ l4;
            lArray2[i2] = l4;
            n3 += this.cP();
        }
        return 64 - Long.numberOfLeadingZeros(l3 & l2);
    }

    private Object a(int n2, long l2, long[] lArray, bT bT2, long[] lArray2, int[] nArray, Object object, cs<?> cs2) {
        int n3;
        int n4;
        int n5 = lArray.length;
        if (lArray2 != null) {
            n4 = bT.b(lArray, lArray2, -1L);
            if (n4 <= this.bM()) {
                return this.c(n2, l2, lArray2);
            }
            nArray[0] = n4;
        }
        cs2.cx();
        if (bT2 == null || this.bG() > 2) {
            return this.a(l2, n2, n5);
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
            l3 = bS.g(this.eK, n3, bT.bs(n5));
            object2 = this.eI[n4];
        }
        long[] lArray3 = new long[n5];
        I.c(lArray, 0, lArray3, 0, lArray.length);
        long l4 = aq.a(lArray, bT2.bM());
        int n6 = bT2.d(l4, n5);
        if (object2 instanceof bT) {
            this.a(n4, l3, lArray3);
            bT bT3 = (bT)object2;
            int n7 = this.bL() + 1 + bT3.bL();
            bT3.az(n7);
            bT2.a(n6, l4, lArray3, bT3);
        } else {
            this.b(n4, l3, lArray3);
            bT2.b(n6, l4, lArray3, object2);
        }
        this.bA();
        return object;
    }

    private void a(long[] lArray, bT bT2, cs<?> cs2) {
        int n2 = lArray.length;
        if (bT2 == null || this.bG() > 2) {
            return;
        }
        h<Object> h2 = this.ba(n2);
        g<Object> g2 = h2.ar();
        long l2 = aq.a(lArray, bT2.bM());
        int n3 = bT2.d(l2, n2);
        if (g2.ag() instanceof bT) {
            long[] lArray2 = g2.af();
            bT bT3 = (bT)g2.ag();
            int n4 = this.bL() + 1 + bT3.bL();
            bT3.az(n4);
            bT2.a(n3, l2, lArray2, bT3);
        } else {
            bT2.b(n3, l2, g2.af(), g2.ag());
        }
        this.bA();
    }

    Object b(int n2, long l2, long[] lArray) {
        if (this.bF()) {
            return this.a(l2, lArray, null);
        }
        Object object = this.eI[n2];
        if (object instanceof bT) {
            this.a(n2, l2, lArray);
        } else {
            int n3 = this.a(n2, l2, lArray.length);
            long l3 = bT.bn(this.cP());
            int n4 = 0;
            while (n4 < lArray.length) {
                int n5 = n4;
                lArray[n5] = lArray[n5] & l3;
                int n6 = n4++;
                lArray[n6] = lArray[n6] | bS.g(this.eK, n3, this.cP());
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
        if (object instanceof bT) {
            this.a(n2, l2, lArray);
        } else {
            int n3 = this.a(n2, l2, lArray.length);
            long l3 = bT.bn(this.cP());
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                lArray2[i2] = lArray[i2] & l3 | bS.g(this.eK, n3, this.cP());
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
        long l3 = (long)(n3 * this.cP() + bT.bs(n3) + 32) * (long)n2;
        return n3 <= 31 && (double)l3 * 2.0 >= (double)l2;
    }

    private void a(int n2, long l2, long[] lArray, Object object) {
        int n3;
        if (this.bF()) {
            this.d(l2, lArray, object);
            return;
        }
        int n4 = lArray.length;
        int n5 = this.bJ();
        if (this.bE()) {
            this.eI[(int)l2] = object;
            n3 = this.b(l2, n5, n4);
        } else {
            this.eI[n2] = object;
            n3 = this.f(n2, n5, n4);
            bS.c(this.eK, n3, bT.bs(n4), l2);
            n3 += bT.bs(n4);
        }
        if (object instanceof bT) {
            bT bT2 = (bT)object;
            int n6 = this.cP() - bT2.cP() - 1;
            bT2.az(n6);
            this.a(n2, l2, lArray, bT2.cN());
        } else if (this.cP() > 0) {
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                bS.c(this.eK, n3, this.cP(), lArray[i2]);
                n3 += this.cP();
            }
        }
    }

    private Object c(int n2, long l2, long[] lArray) {
        int n3 = this.a(n2, l2, lArray.length);
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            bS.c(this.eK, n3, this.cP(), lArray[i2]);
            n3 += this.cP();
        }
        return this.eI[n2];
    }

    void a(int n2, long l2, long[] lArray, bT bT2) {
        if (this.bF()) {
            this.c(l2, lArray, bT2);
            return;
        }
        this.a(n2, l2, lArray, bT2.cN());
        this.eI[n2] = bT2;
    }

    void a(int n2, long l2, long[] lArray, boolean bl2) {
        this.c(n2, l2, lArray);
        int n3 = lArray.length;
        int n4 = this.a(n2, l2, n3) + n3 * this.cP() - 1;
        this.b(this.eK, n4, bl2);
    }

    private void b(long[] lArray, int n2, boolean bl2) {
        bS.a(lArray, n2, bl2);
    }

    private boolean i(int n2, int n3) {
        return bS.d(this.eK, n2 + n3 * this.cP() - 1);
    }

    boolean s(long[] lArray) {
        return true;
    }

    void b(int n2, long l2, long[] lArray, Object object) {
        if (this.bF()) {
            this.c(l2, lArray, object);
            return;
        }
        this.eI[n2] = object;
        this.c(n2, l2, lArray);
    }

    Object c(long l2, long[] lArray, Object object) {
        return cu.a(this.iP, l2, lArray, object, null);
    }

    Object d(long l2, long[] lArray, Object object) {
        return cu.a(this.iP, l2, lArray, object, this);
    }

    Object c(long l2, int n2) {
        return cu.a(this.iP, l2, n2, null, null, null, null);
    }

    Object a(long l2, long[] lArray, long[] lArray2, int[] nArray) {
        return cu.a(this.iP, l2, lArray.length, lArray, lArray2, nArray, this);
    }

    Object a(long l2, long[] lArray, long[] lArray2) {
        return cu.a(this.dj(), l2, lArray, null, null);
    }

    Object c(long l2, long[] lArray) {
        return cu.a(this.dj(), l2, null, lArray, this);
    }

    int bD() {
        return this.bG();
    }

    private void j(int n2, int n3) {
        int n4 = this.bJ();
        int n5 = this.b(0L, n4, n3);
        this.g(true);
        long[] lArray = bS.v(this.e(n2 + 1, n3));
        T[] TArray = E.am(1 << n3);
        bS.d(this.eK, 0, lArray, 0, n4);
        int n6 = n3 * this.cP();
        for (int i2 = 0; i2 < n2; ++i2) {
            int n7 = n4 + i2 * (bT.bs(n3) + n6);
            int n8 = (int)bS.g(this.eK, n7, bT.bs(n3));
            bS.d(this.eK, n7 + bT.bs(n3), lArray, n5 + n6 * n8, n6);
            TArray[n8] = this.eI[i2];
        }
        this.eK = bS.o(this.eK, lArray);
        this.eI = E.a(this.eI, TArray);
    }

    private Object a(int n2, int n3, long l2) {
        Object object = null;
        this.g(false);
        long[] lArray = bS.v(this.e(n2 - 1, n3));
        T[] TArray = E.am(n2 - 1);
        int n4 = this.bJ();
        int n5 = n4 + (1 << n3) * 0;
        bS.d(this.eK, 0, lArray, 0, n4);
        int n6 = n3 * this.cP();
        int n7 = 0;
        int n8 = 0;
        while ((long)n8 < 1L << n3) {
            if ((long)n8 == l2) {
                object = this.eI[n8];
            } else if (this.eI[n8] != null) {
                TArray[n7] = this.eI[n8];
                int n9 = n4 + n7 * (bT.bs(n3) + n6);
                bS.c(lArray, n9, bT.bs(n3), n8);
                bS.d(this.eK, n5 + n6 * n8, lArray, n9 + bT.bs(n3), n6);
                ++n7;
            }
            ++n8;
        }
        this.eK = bS.o(this.eK, lArray);
        this.eI = E.a(this.eI, TArray);
        return object;
    }

    void a(long l2, int n2, long[] lArray, Object object) {
        int n3 = lArray.length;
        int n4 = this.bG();
        if (!this.bF() && bT.bq(n4)) {
            this.b(n4, n3, lArray);
        }
        if (this.bF()) {
            this.d(l2, lArray, object);
            return;
        }
        if (!this.bE() && this.f(n4 + 1, n3)) {
            this.j(n4, n3);
        }
        this.bI();
        int n5 = this.bJ();
        if (this.bE()) {
            int n6 = this.b(l2, n5, n3);
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                bS.c(this.eK, n6 + this.cP() * i2, this.cP(), lArray[i2]);
            }
            this.eI[(int)l2] = object;
        } else {
            n2 = -(n2 + 1);
            long[] lArray2 = this.eK = bS.g(this.eK, this.e(n4 + 1, n3));
            int n7 = this.f(n2, n5, n3);
            bS.c(lArray2, n7, bT.bs(n3) + n3 * this.hB);
            bS.c(lArray2, n7, bT.bs(n3), l2);
            n7 += bT.bs(n3);
            for (int i3 = 0; i3 < lArray.length; ++i3) {
                bS.c(lArray2, n7, this.cP(), lArray[i3]);
                n7 += this.cP();
            }
            this.eI = E.a(this.eI, n2, n4 + 1);
            this.eI[n2] = object;
        }
    }

    void a(int n2, long[] lArray, long l2, long[] lArray2, long l3) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            lArray[i2] = bS.g(this.eK, n2, this.cP()) | lArray2[i2] & l3;
            n2 += this.cP();
        }
    }

    void f(long[] lArray, int n2, long[] lArray2) {
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            bS.c(lArray, n2 + this.cP() * i2, this.cP(), lArray2[i2]);
        }
    }

    void a(long[] lArray, int n2, long[] lArray2, boolean bl2) {
        int n3;
        for (n3 = 0; n3 < lArray2.length; ++n3) {
            bS.c(lArray, n2, this.cP(), lArray2[n3]);
            n2 += this.cP();
        }
        n3 = n2 - 1;
        this.b(lArray, n3, bl2);
    }

    cz<Object> bt(int n2) {
        return cz.by(n2);
    }

    private void b(int n2, int n3, long[] lArray) {
        if (this.iP != null || this.bF()) {
            throw new IllegalStateException();
        }
        this.iP = this.bt(n3);
        long l2 = bT.bn(this.cP());
        if (this.bE()) {
            int n4 = this.bJ();
            int n5 = this.b(0L, n4, n3);
            int n6 = n3 * this.cP();
            long[] lArray2 = new long[n3];
            int n7 = 0;
            while ((long)n7 < 1L << n3) {
                Object object = this.eI[n7];
                if (object != null) {
                    int n8 = n5 + n7 * n6;
                    this.a(n8, lArray2, n7, lArray, l2);
                    cu.a(this.iP, (long)n7, lArray2, object, null);
                }
                ++n7;
            }
        } else {
            int n9 = this.bJ();
            int n10 = this.f(0, n9, n3);
            int n11 = n3 * this.cP();
            long[] lArray3 = new long[n3];
            for (int i2 = 0; i2 < n2; ++i2) {
                long l3 = bS.g(this.eK, n10, bT.bs(n3));
                Object object = this.eI[i2];
                this.a(n10 += bT.bs(n3), lArray3, l3, lArray, l2);
                cu.a(this.iP, l3, lArray3, object, null);
                n10 += n11;
            }
        }
        this.g(false);
        this.eK = bS.i(this.eK, this.bB());
        this.eI = E.a(this.eI, null);
    }

    private Object b(int n2, long l2) {
        if (this.iP == null || !this.bF()) {
            throw new IllegalStateException();
        }
        int n3 = this.bD() - 1;
        this.bH();
        boolean bl2 = this.h(n3, n2);
        this.g(bl2);
        Object object = null;
        int n4 = this.bJ();
        long[] lArray = bS.v(this.e(n3, n2));
        bS.d(this.eK, 0, lArray, 0, n4);
        int n5 = n2 * this.cP();
        if (bl2) {
            T[] TArray = E.am(1 << n2);
            int n6 = this.b(0L, n4, n2);
            h<Object> h2 = this.ba(n2);
            while (h2.hasNext()) {
                g<Object> g2 = h2.ar();
                long l3 = g2.ao();
                if (l3 == l2) {
                    object = g2.value();
                    TArray[(int)l3] = null;
                    continue;
                }
                int n7 = (int)l3;
                int n8 = n6 + this.cP() * n2 * n7;
                if (g2.value() instanceof bT) {
                    bT bT2 = (bT)g2.value();
                    this.a(lArray, n8, g2.af(), bT2.cN());
                } else {
                    this.f(lArray, n8, g2.af());
                }
                TArray[n7] = g2.value();
            }
            this.eK = bS.o(this.eK, lArray);
            this.eI = E.a(this.eI, TArray);
        } else {
            T[] TArray = E.am(n3);
            int n9 = 0;
            h<Object> h3 = this.ba(n2);
            int n10 = n4;
            while (h3.hasNext()) {
                g<Object> g3 = h3.ar();
                long l4 = g3.ao();
                if (l4 == l2) {
                    object = g3.value();
                    continue;
                }
                bS.c(lArray, n10, bT.bs(n2), l4);
                n10 += bT.bs(n2);
                TArray[n9] = g3.value();
                if (g3.value() instanceof bT) {
                    bT bT3 = (bT)g3.ag();
                    this.a(lArray, n10, g3.af(), bT3.cN());
                } else {
                    this.f(lArray, n10, g3.af());
                }
                n10 += n5;
                ++n9;
            }
            this.eK = bS.o(this.eK, lArray);
            this.eI = E.a(this.eI, TArray);
        }
        cD.b(this.iP);
        this.iP = null;
        return object;
    }

    Object a(int n2, long l2, long[] lArray, long[] lArray2, long[] lArray3, long[] lArray4) {
        Object object = this.eI[n2];
        if (object == null) {
            return null;
        }
        if (object instanceof bT) {
            return this.a(((bT)object).bL(), n2, l2, lArray, lArray3, lArray4) ? object : null;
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
        long l3 = bT.bn(this.cP());
        long l4 = bT.bn(this.cP() - n2);
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            long l5 = lArray[i2] & l3 | bS.g(this.eK, n5, this.cP());
            long l6 = l5 & l4;
            if (l6 > lArray3[i2] || (l6 | l4 ^ 0xFFFFFFFFFFFFFFFFL) < lArray2[i2]) {
                return false;
            }
            lArray[i2] = l5;
            n5 += this.cP();
        }
        return true;
    }

    boolean a(int n2, long[] lArray, long[] lArray2, long[] lArray3, long[] lArray4) {
        if (!this.s(lArray)) {
            return true;
        }
        long l2 = bT.bn(this.cP());
        long l3 = bT.bn(this.cP() - n2);
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            long l4 = lArray2[i2] & l2 | lArray[i2];
            long l5 = l4 & l3;
            if (l5 > lArray4[i2] || l5 < (lArray3[i2] & l3)) {
                return false;
            }
            lArray2[i2] = l4;
        }
        return true;
    }

    public static long bn(int n2) {
        return n2 == 64 ? 0L : -1L << n2;
    }

    <T> boolean a(long l2, Object object, t<T> t2, long[] lArray, long[] lArray2, long[] lArray3) {
        if (object instanceof bT) {
            bT bT2 = (bT)object;
            if (!this.a(bT2.bL(), t2.ae(), lArray, lArray2, lArray3)) {
                return false;
            }
            t2.i(bT2);
        } else {
            long[] lArray4 = t2.ae();
            for (int i2 = 0; i2 < lArray4.length; ++i2) {
                long l3 = lArray4[i2];
                if (l3 >= lArray2[i2] && l3 <= lArray3[i2]) continue;
                return false;
            }
            t2.h(object);
        }
        return true;
    }

    private void g(long l2, long[] lArray) {
        aq.a(l2, this.bM(), lArray);
    }

    private boolean b(int n2, long l2, long[] lArray, long[] lArray2, long[] lArray3, long[] lArray4) {
        long[] lArray5 = this.eK;
        int n3 = this.a(n2, l2, lArray3.length);
        long l3 = bT.bn(this.cP());
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            long l4 = lArray[i2] & l3 | bS.g(lArray5, n3, this.cP());
            if (l4 < lArray3[i2] || l4 > lArray4[i2]) {
                return false;
            }
            lArray2[i2] = l4;
            n3 += this.cP();
        }
        return true;
    }

    Object a(long l2, int n2, int n3) {
        Object object;
        int n4 = this.bG();
        if (this.bF()) {
            if (bT.br(n4)) {
                return this.b(n3, l2);
            }
            Object object2 = this.c(l2, n3);
            this.bH();
            return object2;
        }
        if (this.bE() && this.g(n4, n3)) {
            Object object3 = this.a(n4, n3, l2);
            this.bH();
            return object3;
        }
        int n5 = this.bJ();
        if (this.bE()) {
            object = this.eI[(int)l2];
            this.eI[(int)l2] = null;
        } else {
            int n6 = this.f(n2, n5, n3);
            bS.d(this.eK, n6, bT.bs(n3) + n3 * this.cP());
            this.eK = bS.i(this.eK, this.e(n4 - 1, n3));
            object = this.eI[n2];
            this.eI = E.b(this.eI, n2, n4 - 1);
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

    boolean bF() {
        return this.iP != null;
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
        return n3 + (bT.bs(n4) + this.cP() * n4) * n2 + bT.bs(n4);
    }

    int f(int n2, int n3, int n4) {
        return n3 + (bT.bs(n4) + this.cP() * n4) * n2;
    }

    int a(int n2, long l2, int n3) {
        int n4 = this.bJ();
        if (this.bE()) {
            return this.b(l2, n4, n3);
        }
        return this.f(n2, n4, n3) + bT.bs(n3);
    }

    int d(long l2, int n2) {
        if (this.bE()) {
            int n3 = (int)l2;
            return this.eI[n3] != null ? n3 : -n3 - 1;
        }
        if (this.bF()) {
            return Integer.MAX_VALUE;
        }
        int n4 = this.bJ();
        return bS.a(this.eK, n4, this.bG(), l2, bT.bs(n2), n2 * this.cP());
    }

    int bL() {
        return this.cO() - 1;
    }

    private boolean cN() {
        return this.bL() > 0;
    }

    int cO() {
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

    cz<Object> dj() {
        return this.iP;
    }

    h<Object> ba(int n2) {
        return new cx<Object>(n2).b(this.iP, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    cv<Object> c(int n2, long l2, long l3) {
        return new cv<Object>(n2).a(this.iP, l2, l3);
    }

    Object[] bO() {
        return this.eI;
    }

    long[] cQ() {
        return this.eK;
    }
}

