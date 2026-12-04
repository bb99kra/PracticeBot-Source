/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.O;
import com.sheldera.practicebot.x.Q;
import com.sheldera.practicebot.x.aa;
import com.sheldera.practicebot.x.ab;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.ad;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.ah;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.cE;
import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cG;
import com.sheldera.practicebot.x.cK;
import com.sheldera.practicebot.x.cP;
import com.sheldera.practicebot.x.cR;
import com.sheldera.practicebot.x.cU;
import com.sheldera.practicebot.x.cW;
import com.sheldera.practicebot.x.dd;
import com.sheldera.practicebot.x.di;
import com.sheldera.practicebot.x.dj;
import com.sheldera.practicebot.x.dm;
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

public class dh<T>
implements ac<T> {
    public static final boolean lV = true;
    static final int lW = 64;
    private static final int lX = Integer.MAX_VALUE;
    private final int lY;
    private final int lZ;
    private final int ma;
    private int iF = 0;
    private cF mb = null;
    private final Q<cF> mc;
    private final Q<di> md;
    private final O me;
    private final dm mf;

    cF dT() {
        return this.mb;
    }

    public dh(int n2) {
        this.ma = n2;
        this.mc = Q.c(cF::new);
        this.md = Q.c(di::new);
        this.me = O.aW();
        this.mf = dm.ea();
        aq.e1();
        switch (this.ma) {
            case 1: {
                this.lY = 2;
                this.lZ = 2;
                break;
            }
            case 2: {
                this.lY = 4;
                this.lZ = 2;
                break;
            }
            case 3: {
                this.lY = 8;
                this.lZ = 2;
                break;
            }
            case 4: {
                this.lY = 16;
                this.lZ = 2;
                break;
            }
            case 5: {
                this.lY = 16;
                this.lZ = 3;
                break;
            }
            case 6: {
                this.lY = 16;
                this.lZ = 5;
                break;
            }
            case 7: {
                this.lY = 16;
                this.lZ = 9;
                break;
            }
            case 8: {
                this.lY = 16;
                this.lZ = 17;
                break;
            }
            case 9: {
                this.lY = 32;
                this.lZ = 17;
                break;
            }
            case 10: {
                this.lY = 32;
                this.lZ = 33;
                break;
            }
            case 11: {
                this.lY = 32;
                this.lZ = 65;
                break;
            }
            case 12: {
                this.lY = 64;
                this.lZ = 65;
                break;
            }
            default: {
                this.lY = 100;
                this.lZ = 100;
            }
        }
    }

    public dh(ah ah2) {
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
        if (this.dT() == null) {
            return new D(64);
        }
        return this.a(0, this.dT(), new D(64));
    }

    private D a(int n2, cF cF2, D d2) {
        ++d2.dF;
        int n3 = cF2.bL();
        d2.dN[n3] = d2.dN[n3] + 1;
        int n4 = n2;
        d2.dO[n4] = d2.dO[n4] + 1;
        int n5 = cF2.bG();
        int n6 = 32 - Integer.numberOfLeadingZeros(n5);
        d2.dP[n6] = d2.dP[n6] + 1;
        d2.dL += (n2 += cF2.bL());
        ArrayList<cG> arrayList = new ArrayList<cG>();
        cF2.a(d2, arrayList);
        for (cG cG2 : arrayList) {
            if (cG2.ag() instanceof cF) {
                cF cF3 = (cF)cG2.ag();
                if (cF3.bL() + 1 + cF3.bM() != cF2.bM()) {
                    throw new IllegalStateException();
                }
                this.a(n2 + 1, cF3, d2);
                continue;
            }
            int n7 = n2;
            d2.dM[n7] = d2.dM[n7] + 1;
        }
        if (arrayList.size() != cF2.bG()) {
            System.err.println("WARNING: entry count mismatch: a-found/ec=" + arrayList.size() + "/" + cF2.bG());
        }
        int n8 = 4;
        d2.dK += (long)aq.i(31);
        int n9 = cF2.bG();
        d2.dK += 16L;
        if (n9 == 1 && cF2 != this.dT() && this.iF > 1) {
            System.err.println("WARNING: found lonely node...");
        }
        if (n9 == 0 && cF2 != this.dT()) {
            System.err.println("WARNING: found ZOMBIE node...");
        }
        if (this.ma <= 31 && (long)cF2.bG() > 1L << this.ma) {
            System.err.println("WARNING: Over-populated node found: ec=" + cF2.bG());
        }
        d2.dJ += n9;
        return d2;
    }

    @Override
    public T a(long[] lArray, T t2) {
        Object object = aq.j(t2);
        if (this.dT() == null) {
            this.h(lArray, object);
            return null;
        }
        Object object2 = this.dT();
        while (object2 instanceof cF) {
            cF cF2 = object2;
            object2 = cF2.a(lArray, object, this);
        }
        return (T)object2;
    }

    private void h(long[] lArray, Object object) {
        this.mb = cF.b(this.ma, 0, 63, this);
        long l2 = aq.a(lArray, this.mb.bM());
        this.mb.b(l2, lArray, object, this);
        this.cw();
    }

    @Override
    public boolean c(long ... lArray) {
        Object object = this.dT();
        while (object instanceof cF) {
            cF cF2 = object;
            object = cF2.a(lArray, true, null, null, this);
        }
        return object != null;
    }

    @Override
    public T d(long ... lArray) {
        Object object = this.dT();
        while (object instanceof cF) {
            cF cF2 = object;
            object = cF2.a(lArray, true, null, null, this);
        }
        return (T)(object == aq.h0 ? null : object);
    }

    @Override
    public T e(long ... lArray) {
        Object object = this.dT();
        cF cF2 = null;
        while (object instanceof cF) {
            cF cF3 = object;
            object = cF3.a(lArray, false, cF2, null, this);
            cF2 = cF3;
        }
        return (T)object;
    }

    @Override
    public T d(long[] lArray, long[] lArray2) {
        cF cF2;
        cF[] cFArray = new cF[64];
        int n2 = 0;
        Object object = this.dT();
        cF cF3 = null;
        di di2 = this.md.get().u(lArray2);
        while (object instanceof cF) {
            cF2 = object;
            cFArray[n2++] = cF2;
            object = cF2.a(lArray, false, cF3, di2, this);
            cF3 = cF2;
        }
        cF cF4 = cF2 = object == aq.h0 ? null : object;
        if (di2.mh != Integer.MAX_VALUE) {
            if (cFArray[n2 - 1].bG() == 0 && n2 > 1) {
                --n2;
            }
            while (n2 > 0) {
                if (cFArray[--n2].bM() + 1 < di2.mh) continue;
                object = cFArray[n2];
                while (object instanceof cF) {
                    cF cF5 = (cF)object;
                    object = cF5.a(lArray2, (Object)cF2, this);
                }
                di2.mh = Integer.MAX_VALUE;
                break;
            }
        }
        this.md.p(di2);
        return (T)cF2;
    }

    @Override
    public T c(long[] lArray, T t2) {
        T t3 = this.d(lArray);
        return t3 == null ? t2 : t3;
    }

    @Override
    public T d(long[] lArray, T t2) {
        cG cG2;
        if (this.dT() == null) {
            this.h(lArray, aq.j(t2));
            return null;
        }
        Object object = this.dT();
        do {
            long l2;
            cF cF2;
            if ((cG2 = (cF2 = object).h(l2 = aq.a(lArray, cF2.bM()), lArray)) != null) continue;
            this.cw();
            cF2.b(l2, lArray, aq.j(t2), this);
            return null;
        } while ((object = cG2.ag()) instanceof cF);
        return aq.k(object);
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
        cG cG2;
        if (this.dT() == null) {
            return false;
        }
        Object object = this.dT();
        do {
            long l2;
            cF cF2;
            if ((cG2 = (cF2 = object).h(l2 = aq.a(lArray, cF2.bM()), lArray)) != null) continue;
            return false;
        } while ((object = cG2.ag()) instanceof cF);
        if (Objects.equals(aq.j(t2), object)) {
            cG2.c(aq.j(t3));
            return true;
        }
        return false;
    }

    @Override
    public T f(long[] lArray, T t2) {
        cG cG2;
        if (this.dT() == null) {
            return null;
        }
        Object object = this.dT();
        do {
            long l2;
            cF cF2;
            if ((cG2 = (cF2 = object).h(l2 = aq.a(lArray, cF2.bM()), lArray)) != null) continue;
            return null;
        } while ((object = cG2.ag()) instanceof cF);
        cG2.c(aq.j(t2));
        return aq.k(object);
    }

    @Override
    public T a(long[] lArray, Function<long[], ? extends T> function) {
        cG cG2;
        if (this.dT() == null) {
            T t2 = function.apply(lArray);
            if (t2 != null) {
                this.h(lArray, aq.j(t2));
            }
            return t2;
        }
        Object object = this.dT();
        do {
            long l2;
            cF cF2;
            if ((cG2 = (cF2 = object).h(l2 = aq.a(lArray, cF2.bM()), lArray)) != null) continue;
            T t3 = function.apply(lArray);
            if (t3 != null) {
                this.cw();
                cF2.b(l2, lArray, aq.j(t3), this);
            }
            return t3;
        } while ((object = cG2.ag()) instanceof cF);
        return aq.k(object);
    }

    @Override
    public T a(long[] lArray, BiFunction<long[], ? super T, ? extends T> biFunction) {
        if (this.dT() == null) {
            return null;
        }
        Object object = this.dT();
        cF cF2 = null;
        while (object instanceof cF) {
            cF cF3 = object;
            long l2 = aq.a(lArray, cF3.bM());
            object = cF3.a(l2, lArray, cF2, this, false, biFunction);
            cF2 = cF3;
        }
        return (T)object;
    }

    @Override
    public T b(long[] lArray, BiFunction<long[], ? super T, ? extends T> biFunction) {
        if (this.dT() == null) {
            T t2 = biFunction.apply(lArray, null);
            if (t2 != null) {
                this.h(lArray, aq.j(t2));
            }
            return t2;
        }
        Object object = this.dT();
        cF cF2 = null;
        while (object instanceof cF) {
            cF cF3 = object;
            long l2 = aq.a(lArray, cF3.bM());
            object = cF3.a(l2, lArray, cF2, this, true, biFunction);
            cF2 = cF3;
        }
        return (T)object;
    }

    public String toString() {
        return this.getClass().getSimpleName() + " HCI-on=" + true + " BstSize=" + this.lZ + "/" + this.lY + " DEBUG=" + false;
    }

    @Override
    public String bl() {
        K k2 = new K();
        if (this.dT() != null) {
            this.a(k2, this.dT());
        }
        return k2.toString();
    }

    private void a(K k2, cF cF2) {
        dj dj2 = cF2.dF();
        while (dj2.dX()) {
            cG cG2 = dj2.dY();
            if (cG2.ag() instanceof cF) {
                this.a(k2, (cF)cG2.ag());
                continue;
            }
            k2.b(cE.e(cG2.af(), 64));
            k2.c("  v=" + cG2.ag());
        }
    }

    @Override
    public String u() {
        K k2 = new K();
        if (this.dT() != null) {
            this.a(k2, 0, this.dT(), new long[this.ma], true);
        }
        return k2.toString();
    }

    private void a(K k2, int n2, cF cF2, long[] lArray, boolean bl2) {
        String string = "*";
        for (int i2 = 0; i2 < n2; ++i2) {
            string = string + "-";
        }
        k2.b(string + "il=" + cF2.bL() + " pl=" + cF2.bM() + " ec=" + cF2.bG() + " inf=[");
        if (cF2.bL() > 0) {
            long l2 = -1L << cF2.bL();
            l2 ^= 0xFFFFFFFFFFFFFFFFL;
            l2 <<= cF2.bM() + 1;
            for (int i3 = 0; i3 < this.ma; ++i3) {
                k2.b(cE.i(lArray[i3] & l2) + ",");
            }
        }
        n2 += cF2.bL();
        k2.c("]  " + cF2);
        dj dj2 = cF2.dF();
        while (dj2.dX()) {
            cG cG2 = dj2.dY();
            if (cG2.ag() instanceof cF) {
                k2.c(string + "# " + cG2.an() + "  +");
                this.a(k2, n2 + 1, (cF)cG2.ag(), cG2.af(), bl2);
                continue;
            }
            k2.b(string + cE.e(cG2.af(), 64));
            k2.b("  hcPos=" + cG2.an());
            if (bl2) {
                k2.b("  v=" + cG2.ag());
            }
            k2.c("");
        }
    }

    @Override
    public ad<T> bm() {
        return new cP(this, null).dM();
    }

    @Override
    public ag<T> c(long[] lArray, long[] lArray2) {
        if (lArray.length != this.ma || lArray2.length != this.ma) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.ma);
        }
        cU cU2 = new cU(this, null);
        cU2.f(lArray, lArray2);
        return cU2;
    }

    @Override
    public ag<T> a(long[] lArray, long[] lArray2, y y2) {
        if (lArray.length != this.ma || lArray2.length != this.ma) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.ma);
        }
        cU cU2 = new cU(this, y2);
        cU2.f(lArray, lArray2);
        return cU2;
    }

    @Override
    public List<t<T>> e(long[] lArray, long[] lArray2) {
        return this.a(lArray, lArray2, Integer.MAX_VALUE, null, z1.aE());
    }

    @Override
    public <R> List<R> a(long[] lArray, long[] lArray2, int n2, y object, z1<T, R> z12) {
        Object object2;
        if (lArray.length != this.ma || lArray2.length != this.ma) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.ma);
        }
        if (this.dT() == null) {
            return new ArrayList();
        }
        if (object == null) {
            object2 = new aa();
            ((aa)object2).b(lArray, lArray2);
            object = object2;
        }
        object2 = new dd<T, R>((y)object, z12, () -> new t<Object>(new long[this.ma], null));
        cK cK2 = new cK(object2);
        return cK2.a(this.dT(), lArray, lArray2, n2);
    }

    @Override
    public int bn() {
        return this.ma;
    }

    @Override
    public int bo() {
        return 64;
    }

    @Override
    public af<T> b(int n2, long ... lArray) {
        return new cW(this).a(n2, n.ae, lArray);
    }

    @Override
    public af<T> a(int n2, k k2, y y2, long ... lArray) {
        return new cR(this, n2, lArray, k2);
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
        cU cU2 = new cU(this, z2);
        ab ab2 = new ab(cU2, this, k2, z2);
        ab2.a(d2, lArray);
        return ab2;
    }

    @Override
    public void clear() {
        this.mb = null;
        this.iF = 0;
    }

    Q<cF> de() {
        return this.mc;
    }

    public O dg() {
        return this.me;
    }

    public dm dU() {
        return this.mf;
    }
}

