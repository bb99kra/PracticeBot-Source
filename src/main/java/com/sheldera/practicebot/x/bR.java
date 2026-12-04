/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.O;
import com.sheldera.practicebot.x.P;
import com.sheldera.practicebot.x.Q;
import com.sheldera.practicebot.x.aX;
import com.sheldera.practicebot.x.aY;
import com.sheldera.practicebot.x.ab;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.ah;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.bA;
import com.sheldera.practicebot.x.bF;
import com.sheldera.practicebot.x.bH;
import com.sheldera.practicebot.x.bK;
import com.sheldera.practicebot.x.bN;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.n;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z;
import com.sheldera.practicebot.x.z1;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;

public class bR<T>
implements ac<T> {
    public static final boolean iz = true;
    static final boolean iA = true;
    public static final int iB = 50;
    static final int iC = 64;
    private static final int iD = Integer.MAX_VALUE;
    private final int iE;
    private int iF = 0;
    private aY iG = null;
    private final Q<aY> iH;
    private final P<Object> iI;
    private final O iJ;

    aY dd() {
        return this.iG;
    }

    public bR(int n2) {
        this.iE = n2;
        this.iH = Q.c(aY::cM);
        this.iI = P.aX();
        this.iJ = O.aW();
        aq.e1();
    }

    public bR(ah ah2) {
        this(ah2.bq());
        if (ah2.bt() != 0) {
            throw new UnsupportedOperationException("type= " + ah2.bt());
        }
    }

    void cw() {
        ++this.iF;
    }

    void cx() {
        --this.iF;
    }

    @Override
    public int size() {
        return this.iF;
    }

    @Override
    public D bk() {
        if (this.dd() == null) {
            return new D(64);
        }
        return this.a(0, this.dd(), new D(64));
    }

    private D a(int n2, aY aY2, D d2) {
        int n3;
        ++d2.dF;
        if (aY2.bE()) {
            ++d2.dG;
        }
        int n4 = aY2.bL();
        d2.dN[n4] = d2.dN[n4] + 1;
        int n5 = n2;
        d2.dO[n5] = d2.dO[n5] + 1;
        int n6 = aY2.bG();
        int n7 = 32 - Integer.numberOfLeadingZeros(n6);
        d2.dP[n7] = d2.dP[n7] + 1;
        d2.dL += (n2 += aY2.bL());
        for (Object object : aY2.bO()) {
            if (object instanceof aY) {
                this.a(n2 + 1, (aY)object, d2);
                continue;
            }
            if (object == null) continue;
            int n8 = n2;
            d2.dM[n8] = d2.dM[n8] + 1;
        }
        int n9 = 4;
        d2.dK += (long)aq.i(31);
        int n10 = aY2.bG();
        d2.dK += (long)(16 + aq.i(aX.n(aY2.cQ())));
        d2.dK = d2.dK + (aY2.bO() != null ? (long)(16 + aq.i(aY2.bO().length * 4)) : 0L);
        if (n10 == 1 && aY2 != this.dd() && this.iF > 1) {
            System.err.println("WARNING: found lonely node...");
        }
        if (n10 == 0 && aY2 != this.dd()) {
            System.err.println("WARNING: found ZOMBIE node...");
        }
        if (this.iE <= 31 && (long)aY2.bG() > 1L << this.iE) {
            System.err.println("WARNING: Over-populated node found: ec=" + aY2.bG());
        }
        int n11 = n3 = aY2.e(aY2.bG(), this.iE);
        if ((n3 = aX.s(n3)) < aY2.cQ().length) {
            System.err.println("Array too large: " + aY2.cQ().length + " - " + n3 + " = " + (aY2.cQ().length - n3) + " # baS1=" + n11);
        }
        d2.dJ += n10;
        return d2;
    }

    @Override
    public T a(long[] lArray, T t2) {
        Object object;
        Object object2 = object = t2 == null ? aq.h0 : t2;
        if (this.dd() == null) {
            this.h(lArray, object);
            return null;
        }
        Object object3 = this.dd();
        while (object3 instanceof aY) {
            aY aY2 = object3;
            object3 = aY2.a(lArray, object, this);
        }
        return (T)object3;
    }

    private void h(long[] lArray, Object object) {
        this.iG = aY.b(this.iE, 0, 63, this);
        long l2 = aq.a(lArray, this.iG.bM());
        this.iG.a(l2, -1, lArray, object, this);
        this.cw();
    }

    @Override
    public boolean c(long ... lArray) {
        Object object = this.dd();
        while (object instanceof aY) {
            aY aY2 = object;
            object = aY2.a(lArray, true, null, null, null, this);
        }
        return object != null;
    }

    @Override
    public T d(long ... lArray) {
        Object object = this.dd();
        while (object instanceof aY) {
            aY aY2 = object;
            object = aY2.a(lArray, true, null, null, null, this);
        }
        return (T)(object == aq.h0 ? null : object);
    }

    @Override
    public T e(long ... lArray) {
        Object object = this.dd();
        aY aY2 = null;
        while (object instanceof aY) {
            aY aY3 = object;
            object = aY3.a(lArray, false, aY2, null, null, this);
            aY2 = aY3;
        }
        return (T)object;
    }

    @Override
    public T d(long[] lArray, long[] lArray2) {
        aY aY2;
        aY[] aYArray = new aY[64];
        int n2 = 0;
        Object object = this.dd();
        aY aY3 = null;
        int[] nArray = new int[]{Integer.MAX_VALUE};
        while (object instanceof aY) {
            aY2 = object;
            aYArray[n2++] = aY2;
            object = aY2.a(lArray, false, aY3, lArray2, nArray, this);
            aY3 = aY2;
        }
        aY aY4 = aY2 = object == aq.h0 ? null : object;
        if (nArray[0] != Integer.MAX_VALUE) {
            if (aYArray[n2 - 1].bG() == 0 && n2 > 1) {
                --n2;
            }
            while (n2 > 0) {
                if (aYArray[--n2].bM() + 1 < nArray[0]) continue;
                object = aYArray[n2];
                while (object instanceof aY) {
                    aY aY5 = (aY)object;
                    object = aY5.a(lArray2, aY2, this);
                }
                nArray[0] = Integer.MAX_VALUE;
                break;
            }
        }
        return (T)aY2;
    }

    @Override
    public T c(long[] lArray, T t2) {
        T t3 = this.d(lArray);
        return t3 == null ? t2 : t3;
    }

    @Override
    public T d(long[] lArray, T t2) {
        if (this.dd() == null) {
            this.h(lArray, aq.j(t2));
            return null;
        }
        T t3 = this.d(lArray);
        if (t3 == null) {
            this.a(lArray, t2);
        }
        return t3;
    }

    @Override
    public boolean e(long[] lArray2, T t2) {
        boolean[] blArray = new boolean[1];
        this.a(lArray2, (long[] lArray, ? super T object2) -> {
            blArray[0] = Objects.equals(object2, t2);
            return blArray[0] ? null : object2;
        });
        return blArray[0];
    }

    @Override
    public boolean a(long[] lArray, T t2, T t3) {
        if (this.dd() == null) {
            return false;
        }
        Object object = this.dd();
        while (object instanceof aY) {
            aY aY2 = object;
            object = aY2.a(lArray, true, null, null, null, this);
        }
        if (object != null && Objects.equals(object, t2)) {
            this.a(lArray, t3);
            return true;
        }
        return false;
    }

    @Override
    public T f(long[] lArray, T t2) {
        if (this.dd() == null) {
            return null;
        }
        Object object = this.dd();
        while (object instanceof aY) {
            aY aY2 = object;
            object = aY2.a(lArray, true, null, null, null, this);
        }
        if (object != null) {
            this.a(lArray, t2);
            return aq.k(object);
        }
        return null;
    }

    @Override
    public T a(long[] lArray, Function<long[], ? extends T> function) {
        if (this.dd() == null) {
            T t2 = function.apply(lArray);
            if (t2 != null) {
                this.h(lArray, aq.j(t2));
            }
            return t2;
        }
        T t3 = this.d(lArray);
        if (t3 == null) {
            T t4 = function.apply(lArray);
            if (t4 != null) {
                this.a(lArray, t4);
            }
            return t4;
        }
        return t3;
    }

    @Override
    public T a(long[] lArray, BiFunction<long[], ? super T, ? extends T> biFunction) {
        if (this.dd() == null) {
            return null;
        }
        Object object = this.dd();
        aY aY2 = null;
        while (object instanceof aY) {
            aY aY3 = object;
            object = aY3.a(lArray, false, aY2, this, biFunction);
            aY2 = aY3;
        }
        return (T)object;
    }

    @Override
    public T b(long[] lArray, BiFunction<long[], ? super T, ? extends T> biFunction) {
        if (this.dd() == null) {
            T t2 = biFunction.apply(lArray, null);
            if (t2 != null) {
                this.h(lArray, aq.j(t2));
            }
            return t2;
        }
        Object object = this.dd();
        aY aY2 = null;
        while (object instanceof aY) {
            aY aY3 = object;
            object = aY3.a(lArray, true, aY2, this, biFunction);
            aY2 = aY3;
        }
        return (T)object;
    }

    public String toString() {
        return this.getClass().getSimpleName() + " AHC/LHC=" + 2.0 + " AHC-on=" + true + " HCI-on=" + true + " NtLimit=NT_DISABLED DEBUG=" + false;
    }

    @Override
    public String bl() {
        K k2 = new K();
        if (this.dd() != null) {
            this.a(k2, this.dd(), new long[this.iE]);
        }
        return k2.toString();
    }

    private void a(K k2, aY aY2, long[] lArray) {
        int n2 = 0;
        while ((long)n2 < 1L << this.iE) {
            Object object = aY2.b(n2, lArray);
            if (object != null) {
                if (object instanceof aY) {
                    this.a(k2, (aY)object, lArray);
                } else {
                    k2.b(aX.e(lArray, 64));
                    k2.c("  v=" + object);
                }
            }
            ++n2;
        }
    }

    @Override
    public String u() {
        K k2 = new K();
        if (this.dd() != null) {
            this.a(k2, 0, this.dd(), new long[this.iE], true);
        }
        return k2.toString();
    }

    private void a(K k2, int n2, aY aY2, long[] lArray, boolean bl2) {
        int n3;
        String string = "*";
        for (n3 = 0; n3 < n2; ++n3) {
            string = string + "-";
        }
        k2.b(string + "il=" + aY2.bL() + " pl=" + aY2.bM() + " ec=" + aY2.bG() + " inf=[");
        if (aY2.bL() > 0) {
            long l2 = -1L << aY2.bL();
            l2 ^= 0xFFFFFFFFFFFFFFFFL;
            l2 <<= aY2.bM() + 1;
            for (int i2 = 0; i2 < this.iE; ++i2) {
                k2.b(aX.i(lArray[i2] & l2) + ",");
            }
        }
        n2 += aY2.bL();
        k2.c("]  " + aY2);
        n3 = 0;
        while ((long)n3 < 1L << this.iE) {
            Object object = aY2.b(n3, lArray);
            if (object != null) {
                if (object instanceof aY) {
                    k2.c(string + "# " + n3 + "  +");
                    this.a(k2, n2 + 1, (aY)object, lArray, bl2);
                } else {
                    k2.b(string + aX.e(lArray, 64));
                    k2.b("  hcPos=" + n3);
                    if (bl2) {
                        k2.b("  v=" + object);
                    }
                    k2.c("");
                }
            }
            ++n3;
        }
    }

    @Override
    public ad<T> bm() {
        return new bF(this, null).cV();
    }

    @Override
    public ag<T> c(long[] lArray, long[] lArray2) {
        if (lArray.length != this.iE || lArray2.length != this.iE) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.iE);
        }
        bK bK2 = new bK(this, null);
        bK2.f(lArray, lArray2);
        return bK2;
    }

    @Override
    public ag<T> a(long[] lArray, long[] lArray2, y y2) {
        if (lArray.length != this.iE || lArray2.length != this.iE) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.iE);
        }
        bK bK2 = new bK(this, y2);
        bK2.f(lArray, lArray2);
        return bK2;
    }

    @Override
    public List<t<T>> e(long[] lArray, long[] lArray2) {
        return this.a(lArray, lArray2, Integer.MAX_VALUE, null, z1.aE());
    }

    @Override
    public <R> List<R> a(long[] lArray, long[] lArray2, int n2, y y2, z1<T, R> z12) {
        if (lArray.length != this.iE || lArray2.length != this.iE) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.iE);
        }
        if (this.dd() == null) {
            return new ArrayList();
        }
        bN<T, R> bN2 = new bN<T, R>(null, z12, () -> new t<Object>(new long[this.iE], null));
        bA<T, R> bA2 = new bA<T, R>(this.iE, bN2);
        return bA2.a(this.dd(), lArray, lArray2, n2);
    }

    @Override
    public int bn() {
        return this.iE;
    }

    @Override
    public int bo() {
        return 64;
    }

    @Override
    public af<T> b(int n2, long ... lArray) {
        return new bH(this, n2, lArray, n.ae);
    }

    @Override
    public af<T> a(int n2, k k2, y y2, long ... lArray) {
        return new bH(this, n2, lArray, k2);
    }

    @Override
    public ab<T> b(double d2, long ... lArray) {
        return this.a(d2, null, lArray);
    }

    @Override
    public ab<T> a(double d2, k k2, long ... lArray) {
        z z2 = new z();
        if (k2 == null) {
            k2 = n.ae;
        }
        z2.a(lArray, k2, d2);
        bK bK2 = new bK(this, z2);
        ab ab2 = new ab(bK2, this, k2, z2);
        ab2.a(d2, lArray);
        return ab2;
    }

    @Override
    public void clear() {
        this.iG = null;
        this.iF = 0;
    }

    static long a(long l2, long l3, long l4) {
        long l5 = l2 | l4 ^ 0xFFFFFFFFFFFFFFFFL;
        return ++l5 & l4 | l3;
    }

    Q<aY> de() {
        return this.iH;
    }

    P<Object> df() {
        return this.iI;
    }

    O dg() {
        return this.iJ;
    }
}

