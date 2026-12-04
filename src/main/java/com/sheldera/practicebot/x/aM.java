/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.R;
import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.U;
import com.sheldera.practicebot.x.aA;
import com.sheldera.practicebot.x.aC;
import com.sheldera.practicebot.x.aF;
import com.sheldera.practicebot.x.aI;
import com.sheldera.practicebot.x.aO;
import com.sheldera.practicebot.x.ab;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.ah;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.n;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z;
import com.sheldera.practicebot.x.z1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class aM<T>
implements ac<T> {
    public static final boolean gw = true;
    static final boolean gx = true;
    public static final int gy = 50;
    static final int gz = 64;
    private static final int gA = Integer.MAX_VALUE;
    private final int gB;
    private final AtomicInteger gC = new AtomicInteger();
    private S gD = null;

    S cv() {
        return this.gD;
    }

    void f(S s2) {
        this.gD = s2;
    }

    public aM(int n2) {
        this.gB = n2;
        aq.e1();
    }

    public aM(ah ah2) {
        this.gB = ah2.bq();
        aq.e1();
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
        this.gC.incrementAndGet();
    }

    void cx() {
        this.gC.decrementAndGet();
    }

    @Override
    public int size() {
        return this.gC.get();
    }

    @Override
    public D bk() {
        if (this.cv() == null) {
            return new D(64);
        }
        return this.a(0, this.cv(), new D(64));
    }

    /*
     * WARNING - void declaration
     */
    private D a(int n2, S s2, D d2) {
        int n3;
        int n4;
        int n10;
        ++d2.dF;
        if (s2.bE()) {
            ++d2.dG;
        }
        if (s2.bF()) {
            ++d2.dI;
        }
        int n5 = s2.bL();
        d2.dN[n5] = d2.dN[n5] + 1;
        int n6 = n2;
        d2.dO[n6] = d2.dO[n6] + 1;
        int n52 = s2.bG();
        int n7 = 32 - Integer.numberOfLeadingZeros(n52);
        d2.dP[n7] = d2.dP[n7] + 1;
        d2.dL += (n2 += s2.bL());
        if (s2.bO() != null) {
            void e2;
            Object[] objectArray = s2.bO();
            n10 = objectArray.length;
            boolean n11 = false;
            while (e2 < n10) {
                Object object = objectArray[e2];
                if (object instanceof S) {
                    this.a(n2 + 1, (S)object, d2);
                } else if (object != null) {
                    int n8 = n2;
                    d2.dM[n8] = d2.dM[n8] + 1;
                }
                ++e2;
            }
        } else {
            ArrayList<Object> arrayList = new ArrayList<Object>();
            aO.a(s2.bN(), d2, this.gB, arrayList);
            for (Object e2 : arrayList) {
                if (e2 instanceof S) {
                    this.a(n2 + 1, (S)e2, d2);
                    continue;
                }
                if (e2 == null) continue;
                int n9 = n2;
                d2.dM[n9] = d2.dM[n9] + 1;
            }
            if (arrayList.size() != s2.bD()) {
                System.err.println("WARNING: entry count mismatch: a-found/ec=" + arrayList.size() + "/" + s2.bG());
            }
        }
        int n9 = 4;
        d2.dK += (long)aq.i(31);
        n10 = s2.bG();
        d2.dK += (long)(16 + aq.i(R.n(s2.eK)));
        d2.dK = d2.dK + (s2.bO() != null ? (long)(16 + aq.i(s2.bO().length * 4)) : 0L);
        if (n10 == 1 && s2 != this.cv() && this.gC.get() > 1) {
            System.err.println("WARNING: found lonely node...");
        }
        if (n10 == 0 && s2 != this.cv()) {
            System.err.println("WARNING: found ZOMBIE node...");
        }
        if (this.gB <= 31 && (long)s2.bG() > 1L << this.gB) {
            System.err.println("WARNING: Over-populated node found: ec=" + s2.bG());
        }
        if ((n4 = R.s(n3 = s2.e(s2.bG(), this.gB))) < s2.eK.length) {
            System.err.println("Array too large: " + s2.eK.length + " - " + n4 + " = " + (s2.eK.length - n4));
        }
        d2.dJ += n10;
        return d2;
    }

    @Override
    public T a(long[] lArray, T t2) {
        Object object;
        Object object2 = object = t2 == null ? aq.h0 : t2;
        if (this.cv() == null) {
            this.h(lArray, object);
            return null;
        }
        Object object3 = this.cv();
        while (object3 instanceof S) {
            S s2 = object3;
            object3 = s2.a(lArray, object, this);
        }
        return (T)object3;
    }

    void h(long[] lArray, Object object) {
        this.gD = S.d(this.gB, 0, 63);
        long l2 = aq.a(lArray, this.gD.bM());
        this.gD.a(l2, -1, lArray, object);
        this.cw();
    }

    @Override
    public boolean c(long ... lArray) {
        Object object = this.cv();
        while (object instanceof S) {
            S s2 = object;
            object = s2.a(lArray, true, null, null, null, this);
        }
        return object != null;
    }

    @Override
    public T d(long ... lArray) {
        Object object = this.cv();
        while (object instanceof S) {
            S s2 = object;
            object = s2.a(lArray, true, null, null, null, this);
        }
        return (T)(object == aq.h0 ? null : object);
    }

    @Override
    public T e(long ... lArray) {
        Object object = this.cv();
        S s2 = null;
        while (object instanceof S) {
            S s3 = object;
            object = s3.a(lArray, false, s2, null, null, this);
            s2 = s3;
        }
        return (T)object;
    }

    @Override
    public T d(long[] lArray, long[] lArray2) {
        S s2;
        S[] sArray = new S[64];
        int n2 = 0;
        Object object = this.cv();
        S s3 = null;
        int[] nArray = new int[]{Integer.MAX_VALUE};
        while (object instanceof S) {
            s2 = object;
            sArray[n2++] = s2;
            object = s2.a(lArray, false, s3, lArray2, nArray, this);
            s3 = s2;
        }
        S s4 = s2 = object == aq.h0 ? null : object;
        if (nArray[0] != Integer.MAX_VALUE) {
            if (sArray[n2 - 1].bG() == 0 && n2 > 1) {
                --n2;
            }
            while (n2 > 0) {
                if (sArray[--n2].bM() + 1 < nArray[0]) continue;
                object = sArray[n2];
                while (object instanceof S) {
                    S s5 = (S)object;
                    object = s5.a(lArray2, s2, this);
                }
                nArray[0] = Integer.MAX_VALUE;
                break;
            }
        }
        return (T)s2;
    }

    public String toString() {
        return this.getClass().getSimpleName() + " AHC/LHC=" + 2.0 + " AHC-on=" + true + " HCI-on=" + true + " NtLimit=" + 150 + " NtMaxDim=" + 6 + " DEBUG=" + false;
    }

    @Override
    public String bl() {
        K k2 = new K();
        if (this.cv() != null) {
            this.a(k2, this.cv(), new long[this.gB]);
        }
        return k2.toString();
    }

    private void a(K k2, S s2, long[] lArray) {
        int n2 = 0;
        while ((long)n2 < 1L << this.gB) {
            Object object = s2.b((long)n2, lArray);
            if (object != null) {
                if (object instanceof S) {
                    this.a(k2, (S)object, lArray);
                } else {
                    k2.b(R.e(lArray, 64));
                    k2.c("  v=" + object);
                }
            }
            ++n2;
        }
    }

    @Override
    public String u() {
        K k2 = new K();
        if (this.cv() != null) {
            this.a(k2, 0, this.cv(), new long[this.gB], true);
        }
        return k2.toString();
    }

    private void a(K k2, int n2, S s2, long[] lArray, boolean bl2) {
        int n3;
        String string = "*";
        for (n3 = 0; n3 < n2; ++n3) {
            string = string + "-";
        }
        k2.b(string + "il=" + s2.bL() + " pl=" + s2.bM() + " ec=" + s2.bG() + " inf=[");
        if (s2.bL() > 0) {
            long l2 = -1L << s2.bL();
            l2 ^= 0xFFFFFFFFFFFFFFFFL;
            l2 <<= s2.bM() + 1;
            for (int i2 = 0; i2 < this.gB; ++i2) {
                k2.b(R.i(lArray[i2] & l2) + ",");
            }
        }
        n2 += s2.bL();
        k2.c("]  " + s2);
        n3 = 0;
        while ((long)n3 < 1L << this.gB) {
            Object object = s2.b((long)n3, lArray);
            if (object != null) {
                if (object instanceof S) {
                    k2.c(string + "# " + n3 + "  +");
                    this.a(k2, n2 + 1, (S)object, lArray, bl2);
                } else {
                    k2.b(string + R.e(lArray, 64));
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
        return new aA(this, null).cf();
    }

    @Override
    public ag<T> c(long[] lArray, long[] lArray2) {
        if (lArray.length != this.gB || lArray2.length != this.gB) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.gB);
        }
        aC aC2 = new aC(this, null);
        aC2.f(lArray, lArray2);
        return aC2;
    }

    @Override
    public List<t<T>> e(long[] lArray, long[] lArray2) {
        return this.a(lArray, lArray2, Integer.MAX_VALUE, null, z1.aE());
    }

    @Override
    public <R> List<R> a(long[] lArray, long[] lArray2, int n2, y y2, z1<T, R> z12) {
        if (lArray.length != this.gB || lArray2.length != this.gB) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.gB);
        }
        if (this.cv() == null) {
            return new ArrayList();
        }
        aI<T, R> aI2 = new aI<T, R>(null, z12, () -> new t<Object>(new long[this.gB], null));
        U<T, R> u2 = new U<T, R>(this.gB, aI2);
        return u2.a(this.cv(), lArray, lArray2, n2);
    }

    @Override
    public int bn() {
        return this.gB;
    }

    @Override
    public int bo() {
        return 64;
    }

    @Override
    public af<T> b(int n2, long ... lArray) {
        return new aF(this).a(n2, n.ae, lArray);
    }

    @Override
    public af<T> a(int n2, k k2, y y2, long ... lArray) {
        return new aF(this).a(n2, k2, lArray);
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
        aC aC2 = new aC(this, z2);
        ab ab2 = new ab(aC2, this, k2, z2);
        ab2.a(d2, lArray);
        return ab2;
    }

    @Override
    public void clear() {
        this.gD = null;
        this.gC.set(0);
    }

    void bd(int n2) {
        this.gC.addAndGet(-n2);
    }

    static long a(long l2, long l3, long l4) {
        long l5 = l2 | l4 ^ 0xFFFFFFFFFFFFFFFFL;
        return ++l5 & l4 | l3;
    }
}

