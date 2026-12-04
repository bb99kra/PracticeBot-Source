/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.I;
import com.sheldera.practicebot.x.R;
import com.sheldera.practicebot.x.Z;
import com.sheldera.practicebot.x.aM;
import com.sheldera.practicebot.x.aO;
import com.sheldera.practicebot.x.aP;
import com.sheldera.practicebot.x.aR;
import com.sheldera.practicebot.x.aT;
import com.sheldera.practicebot.x.aW;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.g;
import com.sheldera.practicebot.x.h;
import com.sheldera.practicebot.x.t;

public class S {
    private static final int eD = 32;
    private static final int eE = 0;
    private static final int eF = 0;
    public static final double eG = 2.0;
    public static final int eH = 150;
    private Object[] eI;
    private int eJ = 0;
    long[] eK = null;
    private boolean eL = false;
    private byte eM = 0;
    private byte eN = 0;
    private aT<Object> eO = null;
    private static int eP = 0;
    private static int eQ = 0;

    private static final boolean au(int n2) {
        return n2 >= 150;
    }

    private static final boolean av(int n2) {
        return n2 <= 120;
    }

    static final int aw(int n2) {
        return n2;
    }

    private S() {
    }

    protected S(S s2) {
        if (s2.eI != null) {
            this.eI = E.a(s2.eI);
        }
        this.eJ = s2.eJ;
        this.eN = s2.eN;
        this.eL = s2.eL;
        this.eM = s2.eM;
        this.eN = s2.eN;
        if (s2.eO != null) {
            throw new UnsupportedOperationException();
        }
        if (s2.eK != null) {
            this.eK = R.m(s2.eK);
        }
    }

    static S aZ() {
        return new S();
    }

    private void b(int n2, int n3, int n4) {
        this.eN = (byte)n2;
        this.eM = (byte)n3;
        this.eJ = 0;
        this.eO = null;
        this.eL = false;
        int n5 = this.e(2, n4);
        this.eK = R.v(n5);
        this.eI = E.am(2);
    }

    static S d(int n2, int n3, int n4) {
        S s2 = Z.cd();
        s2.b(n3, n4, n2);
        return s2;
    }

    static S a(S s2) {
        return new S(s2);
    }

    <T> t<T> g(long[] lArray, T t2) {
        return new t<T>(lArray, t2);
    }

    void bA() {
        R.o(this.eK, null);
        E.a(this.eI, null);
        this.eJ = 0;
        Z.c(this);
        this.eO = null;
    }

    int e(int n2, int n3) {
        int n4 = this.bJ();
        n4 = this.bE() ? (n4 += (0 + n3 * this.eM) * (1 << n3)) : (this.bF() ? (n4 += 0) : (n4 += n2 * (S.aw(n3) + n3 * this.eM)));
        return n4;
    }

    private int bB() {
        return this.bJ();
    }

    boolean a(int n2, long l2, long[] lArray) {
        int n3 = this.a(n2, l2, lArray.length);
        if (!this.i(n3, lArray.length)) {
            return false;
        }
        long l3 = -1L << this.eM;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            lArray[i2] = l3 & lArray[i2] | R.g(this.eK, n3, this.eM);
            n3 += this.eM;
        }
        return true;
    }

    void p(long[] lArray, long[] lArray2) {
        if (!this.s(lArray)) {
            return;
        }
        long l2 = -1L << this.eM;
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            lArray2[i2] = l2 & lArray2[i2] | lArray[i2];
        }
    }

    Object a(long[] lArray, Object object, aM<?> aM2) {
        int n2;
        Object object2;
        long l2 = aq.a(lArray, this.bM());
        if (this.bF()) {
            Object object3 = this.d(l2, lArray, object);
            if (object3 == null) {
                aM2.cw();
            }
            return object3;
        }
        int n3 = this.d(l2, lArray.length);
        if (n3 < 0) {
            aM2.cw();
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
        if (object2 instanceof S) {
            S s2 = (S)object2;
            if (this.i(n2, n4)) {
                long l3 = this.ax(s2.bM());
                return this.a(lArray, object, object2, n3, l2, aM2, n2, l3);
            }
            return object2;
        }
        if (this.eM > 0) {
            long l4 = this.bC();
            return this.a(lArray, object, object2, n3, l2, aM2, n2, l4);
        }
        this.eI[n3] = object;
        return object2;
    }

    Object a(long[] lArray, boolean bl2, S s2, long[] lArray2, int[] nArray, aM<?> aM2) {
        int n2;
        int n3;
        Object object;
        long l2 = aq.a(lArray, this.bM());
        if (this.bF()) {
            if (bl2) {
                return this.c(l2, lArray);
            }
            Object object2 = this.a(l2, lArray, lArray2, nArray);
            if (object2 != null && !(object2 instanceof S)) {
                aM2.cx();
                if (this.bG() == 1) {
                    this.a(lArray, s2);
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
        if (object instanceof S) {
            long l3;
            S s3 = (S)object;
            if (this.i(n2, n4) && !this.a(n2, lArray, l3 = this.ax(s3.bM()))) {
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
        return this.a(n3, l2, lArray, s2, lArray2, nArray, object, aM2);
    }

    private boolean a(int n2, long[] lArray, long l2) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            long l3 = R.g(this.eK, n2, this.eM);
            if (((l3 ^ lArray[i2]) & l2) != 0L) {
                return false;
            }
            n2 += this.eM;
        }
        return true;
    }

    public long bC() {
        return -1L << this.eM ^ 0xFFFFFFFFFFFFFFFFL;
    }

    public long ax(int n2) {
        long l2 = -1L << this.eM - n2 - 1 ^ 0xFFFFFFFFFFFFFFFFL;
        return l2 << n2 + 1;
    }

    private Object a(long[] lArray, Object object, Object object2, int n2, long l2, aM<?> aM2, int n3, long l3) {
        long[] lArray2 = new long[lArray.length];
        int n4 = this.a(lArray, n3, lArray2, l3);
        if (n4 == 0) {
            if (!(object2 instanceof S)) {
                this.eI[n2] = object;
            }
            return object2;
        }
        S s2 = this.a(lArray, object, lArray2, object2, n4);
        this.a(n2, l2, lArray, s2);
        aM2.cw();
        return null;
    }

    public S a(long[] lArray, Object object, long[] lArray2, Object object2, int n2) {
        long l2;
        int n3 = this.eM - n2;
        int n4 = n2 - 1;
        S s2 = S.d(lArray.length, n3, n4);
        long l3 = aq.a(lArray, n4);
        if (l3 < (l2 = aq.a(lArray2, n4))) {
            s2.a(0, l3, lArray, object);
            s2.a(1, l2, lArray2, object2);
        } else {
            s2.a(0, l2, lArray2, object2);
            s2.a(1, l3, lArray, object);
        }
        s2.bI();
        s2.bI();
        return s2;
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
            long l4 = R.g(lArray3, n3, this.eM);
            l3 |= lArray[i2] ^ l4;
            lArray2[i2] = l4;
            n3 += this.eM;
        }
        return 64 - Long.numberOfLeadingZeros(l3 & l2);
    }

    private Object a(int n2, long l2, long[] lArray, S s2, long[] lArray2, int[] nArray, Object object, aM<?> aM2) {
        int n3;
        int n4;
        int n5 = lArray.length;
        if (lArray2 != null) {
            n4 = S.b(lArray, lArray2, -1L);
            if (n4 <= this.bM()) {
                return this.c(n2, l2, lArray2);
            }
            nArray[0] = n4;
        }
        aM2.cx();
        if (s2 == null || this.bG() > 2) {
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
            l3 = R.g(this.eK, n3, S.aw(n5));
            object2 = this.eI[n4];
        }
        long[] lArray3 = new long[n5];
        I.c(lArray, 0, lArray3, 0, lArray.length);
        long l4 = aq.a(lArray, s2.bM());
        int n6 = s2.d(l4, n5);
        if (object2 instanceof S) {
            aq.a(l3, this.bM(), lArray3);
            this.a(n4, l3, lArray3);
            S s3 = (S)object2;
            int n7 = this.bL() + 1 + s3.bL();
            s3.az(n7);
            s2.a(n6, l4, lArray3, s3);
        } else {
            this.b(n4, l3, lArray3);
            s2.b(n6, l4, lArray3, object2);
        }
        this.bA();
        return object;
    }

    private void a(long[] lArray, S s2) {
        int n2 = lArray.length;
        if (s2 == null || this.bG() > 2) {
            return;
        }
        h<Object> h2 = this.ba(n2);
        g<Object> g2 = h2.ar();
        long l2 = aq.a(lArray, s2.bM());
        int n3 = s2.d(l2, n2);
        if (g2.ag() instanceof S) {
            long[] lArray2 = g2.af();
            S s3 = (S)g2.ag();
            int n4 = this.bL() + 1 + s3.bL();
            s3.az(n4);
            s2.a(n3, l2, lArray2, s3);
        } else {
            s2.b(n3, l2, g2.af(), g2.ag());
        }
        this.bA();
    }

    Object b(int n2, long l2, long[] lArray) {
        if (this.bF()) {
            return this.a(l2, lArray, null);
        }
        aq.a(l2, this.eM, lArray);
        Object object = this.eI[n2];
        if (object instanceof S) {
            this.a(n2, l2, lArray);
        } else {
            int n3 = this.a(n2, l2, lArray.length);
            long l3 = -1L << this.eM;
            int n4 = 0;
            while (n4 < lArray.length) {
                int n5 = n4;
                lArray[n5] = lArray[n5] & l3;
                int n6 = n4++;
                lArray[n6] = lArray[n6] | R.g(this.eK, n3, this.eM);
                n3 += this.eM;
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
        aq.a(l2, this.eM, lArray);
        if (object instanceof S) {
            this.a(n2, l2, lArray);
        } else {
            int n3 = this.a(n2, l2, lArray.length);
            long l3 = -1L << this.eM;
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                lArray2[i2] = lArray[i2] & l3 | R.g(this.eK, n3, this.eM);
                n3 += this.eM;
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
        long l2 = (long)(n3 * this.eM + 0 + 32) * (1L << n3);
        long l3 = (long)(n3 * this.eM + S.aw(n3) + 32) * (long)n2;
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
            R.c(this.eK, n3, S.aw(n4), l2);
            n3 += S.aw(n4);
        }
        if (object instanceof S) {
            int n6 = this.eM - ((S)object).bM() - 1;
            ((S)object).az(n6);
            this.a(n2, l2, lArray, n6);
        } else if (this.eM > 0) {
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                R.c(this.eK, n3, this.eM, lArray[i2]);
                n3 += this.eM;
            }
        }
    }

    private Object c(int n2, long l2, long[] lArray) {
        int n3 = this.a(n2, l2, lArray.length);
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            R.c(this.eK, n3, this.eM, lArray[i2]);
            n3 += this.eM;
        }
        return this.eI[n2];
    }

    void a(int n2, long l2, long[] lArray, S s2) {
        if (this.bF()) {
            this.c(l2, lArray, s2);
            return;
        }
        this.a(n2, l2, lArray, s2.bL());
        this.eI[n2] = s2;
    }

    void a(int n2, long l2, long[] lArray, int n3) {
        if (this.bF()) {
            throw new IllegalStateException();
        }
        if (n3 > 0) {
            this.c(n2, l2, lArray);
        }
        int n4 = lArray.length;
        int n5 = this.a(n2, l2, n4) + n4 * this.eM - 1;
        this.j(this.eK, n5, n3);
    }

    private void j(long[] lArray, int n2, int n3) {
        boolean bl2 = n3 != 0;
        R.a(lArray, n2, bl2);
    }

    private boolean i(int n2, int n3) {
        return R.d(this.eK, n2 + n3 * this.eM - 1);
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
        return aO.a(this.eO, l2, lArray, object, null);
    }

    Object d(long l2, long[] lArray, Object object) {
        return aO.a(this.eO, l2, lArray, object, this);
    }

    Object c(long l2, int n2) {
        return aO.a(this.eO, l2, n2, null, null, null, null);
    }

    Object a(long l2, long[] lArray, long[] lArray2, int[] nArray) {
        return aO.a(this.eO, l2, lArray.length, lArray, lArray2, nArray, this);
    }

    Object a(long l2, long[] lArray, long[] lArray2) {
        return aO.a(this.bN(), l2, lArray, null, null);
    }

    Object c(long l2, long[] lArray) {
        return aO.a(this.bN(), l2, null, lArray, this);
    }

    int bD() {
        return this.bG();
    }

    private void j(int n2, int n3) {
        int n4 = this.bJ();
        int n5 = this.b(0L, n4, n3);
        this.g(true);
        long[] lArray = R.v(this.e(n2 + 1, n3));
        T[] TArray = E.am(1 << n3);
        R.d(this.eK, 0, lArray, 0, n4);
        int n6 = n3 * this.eM;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n7 = n4 + i2 * (S.aw(n3) + n6);
            int n8 = (int)R.g(this.eK, n7, S.aw(n3));
            R.d(this.eK, n7 + S.aw(n3), lArray, n5 + n6 * n8, n6);
            TArray[n8] = this.eI[i2];
        }
        this.eK = R.o(this.eK, lArray);
        this.eI = E.a(this.eI, TArray);
    }

    private Object a(int n2, int n3, long l2) {
        Object object = null;
        this.g(false);
        long[] lArray = R.v(this.e(n2 - 1, n3));
        T[] TArray = E.am(n2 - 1);
        int n4 = this.bJ();
        int n5 = n4 + (1 << n3) * 0;
        R.d(this.eK, 0, lArray, 0, n4);
        int n6 = n3 * this.eM;
        int n7 = 0;
        int n8 = 0;
        while ((long)n8 < 1L << n3) {
            if ((long)n8 == l2) {
                object = this.eI[n8];
            } else if (this.eI[n8] != null) {
                TArray[n7] = this.eI[n8];
                int n9 = n4 + n7 * (S.aw(n3) + n6);
                R.c(lArray, n9, S.aw(n3), n8);
                R.d(this.eK, n5 + n6 * n8, lArray, n9 + S.aw(n3), n6);
                ++n7;
            }
            ++n8;
        }
        this.eK = R.o(this.eK, lArray);
        this.eI = E.a(this.eI, TArray);
        return object;
    }

    void a(long l2, int n2, long[] lArray, Object object) {
        int n3 = lArray.length;
        int n4 = this.bG();
        if (!this.bF() && S.au(n4)) {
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
                R.c(this.eK, n6 + this.eM * i2, this.eM, lArray[i2]);
            }
            this.eI[(int)l2] = object;
        } else {
            n2 = -(n2 + 1);
            long[] lArray2 = this.eK = R.g(this.eK, this.e(n4 + 1, n3));
            int n7 = this.f(n2, n5, n3);
            R.c(lArray2, n7, S.aw(n3) + n3 * this.eM);
            R.c(lArray2, n7, S.aw(n3), l2);
            n7 += S.aw(n3);
            for (int i3 = 0; i3 < lArray.length; ++i3) {
                R.c(lArray2, n7, this.eM, lArray[i3]);
                n7 += this.eM;
            }
            this.eI = E.a(this.eI, n2, n4 + 1);
            this.eI[n2] = object;
        }
    }

    void a(int n2, int n3, long[] lArray, long l2, long[] lArray2, long l3) {
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            lArray[i2] = R.g(this.eK, n2, n3) | lArray2[i2] & l3;
            n2 += n3;
        }
        aq.a(l2, n3, lArray);
    }

    void a(long[] lArray, int n2, long[] lArray2, int n3) {
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            R.c(lArray, n2 + n3 * i2, n3, lArray2[i2]);
        }
    }

    void b(long[] lArray, int n2, long[] lArray2, int n3) {
        int n4;
        for (n4 = 0; n4 < lArray2.length; ++n4) {
            R.c(lArray, n2, this.eM, lArray2[n4]);
            n2 += this.eM;
        }
        n4 = n2 - 1;
        this.j(lArray, n4, n3);
    }

    aT<Object> ay(int n2) {
        return aT.bh(n2);
    }

    private void b(int n2, int n3, long[] lArray) {
        if (this.eO != null || this.bF()) {
            throw new IllegalStateException();
        }
        this.eO = this.ay(n3);
        long l2 = -1L << this.eM;
        if (this.bE()) {
            int n4 = this.bJ();
            int n5 = this.b(0L, n4, n3);
            int n6 = n3 * this.eM;
            long[] lArray2 = new long[n3];
            int n7 = 0;
            while ((long)n7 < 1L << n3) {
                Object object = this.eI[n7];
                if (object != null) {
                    int n8 = n5 + n7 * n6;
                    this.a(n8, (int)this.eM, lArray2, n7, lArray, l2);
                    aO.a(this.eO, (long)n7, lArray2, object, null);
                }
                ++n7;
            }
        } else {
            int n9 = this.bJ();
            int n10 = this.f(0, n9, n3);
            int n11 = n3 * this.eM;
            long[] lArray3 = new long[n3];
            for (int i2 = 0; i2 < n2; ++i2) {
                long l3 = R.g(this.eK, n10, S.aw(n3));
                Object object = this.eI[i2];
                this.a(n10 += S.aw(n3), (int)this.eM, lArray3, l3, lArray, l2);
                aO.a(this.eO, l3, lArray3, object, null);
                n10 += n11;
            }
        }
        this.g(false);
        this.eK = R.i(this.eK, this.bB());
        this.eI = E.a(this.eI, null);
    }

    private Object b(int n2, long l2) {
        if (this.eO == null || !this.bF()) {
            throw new IllegalStateException();
        }
        int n3 = this.bD() - 1;
        this.bH();
        boolean bl2 = this.h(n3, n2);
        this.g(bl2);
        Object object = null;
        int n4 = this.bJ();
        long[] lArray = R.v(this.e(n3, n2));
        R.d(this.eK, 0, lArray, 0, n4);
        int n5 = n2 * this.eM;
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
                int n8 = n6 + this.eM * n2 * n7;
                if (g2.value() instanceof S) {
                    S s2 = (S)g2.value();
                    this.b(lArray, n8, g2.af(), s2.bL());
                } else {
                    this.a(lArray, n8, g2.af(), (int)this.eM);
                }
                TArray[n7] = g2.value();
            }
            this.eK = R.o(this.eK, lArray);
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
                R.c(lArray, n10, S.aw(n2), l4);
                n10 += S.aw(n2);
                TArray[n9] = g3.value();
                if (g3.value() instanceof S) {
                    S s3 = (S)g3.ag();
                    this.b(lArray, n10, g3.af(), s3.bL());
                } else {
                    this.a(lArray, n10, g3.af(), (int)this.eM);
                }
                n10 += n5;
                ++n9;
            }
            this.eK = R.o(this.eK, lArray);
            this.eI = E.a(this.eI, TArray);
        }
        aW.b(this.eO);
        this.eO = null;
        return object;
    }

    Object a(int n2, long l2, long[] lArray, long[] lArray2, long[] lArray3, long[] lArray4) {
        Object object = this.eI[n2];
        if (object == null) {
            return null;
        }
        aq.a(l2, this.eM, lArray);
        if (object instanceof S) {
            return this.a(((S)object).bL(), n2, l2, lArray, lArray3, lArray4) ? object : null;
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
            return true;
        }
        long l3 = -1L << this.eM;
        long l4 = -1L << this.eM - n2;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            long l5 = lArray[i2] & l3 | R.g(this.eK, n5, this.eM);
            if ((l5 &= l4) > lArray3[i2] || (l5 | l4 ^ 0xFFFFFFFFFFFFFFFFL) < lArray2[i2]) {
                return false;
            }
            lArray[i2] = l5;
            n5 += this.eM;
        }
        return true;
    }

    boolean a(int n2, long[] lArray, long[] lArray2, long[] lArray3, long[] lArray4) {
        if (!this.s(lArray)) {
            return true;
        }
        long l2 = -1L << this.eM;
        long l3 = -1L << this.eM - n2;
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            long l4 = lArray2[i2] & l2 | lArray[i2];
            if ((l4 &= l3) > lArray4[i2] || l4 < (lArray3[i2] & l3)) {
                return false;
            }
            lArray2[i2] = l4;
        }
        return true;
    }

    <T> boolean a(long l2, Object object, t<T> t2, long[] lArray, long[] lArray2, long[] lArray3) {
        aq.a(l2, this.eM, lArray);
        if (object instanceof S) {
            S s2 = (S)object;
            if (!this.a(s2.bL(), t2.ae(), lArray, lArray2, lArray3)) {
                return false;
            }
            t2.i(s2);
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

    private boolean b(int n2, long l2, long[] lArray, long[] lArray2, long[] lArray3, long[] lArray4) {
        long[] lArray5 = this.eK;
        int n3 = this.a(n2, l2, lArray3.length);
        long l3 = -1L << this.eM;
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            long l4 = lArray[i2] & l3 | R.g(lArray5, n3, this.eM);
            if (l4 < lArray3[i2] || l4 > lArray4[i2]) {
                return false;
            }
            lArray2[i2] = l4;
            n3 += this.eM;
        }
        return true;
    }

    Object a(long l2, int n2, int n3) {
        Object object;
        int n4 = this.bG();
        if (this.bF()) {
            if (S.av(n4)) {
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
            R.d(this.eK, n6, S.aw(n3) + n3 * this.eM);
            this.eK = R.i(this.eK, this.e(n4 - 1, n3));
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
        return this.eO != null;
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
        return n2 + 0 * (1 << n3) + this.eM * n3 * (int)l2;
    }

    private int e(int n2, int n3, int n4) {
        return n3 + (S.aw(n4) + this.eM * n4) * n2 + S.aw(n4);
    }

    int f(int n2, int n3, int n4) {
        return n3 + (S.aw(n4) + this.eM * n4) * n2;
    }

    int a(int n2, long l2, int n3) {
        int n4 = this.bJ();
        if (this.bE()) {
            return this.b(l2, n4, n3);
        }
        return this.f(n2, n4, n3) + S.aw(n3);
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
        return R.a(this.eK, n4, this.bG(), l2, S.aw(n2), n2 * this.eM);
    }

    int bL() {
        return this.eN;
    }

    void az(int n2) {
        this.eN = (byte)n2;
    }

    public int bM() {
        return this.eM;
    }

    aT<Object> bN() {
        return this.eO;
    }

    h<Object> ba(int n2) {
        return new aR<Object>(n2).b(this.eO, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    aP<Object> a(int n2, long l2, long l3) {
        return new aP<Object>(n2).a(this.eO, l2, l3);
    }

    Object[] bO() {
        return this.eI;
    }
}

