/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.ab;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.ah;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.bS;
import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.bW;
import com.sheldera.practicebot.x.cc;
import com.sheldera.practicebot.x.ce;
import com.sheldera.practicebot.x.cg;
import com.sheldera.practicebot.x.co;
import com.sheldera.practicebot.x.cu;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.n;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z;
import com.sheldera.practicebot.x.z1;
import java.util.ArrayList;
import java.util.List;

public class cs<T>
implements ac<T> {
    public static final boolean kc = true;
    static final boolean kd = true;
    public static final int ke = 50;
    static final int kf = 64;
    private static final int kg = Integer.MAX_VALUE;
    private final int kh;
    private int iF = 0;
    private bT ki = null;

    bT du() {
        return this.ki;
    }

    void f(bT bT2) {
        this.ki = bT2;
    }

    public cs(int n2) {
        this.kh = n2;
        aq.e1();
    }

    public cs(ah ah2) {
        this(ah2.bq());
        switch (ah2.bt()) {
            case 0: {
                break;
            }
            default: {
                throw new UnsupportedOperationException("type= " + ah2.bt());
            }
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
        if (this.du() == null) {
            return new D(64);
        }
        return this.a(0, this.du(), new D(64));
    }

    /*
     * WARNING - void declaration
     */
    private D a(int n2, bT bT2, D d2) {
        int n3;
        int n4;
        int n10;
        ++d2.dF;
        if (bT2.bE()) {
            ++d2.dG;
        }
        if (bT2.bF()) {
            ++d2.dI;
        }
        int n5 = bT2.bL();
        d2.dN[n5] = d2.dN[n5] + 1;
        int n6 = n2;
        d2.dO[n6] = d2.dO[n6] + 1;
        int n52 = bT2.bG();
        int n7 = 32 - Integer.numberOfLeadingZeros(n52);
        d2.dP[n7] = d2.dP[n7] + 1;
        d2.dL += (n2 += bT2.bL());
        if (bT2.bO() != null) {
            void e2;
            Object[] objectArray = bT2.bO();
            n10 = objectArray.length;
            boolean n11 = false;
            while (e2 < n10) {
                Object object = objectArray[e2];
                if (object instanceof bT) {
                    this.a(n2 + 1, (bT)object, d2);
                } else if (object != null) {
                    int n8 = n2;
                    d2.dM[n8] = d2.dM[n8] + 1;
                }
                ++e2;
            }
        } else {
            ArrayList<Object> arrayList = new ArrayList<Object>();
            cu.a(bT2.dj(), d2, this.kh, arrayList);
            for (Object e2 : arrayList) {
                if (e2 instanceof bT) {
                    this.a(n2 + 1, (bT)e2, d2);
                    continue;
                }
                if (e2 == null) continue;
                int n9 = n2;
                d2.dM[n9] = d2.dM[n9] + 1;
            }
            if (arrayList.size() != bT2.bD()) {
                System.err.println("WARNING: entry count mismatch: a-found/ec=" + arrayList.size() + "/" + bT2.bG());
            }
        }
        int n9 = 4;
        d2.dK += (long)aq.i(31);
        n10 = bT2.bG();
        d2.dK += (long)(16 + aq.i(bS.n(bT2.cQ())));
        d2.dK = d2.dK + (bT2.bO() != null ? (long)(16 + aq.i(bT2.bO().length * 4)) : 0L);
        if (n10 == 1 && bT2 != this.du() && this.iF > 1) {
            System.err.println("WARNING: found lonely node...");
        }
        if (n10 == 0 && bT2 != this.du()) {
            System.err.println("WARNING: found ZOMBIE node...");
        }
        if (this.kh <= 31 && (long)bT2.bG() > 1L << this.kh) {
            System.err.println("WARNING: Over-populated node found: ec=" + bT2.bG());
        }
        if ((n4 = bS.s(n3 = bT2.e(bT2.bG(), this.kh))) < bT2.cQ().length) {
            System.err.println("Array too large: " + bT2.cQ().length + " - " + n4 + " = " + (bT2.cQ().length - n4));
        }
        d2.dJ += n10;
        return d2;
    }

    @Override
    public T a(long[] lArray, T t2) {
        Object object;
        Object object2 = object = t2 == null ? aq.h0 : t2;
        if (this.du() == null) {
            this.h(lArray, object);
            return null;
        }
        Object object3 = this.du();
        while (object3 instanceof bT) {
            bT bT2 = object3;
            object3 = bT2.a(lArray, object, this);
        }
        return (T)object3;
    }

    private void h(long[] lArray, Object object) {
        this.ki = bT.l(this.kh, 0, 63);
        long l2 = aq.a(lArray, this.ki.bM());
        this.ki.a(l2, -1, lArray, object);
        this.cw();
    }

    @Override
    public boolean c(long ... lArray) {
        Object object = this.du();
        while (object instanceof bT) {
            bT bT2 = object;
            object = bT2.a(lArray, true, null, null, null, this);
        }
        return object != null;
    }

    @Override
    public T d(long ... lArray) {
        Object object = this.du();
        while (object instanceof bT) {
            bT bT2 = object;
            object = bT2.a(lArray, true, null, null, null, this);
        }
        return (T)(object == aq.h0 ? null : object);
    }

    @Override
    public T e(long ... lArray) {
        Object object = this.du();
        bT bT2 = null;
        while (object instanceof bT) {
            bT bT3 = object;
            object = bT3.a(lArray, false, bT2, null, null, this);
            bT2 = bT3;
        }
        return (T)object;
    }

    @Override
    public T d(long[] lArray, long[] lArray2) {
        bT bT2;
        bT[] bTArray = new bT[64];
        int n2 = 0;
        Object object = this.du();
        bT bT3 = null;
        int[] nArray = new int[]{Integer.MAX_VALUE};
        while (object instanceof bT) {
            bT2 = object;
            bTArray[n2++] = bT2;
            object = bT2.a(lArray, false, bT3, lArray2, nArray, this);
            bT3 = bT2;
        }
        bT bT4 = bT2 = object == aq.h0 ? null : object;
        if (nArray[0] != Integer.MAX_VALUE) {
            if (bTArray[n2 - 1].bG() == 0 && n2 > 1) {
                --n2;
            }
            while (n2 > 0) {
                if (bTArray[--n2].bM() + 1 < nArray[0]) continue;
                object = bTArray[n2];
                while (object instanceof bT) {
                    bT bT5 = (bT)object;
                    object = bT5.a(lArray2, (Object)bT2, this);
                }
                nArray[0] = Integer.MAX_VALUE;
                break;
            }
        }
        return (T)bT2;
    }

    public String toString() {
        return this.getClass().getSimpleName() + " AHC/LHC=" + 2.0 + " AHC-on=" + true + " HCI-on=" + true + " NtLimit=" + 150 + " NtMaxDim=" + 8 + " DEBUG=" + false;
    }

    @Override
    public String bl() {
        K k2 = new K();
        if (this.du() != null) {
            this.a(k2, this.du(), new long[this.kh]);
        }
        return k2.toString();
    }

    private void a(K k2, bT bT2, long[] lArray) {
        int n2 = 0;
        while ((long)n2 < 1L << this.kh) {
            Object object = bT2.b((long)n2, lArray);
            if (object != null) {
                if (object instanceof bT) {
                    this.a(k2, (bT)object, lArray);
                } else {
                    k2.b(bS.e(lArray, 64));
                    k2.c("  v=" + object);
                }
            }
            ++n2;
        }
    }

    @Override
    public String u() {
        K k2 = new K();
        if (this.du() != null) {
            this.a(k2, 0, this.du(), new long[this.kh], true);
        }
        return k2.toString();
    }

    private void a(K k2, int n2, bT bT2, long[] lArray, boolean bl2) {
        int n3;
        String string = "*";
        for (n3 = 0; n3 < n2; ++n3) {
            string = string + "-";
        }
        k2.b(string + "il=" + bT2.bL() + " pl=" + bT2.bM() + " ec=" + bT2.bG() + " inf=[");
        if (bT2.bL() > 0) {
            long l2 = -1L << bT2.bL();
            l2 ^= 0xFFFFFFFFFFFFFFFFL;
            l2 <<= bT2.bM() + 1;
            for (int i2 = 0; i2 < this.kh; ++i2) {
                k2.b(bS.i(lArray[i2] & l2) + ",");
            }
        }
        n2 += bT2.bL();
        k2.c("]  " + bT2);
        n3 = 0;
        while ((long)n3 < 1L << this.kh) {
            Object object = bT2.b((long)n3, lArray);
            if (object != null) {
                if (object instanceof bT) {
                    k2.c(string + "# " + n3 + "  +");
                    this.a(k2, n2 + 1, (bT)object, lArray, bl2);
                } else {
                    k2.b(string + bS.e(lArray, 64));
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
        return new cc(this, null).do();
    }

    @Override
    public ag<T> c(long[] lArray, long[] lArray2) {
        if (lArray.length != this.kh || lArray2.length != this.kh) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.kh);
        }
        ce ce2 = new ce(this, null);
        ce2.f(lArray, lArray2);
        return ce2;
    }

    @Override
    public List<t<T>> e(long[] lArray, long[] lArray2) {
        return this.a(lArray, lArray2, Integer.MAX_VALUE, null, z1.aE());
    }

    @Override
    public <R> List<R> a(long[] lArray, long[] lArray2, int n2, y y2, z1<T, R> z12) {
        if (lArray.length != this.kh || lArray2.length != this.kh) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.kh);
        }
        if (this.du() == null) {
            return new ArrayList();
        }
        co<T, R> co2 = new co<T, R>(null, z12, () -> new t<Object>(new long[this.kh], null));
        bW<T, R> bW2 = new bW<T, R>(this.kh, co2);
        return bW2.a(this.du(), lArray, lArray2, n2);
    }

    @Override
    public int bn() {
        return this.kh;
    }

    @Override
    public int bo() {
        return 64;
    }

    @Override
    public af<T> b(int n2, long ... lArray) {
        return new cg(this).a(n2, n.ae, lArray);
    }

    @Override
    public af<T> a(int n2, k k2, y y2, long ... lArray) {
        return new cg(this).a(n2, k2, lArray);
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
        ce ce2 = new ce(this, z2);
        ab ab2 = new ab(ce2, this, k2, z2);
        ab2.a(d2, lArray);
        return ab2;
    }

    @Override
    public void clear() {
        this.ki = null;
        this.iF = 0;
    }

    static long a(long l2, long l3, long l4) {
        long l5 = l2 | l4 ^ 0xFFFFFFFFFFFFFFFFL;
        return ++l5 & l4 | l3;
    }
}

