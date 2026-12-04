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
import com.sheldera.practicebot.x.ar;
import com.sheldera.practicebot.x.dB;
import com.sheldera.practicebot.x.dD;
import com.sheldera.practicebot.x.dG;
import com.sheldera.practicebot.x.dI;
import com.sheldera.practicebot.x.dP;
import com.sheldera.practicebot.x.dU;
import com.sheldera.practicebot.x.dV;
import com.sheldera.practicebot.x.dY;
import com.sheldera.practicebot.x.dp;
import com.sheldera.practicebot.x.dq;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.ds;
import com.sheldera.practicebot.x.dw;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.n;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z;
import com.sheldera.practicebot.x.z1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class dT<T>
implements ac<T> {
    public static final boolean nE = true;
    static final int nF = 64;
    private static final int nG = Integer.MAX_VALUE;
    private final int nH;
    private final int nI;
    private final int nJ;
    private int iF;
    private dr nK = null;
    private final Q<dr> nL;
    private final Q<dU> nM;
    private final O nN;
    private final dY nO;

    dr eG() {
        return this.nK;
    }

    public dT(int n2) {
        this.nJ = n2;
        this.nL = Q.c(dr::new);
        this.nM = Q.c(dU::new);
        this.nN = O.aW();
        this.nO = dY.eJ();
        aq.e1();
        switch (this.nJ) {
            case 1: {
                this.nH = 2;
                this.nI = 2;
                break;
            }
            case 2: {
                this.nH = 4;
                this.nI = 2;
                break;
            }
            case 3: {
                this.nH = 8;
                this.nI = 2;
                break;
            }
            case 4: {
                this.nH = 16;
                this.nI = 2;
                break;
            }
            case 5: {
                this.nH = 16;
                this.nI = 3;
                break;
            }
            case 6: {
                this.nH = 16;
                this.nI = 5;
                break;
            }
            case 7: {
                this.nH = 16;
                this.nI = 9;
                break;
            }
            case 8: {
                this.nH = 16;
                this.nI = 17;
                break;
            }
            case 9: {
                this.nH = 32;
                this.nI = 17;
                break;
            }
            case 10: {
                this.nH = 32;
                this.nI = 33;
                break;
            }
            case 11: {
                this.nH = 32;
                this.nI = 65;
                break;
            }
            case 12: {
                this.nH = 64;
                this.nI = 65;
                break;
            }
            default: {
                this.nH = 100;
                this.nI = 100;
            }
        }
    }

    public dT(ah ah2) {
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
        if (this.eG() == null) {
            return new D(64);
        }
        return this.a(0, this.eG(), new D(64));
    }

    private D a(int n2, dr dr2, D d2) {
        ++d2.dF;
        int n3 = dr2.bL();
        d2.dN[n3] = d2.dN[n3] + 1;
        int n4 = n2;
        d2.dO[n4] = d2.dO[n4] + 1;
        int n5 = dr2.bG();
        int n6 = 32 - Integer.numberOfLeadingZeros(n5);
        d2.dP[n6] = d2.dP[n6] + 1;
        d2.dL += (n2 += dr2.bL());
        ArrayList<ds> arrayList = new ArrayList<ds>();
        dr2.a(d2, arrayList);
        for (ds ds2 : arrayList) {
            if (ds2.ag() instanceof dr) {
                dr dr3 = (dr)ds2.ag();
                if (dr3.bL() + 1 + dr3.bM() != dr2.bM()) {
                    throw new IllegalStateException();
                }
                this.a(n2 + 1, dr3, d2);
                continue;
            }
            int n7 = n2;
            d2.dM[n7] = d2.dM[n7] + 1;
        }
        if (arrayList.size() != dr2.bG()) {
            System.err.println("WARNING: entry count mismatch: a-found/ec=" + arrayList.size() + "/" + dr2.bG());
        }
        int n8 = 4;
        d2.dK += (long)aq.i(31);
        int n9 = dr2.bG();
        d2.dK += 16L;
        if (n9 == 1 && dr2 != this.eG() && this.iF > 1) {
            System.err.println("WARNING: found lonely node...");
        }
        if (n9 == 0 && dr2 != this.eG()) {
            System.err.println("WARNING: found ZOMBIE node...");
        }
        if (this.nJ <= 31 && (long)dr2.bG() > 1L << this.nJ) {
            System.err.println("WARNING: Over-populated node found: ec=" + dr2.bG());
        }
        d2.dJ += n9;
        return d2;
    }

    @Override
    public T a(long[] lArray, T t2) {
        Object object;
        long[] lArray2 = dq.m1(this.nJ);
        Object object2 = object = t2 == null ? aq.h0 : t2;
        if (this.eG() == null) {
            this.a(lArray, object, lArray2);
            return null;
        }
        Object object3 = this.eG();
        while (object3 instanceof dr) {
            dr dr2 = object3;
            object3 = dr2.a(lArray, object, this, lArray2);
        }
        return (T)object3;
    }

    private void a(long[] lArray, Object object, long[] lArray2) {
        this.nK = dr.b(this.nJ, 0, 63, this);
        ar.a(lArray, this.nK.bM(), lArray2);
        this.nK.a(lArray2, lArray, object, this);
        this.cw();
    }

    @Override
    public boolean c(long ... lArray) {
        long[] lArray2 = dq.m1(this.nJ);
        Object object = this.eG();
        while (object instanceof dr) {
            dr dr2 = object;
            object = dr2.a(lArray, true, null, null, this, lArray2);
        }
        return object != null;
    }

    @Override
    public T d(long ... lArray) {
        long[] lArray2 = dq.m1(this.nJ);
        Object object = this.eG();
        while (object instanceof dr) {
            dr dr2 = object;
            object = dr2.a(lArray, true, null, null, this, lArray2);
        }
        return (T)(object == aq.h0 ? null : object);
    }

    @Override
    public T e(long ... lArray) {
        long[] lArray2 = dq.m1(this.nJ);
        Object object = this.eG();
        dr dr2 = null;
        while (object instanceof dr) {
            dr dr3 = object;
            object = dr3.a(lArray, false, dr2, null, this, lArray2);
            dr2 = dr3;
        }
        return (T)object;
    }

    @Override
    public T d(long[] lArray, long[] lArray2) {
        dr dr2;
        long[] lArray3 = dq.m1(this.nJ);
        dr[] drArray = new dr[64];
        int n2 = 0;
        Object object = this.eG();
        dr dr3 = null;
        dU dU2 = this.nM.get().z(lArray2);
        while (object instanceof dr) {
            dr2 = object;
            drArray[n2++] = dr2;
            object = dr2.a(lArray, false, dr3, dU2, this, lArray3);
            dr3 = dr2;
        }
        dr dr4 = dr2 = object == aq.h0 ? null : object;
        if (dU2.mh != Integer.MAX_VALUE) {
            if (drArray[n2 - 1].bG() == 0 && n2 > 1) {
                --n2;
            }
            while (n2 > 0) {
                if (drArray[--n2].bM() + 1 < dU2.mh) continue;
                object = drArray[n2];
                while (object instanceof dr) {
                    dr dr5 = (dr)object;
                    object = dr5.a(lArray2, dr2, this, lArray3);
                }
                dU2.mh = Integer.MAX_VALUE;
                break;
            }
        }
        this.nM.p(dU2);
        return (T)dr2;
    }

    public String toString() {
        return this.getClass().getSimpleName() + " HCI-on=" + true + " BstSize=" + this.nI + "/" + this.nH + " DEBUG=" + false;
    }

    @Override
    public String bl() {
        K k2 = new K();
        if (this.eG() != null) {
            this.a(k2, this.eG());
        }
        return k2.toString();
    }

    private void a(K k2, dr dr2) {
        dV dV2 = dr2.eu();
        while (dV2.dX()) {
            ds ds2 = dV2.eI();
            if (ds2.ag() instanceof dr) {
                this.a(k2, (dr)ds2.ag());
                continue;
            }
            k2.b(dp.e(ds2.af(), 64));
            k2.c("  v=" + ds2.ag());
        }
    }

    @Override
    public String u() {
        K k2 = new K();
        if (this.eG() != null) {
            this.a(k2, 0, this.eG(), new long[this.nJ], true);
        }
        return k2.toString();
    }

    private void a(K k2, int n2, dr dr2, long[] lArray, boolean bl2) {
        String string = "*";
        for (int i2 = 0; i2 < n2; ++i2) {
            string = string + "-";
        }
        k2.b(string + "il=" + dr2.bL() + " pl=" + dr2.bM() + " ec=" + dr2.bG() + " inf=[");
        if (dr2.bL() > 0) {
            long l2 = -1L << dr2.bL();
            l2 ^= 0xFFFFFFFFFFFFFFFFL;
            l2 <<= dr2.bM() + 1;
            for (int i3 = 0; i3 < this.nJ; ++i3) {
                k2.b(dp.i(lArray[i3] & l2) + ",");
            }
        }
        n2 += dr2.bL();
        k2.c("]  " + dr2);
        dV dV2 = dr2.eu();
        while (dV2.dX()) {
            ds ds2 = dV2.eI();
            if (ds2.ag() instanceof dr) {
                k2.c(string + "# " + Arrays.toString(ds2.ae()) + "  +");
                this.a(k2, n2 + 1, (dr)ds2.ag(), ds2.af(), bl2);
                continue;
            }
            k2.b(string + dp.e(ds2.af(), 64));
            k2.b("  hcPos=" + Arrays.toString(ds2.ae()));
            if (bl2) {
                k2.b("  v=" + ds2.ag());
            }
            k2.c("");
        }
    }

    @Override
    public ad<T> bm() {
        return new dB(this, null).ez();
    }

    @Override
    public ag<T> c(long[] lArray, long[] lArray2) {
        if (lArray.length != this.nJ || lArray2.length != this.nJ) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.nJ);
        }
        dG dG2 = new dG(this, null);
        dG2.f(lArray, lArray2);
        return dG2;
    }

    @Override
    public ag<T> a(long[] lArray, long[] lArray2, y y2) {
        if (lArray.length != this.nJ || lArray2.length != this.nJ) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.nJ);
        }
        dG dG2 = new dG(this, y2);
        dG2.f(lArray, lArray2);
        return dG2;
    }

    @Override
    public List<t<T>> e(long[] lArray, long[] lArray2) {
        return this.a(lArray, lArray2, Integer.MAX_VALUE, null, z1.aE());
    }

    @Override
    public <R> List<R> a(long[] lArray, long[] lArray2, int n2, y object, z1<T, R> z12) {
        Object object2;
        if (lArray.length != this.nJ || lArray2.length != this.nJ) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.nJ);
        }
        if (this.eG() == null) {
            return new ArrayList();
        }
        if (object == null) {
            object2 = new aa();
            ((aa)object2).b(lArray, lArray2);
            object = object2;
        }
        object2 = new dP<T, R>((y)object, z12, () -> new t<Object>(new long[this.nJ], null));
        dw dw2 = new dw(this.nJ, object2);
        return dw2.a(this.eG(), lArray, lArray2, n2);
    }

    @Override
    public int bn() {
        return this.nJ;
    }

    @Override
    public int bo() {
        return 64;
    }

    @Override
    public af<T> b(int n2, long ... lArray) {
        return new dI(this).a(n2, n.ae, lArray);
    }

    @Override
    public af<T> a(int n2, k k2, y y2, long ... lArray) {
        return new dD(this, n2, lArray, k2);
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
        dG dG2 = new dG(this, z2);
        ab ab2 = new ab(dG2, this, k2, z2);
        ab2.a(d2, lArray);
        return ab2;
    }

    @Override
    public void clear() {
        this.nK = null;
        this.iF = 0;
    }

    Q<dr> de() {
        return this.nL;
    }

    O dg() {
        return this.nN;
    }

    public dY eH() {
        return this.nO;
    }
}

