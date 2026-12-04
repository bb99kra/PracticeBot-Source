/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.N;
import com.sheldera.practicebot.x.ar;
import com.sheldera.practicebot.x.dT;
import com.sheldera.practicebot.x.dU;
import com.sheldera.practicebot.x.dV;
import com.sheldera.practicebot.x.dZ;
import com.sheldera.practicebot.x.dq;
import com.sheldera.practicebot.x.ds;
import com.sheldera.practicebot.x.dt;
import com.sheldera.practicebot.x.du;
import com.sheldera.practicebot.x.t;
import java.util.List;

public class dr {
    public byte kP;
    public byte kQ;
    private int eJ = 0;
    private byte hB = 0;
    private byte hC = 0;
    private dZ mC;
    private static int eP = 0;
    private static int eQ = 0;
    public static int kS = 0;
    public static int kT = 0;

    dr() {
    }

    static dr es() {
        return new dr();
    }

    private void a(int n2, int n3, int n4, dT<?> dT2) {
        this.hC = (byte)(n2 + 1);
        this.hB = (byte)(n3 + 1);
        this.eJ = 0;
        switch (n4) {
            case 1: {
                this.kP = (byte)2;
                this.kQ = (byte)3;
                break;
            }
            case 2: {
                this.kP = (byte)4;
                this.kQ = (byte)3;
                break;
            }
            case 3: {
                this.kP = (byte)8;
                this.kQ = (byte)3;
                break;
            }
            case 4: {
                this.kP = (byte)16;
                this.kQ = (byte)3;
                break;
            }
            case 5: {
                this.kP = (byte)16;
                this.kQ = (byte)5;
                break;
            }
            case 6: {
                this.kP = (byte)16;
                this.kQ = (byte)7;
                break;
            }
            case 7: {
                this.kP = (byte)16;
                this.kQ = (byte)11;
                break;
            }
            case 8: {
                this.kP = (byte)16;
                this.kQ = (byte)21;
                break;
            }
            case 9: {
                this.kP = (byte)32;
                this.kQ = (byte)21;
                break;
            }
            case 10: {
                this.kP = (byte)32;
                this.kQ = (byte)36;
                break;
            }
            case 11: {
                this.kP = (byte)32;
                this.kQ = (byte)71;
                break;
            }
            case 12: {
                this.kP = (byte)64;
                this.kQ = (byte)71;
                break;
            }
            default: {
                this.kP = (byte)100;
                this.kQ = (byte)100;
            }
        }
        this.mC = this.b(dT2);
    }

    public static dr b(int n2, int n3, int n4, dT<?> dT2) {
        dr dr2 = dT2.de().get();
        dr2.a(n3, n4, n2, dT2);
        return dr2;
    }

    private void a(dT<?> dT2) {
        this.eJ = 0;
        this.et().eP();
        dT2.eH().e(this.mC);
        this.mC = null;
        dT2.de().p(this);
    }

    Object a(long[] lArray, Object object, dT<?> dT2, long[] lArray2) {
        ar.a(lArray, this.bM(), lArray2);
        Object object2 = this.a(lArray2, lArray, object, dT2);
        if (object2 == null) {
            dT2.cw();
        }
        return object2;
    }

    Object a(long[] lArray, boolean bl2, dr dr2, dU dU2, dT<?> dT2, long[] lArray2) {
        ar.a(lArray, this.bM(), lArray2);
        if (bl2) {
            ds ds2 = this.ad(lArray2, lArray);
            return ds2 != null ? ds2.ag() : null;
        }
        Object object = this.b(lArray2, lArray, dU2, dT2);
        if (object != null && !(object instanceof dr)) {
            dT2.cx();
            if (this.bG() == 1) {
                this.a(lArray, dr2, dT2);
            }
        }
        return object;
    }

    private long ax(int n2) {
        return -1L << n2 + 1;
    }

    public dr a(long[] lArray, Object object, long[] lArray2, Object object2, int n2, dT<?> dT2) {
        int n3 = this.bM() - n2;
        int n4 = n2 - 1;
        dr dr2 = dr.b(lArray.length, n3, n4, dT2);
        long[] lArray3 = dq.m1(lArray.length);
        ar.a(lArray, n4, lArray3);
        long[] lArray4 = dq.m1(lArray2.length);
        ar.a(lArray2, n4, lArray4);
        if (dq.aa(lArray3, lArray4)) {
            dr2.a(0, lArray3, lArray, object, dT2);
            dr2.a(1, lArray4, lArray2, object2, dT2);
        } else {
            dr2.a(0, lArray4, lArray2, object2, dT2);
            dr2.a(1, lArray3, lArray, object, dT2);
        }
        return dr2;
    }

    private static int b(long[] lArray, long[] lArray2, long l2) {
        long l3 = 0L;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            l3 |= lArray[i2] ^ lArray2[i2];
        }
        return 64 - Long.numberOfLeadingZeros(l3 & l2);
    }

    private void a(long[] lArray, dr dr2, dT<?> dT2) {
        if (dr2 == null || this.bG() > 2) {
            return;
        }
        ds ds2 = this.mC.eQ();
        long[] lArray2 = dq.m1(lArray.length);
        ar.a(lArray, dr2.bM(), lArray2);
        if (ds2.ag() instanceof dr) {
            long[] lArray3 = ds2.af();
            dr dr3 = (dr)ds2.ag();
            int n2 = this.bL() + 1 + dr3.bL();
            dr3.az(n2);
            dr2.g(lArray2, lArray3, dr3);
        } else {
            dr2.g(lArray2, ds2.af(), ds2.ag());
        }
        this.a(dT2);
    }

    private void a(int n2, long[] lArray, long[] lArray2, Object object, dT<?> dT2) {
        if (object instanceof dr) {
            dr dr2 = (dr)object;
            int n3 = this.cP() - dr2.cP() - 1;
            dr2.az(n3);
        }
        this.a(lArray, lArray2, object, dT2);
    }

    private boolean a(int n2, long[] lArray, long[] lArray2, long[] lArray3) {
        if (n2 == 0) {
            return true;
        }
        long l2 = dr.bn(this.cP() - n2);
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            long l3 = lArray[i2] & l2;
            if (l3 <= lArray3[i2] && l3 >= (lArray2[i2] & l2)) continue;
            return false;
        }
        return true;
    }

    private static long bn(int n2) {
        return n2 == 64 ? 0L : -1L << n2;
    }

    <T> boolean a(ds ds2, t<T> t2, long[] lArray, long[] lArray2) {
        Object object = ds2.ag();
        if (object instanceof dr) {
            dr dr2 = (dr)object;
            if (!this.a(dr2.bL(), ds2.af(), lArray, lArray2)) {
                return false;
            }
            t2.h(ds2.af());
            t2.i(dr2);
            return true;
        }
        if (N.d(ds2.af(), lArray, lArray2)) {
            t2.h(ds2.af());
            t2.h(object);
            return true;
        }
        return false;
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

    int bL() {
        return this.cO() - 1;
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

    int cP() {
        return this.hB;
    }

    private dZ b(dT<?> dT2) {
        return this.a(null, true, null, dT2);
    }

    public final ds a(long[] lArray, dT<?> dT2) {
        dZ dZ2 = this.et();
        if (dZ2.el()) {
            ds ds2 = dZ2.a(lArray, null, -1, this);
            if (ds2.af() == null && ds2.ag() instanceof dZ) {
                dZ dZ3 = (dZ)ds2.ag();
                this.mC = dZ.a(this, null, dZ2, dZ3, dT2);
                ds2.c(null);
            }
            return ds2;
        }
        Object object = dZ2;
        while (object instanceof dZ && !((dZ)object).el()) {
            object = ((dZ)object).a(lArray, this);
        }
        return (ds)object;
    }

    public ds a(long[] lArray, long[] lArray2, dU dU2, dT<?> dT2) {
        dZ dZ2 = this.et();
        if (dZ2.el()) {
            return dZ2.b(lArray, lArray2, this, dU2);
        }
        ds ds2 = dZ2.a(lArray, lArray2, this, dU2);
        if (dZ2.ee() == 0) {
            this.mC = dZ2.eR();
            dT2.eH().e(dZ2);
        }
        return ds2;
    }

    public ds y(long[] lArray) {
        dZ dZ2;
        for (dZ2 = this.et(); dZ2 != null && !dZ2.el(); dZ2 = dZ2.ab(lArray)) {
        }
        if (dZ2 == null) {
            return null;
        }
        return dZ2.ac(lArray);
    }

    public dZ a(dZ dZ2, boolean bl2, dZ dZ3, dT<?> dT2) {
        return dZ.b(this, dZ2, bl2, dZ3, dT2);
    }

    public dZ et() {
        return this.mC;
    }

    public void a(dZ dZ2) {
        this.mC = dZ2;
    }

    public String u() {
        K k2 = new K();
        if (this.mC != null) {
            this.mC.a(k2, "");
        }
        return k2.toString();
    }

    public dV eu() {
        return new dV().b(this.et());
    }

    public dt ev() {
        dt dt2 = new dt();
        if (this.mC != null) {
            this.mC.a(dt2);
        }
        return dt2;
    }

    public int dH() {
        return this.kP;
    }

    public int dI() {
        return this.kQ;
    }

    Object a(long[] lArray, long[] lArray2, Object object, dT<?> dT2) {
        ds ds2 = this.a(lArray, dT2);
        if (ds2.af() == null) {
            ds2.a(lArray, lArray2, object);
            return null;
        }
        return this.a(ds2, lArray2, object, dT2);
    }

    private Object a(ds ds2, long[] lArray, Object object, dT<?> dT2) {
        Object object2 = ds2.ag();
        if (object2 instanceof dr) {
            dr dr2 = (dr)object2;
            if (dr2.bL() > 0) {
                long l2 = this.ax(dr2.bM());
                return this.a(ds2, lArray, object, l2, dT2);
            }
            return object2;
        }
        if (this.bM() > 0) {
            return this.a(ds2, lArray, object, -1L, dT2);
        }
        ds2.a(ds2.ae(), lArray, object);
        return object2;
    }

    private Object a(ds ds2, long[] lArray, Object object, long l2, dT<?> dT2) {
        if (l2 == 0L) {
            return ds2.ag();
        }
        long[] lArray2 = ds2.af();
        Object object2 = ds2.ag();
        int n2 = dr.b(lArray, lArray2, l2);
        if (n2 == 0) {
            if (!(object2 instanceof dr)) {
                ds2.a(ds2.ae(), lArray, object);
            }
            return object2;
        }
        dr dr2 = this.a(lArray, object, lArray2, object2, n2, dT2);
        ds2.a(ds2.ae(), dT2.dg().m(lArray2), dr2);
        return null;
    }

    private void g(long[] lArray, long[] lArray2, Object object) {
        ds ds2 = this.y(lArray);
        ds2.a(lArray, lArray2, object);
    }

    private Object b(long[] lArray, long[] lArray2, dU dU2, dT<?> dT2) {
        ds ds2 = this.a(lArray, lArray2, dU2, dT2);
        return ds2 == null ? null : ds2.ag();
    }

    public du a(ds ds2, long[] lArray, dU dU2) {
        if (this.a(ds2, lArray)) {
            if (ds2.ag() instanceof dr) {
                return du.mE;
            }
            if (dU2 != null) {
                int n2 = dr.b(lArray, dU2.mg, -1L);
                if (n2 <= this.bM()) {
                    ds2.a(ds2.ae(), dU2.mg, ds2.ag());
                    return du.mE;
                }
                dU2.mh = n2;
            }
            return du.mD;
        }
        return du.mF;
    }

    private ds ad(long[] lArray, long[] lArray2) {
        ds ds2 = this.y(lArray);
        if (ds2 == null) {
            return null;
        }
        if (lArray2 != null && !this.a(ds2, lArray2)) {
            return null;
        }
        return ds2;
    }

    private boolean a(ds ds2, long[] lArray) {
        if (ds2.ag() instanceof dr) {
            dr dr2 = (dr)ds2.ag();
            if (dr2.bL() > 0) {
                long l2 = this.ax(dr2.bM());
                return dr.c(ds2.af(), lArray, l2);
            }
            return true;
        }
        return dr.x(ds2.af(), lArray);
    }

    private static boolean c(long[] lArray, long[] lArray2, long l2) {
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            if (((lArray[i2] ^ lArray2[i2]) & l2) == 0L) continue;
            return false;
        }
        return true;
    }

    private static boolean x(long[] lArray, long[] lArray2) {
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            if ((lArray[i2] ^ lArray2[i2]) == 0L) continue;
            return false;
        }
        return true;
    }

    void a(D d2, List<ds> list) {
        dV dV2 = this.eu();
        while (dV2.dX()) {
            list.add(dV2.eI());
        }
        dt dt2 = this.ev();
        d2.dG += dt2.kU;
        d2.dI += dt2.kV;
        d2.dH += dt2.kX;
    }
}

