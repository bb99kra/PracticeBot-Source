/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.N;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.cG;
import com.sheldera.practicebot.x.cH;
import com.sheldera.practicebot.x.cI;
import com.sheldera.practicebot.x.dh;
import com.sheldera.practicebot.x.di;
import com.sheldera.practicebot.x.dj;
import com.sheldera.practicebot.x.dn;
import com.sheldera.practicebot.x.t;
import java.util.List;
import java.util.function.BiFunction;

public class cF {
    private byte kP;
    private byte kQ;
    private int eJ = 0;
    private byte hB = 0;
    private byte hC = 0;
    private dn kR;
    private static int eP = 0;
    private static int eQ = 0;
    public static int kS = 0;
    public static int kT = 0;

    cF() {
    }

    private void a(int n2, int n3, int n4, dh<?> dh2) {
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
        this.kR = this.d(dh2);
    }

    public static cF b(int n2, int n3, int n4, dh<?> dh2) {
        cF cF2 = dh2.de().get();
        cF2.a(n3, n4, n2, dh2);
        return cF2;
    }

    private void a(dh<?> dh2) {
        this.eJ = 0;
        this.dE().ek();
        dh2.dU().f(this.kR);
        this.kR = null;
        dh2.de().p(this);
    }

    Object a(long[] lArray, Object object, dh<?> dh2) {
        long l2 = aq.a(lArray, this.bM());
        Object object2 = this.b(l2, lArray, object, dh2);
        if (object2 == null) {
            dh2.cw();
        }
        return object2;
    }

    Object a(long[] lArray, boolean bl2, cF cF2, di di2, dh<?> dh2) {
        long l2 = aq.a(lArray, this.bM());
        if (bl2) {
            cG cG2 = this.h(l2, lArray);
            return cG2 != null ? cG2.ag() : null;
        }
        Object object = this.b(l2, lArray, di2, dh2);
        if (object != null && !(object instanceof cF)) {
            dh2.cx();
            if (this.bG() == 1) {
                this.a(lArray, cF2, dh2);
            }
        }
        return object;
    }

    private long ax(int n2) {
        return -1L << n2 + 1;
    }

    public cF a(long[] lArray, Object object, long[] lArray2, Object object2, int n2, dh<?> dh2) {
        int n3 = this.bM() - n2;
        int n4 = n2 - 1;
        cF cF2 = cF.b(lArray.length, n3, n4, dh2);
        long l2 = aq.a(lArray, n4);
        long l3 = aq.a(lArray2, n4);
        cG cG2 = cF2.a(l2, lArray, object, dh2);
        cG cG3 = cF2.a(l3, lArray2, object2, dh2);
        if (l2 < l3) {
            cF2.kR.a(cG2, cG3);
        } else {
            cF2.kR.a(cG3, cG2);
        }
        cF2.eJ = 2;
        return cF2;
    }

    private cG a(long l2, long[] lArray, Object object, dh<?> dh2) {
        Object object2;
        if (object instanceof cF) {
            object2 = (cF)object;
            int n2 = this.cP() - ((cF)object2).cP() - 1;
            ((cF)object2).az(n2);
        }
        object2 = dh2.dU().eb();
        ((cG)object2).b(l2, lArray, object);
        return object2;
    }

    private static int b(long[] lArray, long[] lArray2, long l2) {
        long l3 = 0L;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            l3 |= lArray[i2] ^ lArray2[i2];
        }
        return 64 - Long.numberOfLeadingZeros(l3 & l2);
    }

    public static int w(long[] lArray, long[] lArray2) {
        long l2 = 0L;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            l2 |= lArray[i2] ^ lArray2[i2];
        }
        return 64 - Long.numberOfLeadingZeros(l2);
    }

    private void a(long[] lArray, cF cF2, dh<?> dh2) {
        if (cF2 == null || this.bG() > 2) {
            return;
        }
        cG cG2 = this.kR.em();
        long l2 = aq.a(lArray, cF2.bM());
        if (cG2.ag() instanceof cF) {
            long[] lArray2 = cG2.af();
            cF cF3 = (cF)cG2.ag();
            int n2 = this.bL() + 1 + cF3.bL();
            cF3.az(n2);
            cF2.f(l2, lArray2, cF3);
        } else {
            cF2.f(l2, cG2.af(), cG2.ag());
        }
        this.a(dh2);
    }

    private boolean a(int n2, long[] lArray, long[] lArray2, long[] lArray3) {
        if (n2 == 0) {
            return true;
        }
        long l2 = cF.bn(this.cP() - n2);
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

    <T> boolean a(cG cG2, t<T> t2, long[] lArray, long[] lArray2) {
        Object object = cG2.ag();
        if (object instanceof cF) {
            cF cF2 = (cF)object;
            if (!this.a(cF2.bL(), cG2.af(), lArray, lArray2)) {
                return false;
            }
            t2.h(cG2.af());
            t2.i(cF2);
            return true;
        }
        if (N.d(cG2.af(), lArray, lArray2)) {
            t2.h(cG2.af());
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

    public void b(dh<?> dh2) {
        --this.eJ;
        dh2.cx();
    }

    public void bI() {
        ++this.eJ;
    }

    public static void c(dh<?> dh2) {
        dh2.cw();
    }

    public int bL() {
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

    private dn d(dh<?> dh2) {
        return this.a(null, true, null, dh2);
    }

    public final cG a(long l2, dh<?> dh2) {
        dn dn2 = this.dE();
        if (dn2.el()) {
            cG cG2 = dn2.a(l2, null, -1, this);
            if (cG2.af() == null && cG2.ag() instanceof dn) {
                dn dn3 = (dn)cG2.ag();
                this.kR = dn.a(this, null, dn2, dn3, dh2);
                cG2.c(null);
            }
            return cG2;
        }
        Object object = dn2;
        while (object instanceof dn && !((dn)object).el()) {
            object = ((dn)object).a(l2, this);
        }
        return (cG)object;
    }

    public final void a(dn dn2) {
        this.kR = dn2;
    }

    public cG a(long l2, long[] lArray, di di2, dh<?> dh2) {
        dn dn2 = this.dE();
        if (dn2.el()) {
            return dn2.b(l2, lArray, this, di2);
        }
        cG cG2 = dn2.a(l2, lArray, this, di2);
        if (dn2.ee() == 0) {
            this.kR = dn2.en();
            this.kR.g(null);
            dh2.dU().f(dn2);
        }
        return cG2;
    }

    public <T> Object a(long l2, long[] lArray, dh<?> dh2, boolean bl2, BiFunction<long[], ? super T, ? extends T> biFunction) {
        dn dn2 = this.dE();
        int n2 = -1;
        while (!dn2.el()) {
            n2 = dn2.q(l2);
            dn2 = dn2.eo()[n2];
        }
        Object object = dn2.a(l2, lArray, n2, this, bl2, biFunction);
        dn dn3 = this.dE();
        if (!dn3.el() && dn3.ee() == 0) {
            this.kR = dn3.en();
            this.kR.g(null);
            dh2.dU().f(dn3);
        }
        return object;
    }

    public cG m(long l2) {
        dn dn2;
        for (dn2 = this.dE(); dn2 != null && !dn2.el(); dn2 = dn2.o(l2)) {
        }
        if (dn2 == null) {
            return null;
        }
        return dn2.p(l2);
    }

    public dn a(dn dn2, boolean bl2, dn dn3, dh<?> dh2) {
        return dn.b(this, dn2, bl2, dn3, dh2);
    }

    public dn dE() {
        return this.kR;
    }

    public void b(dn dn2) {
        this.kR = dn2;
    }

    public String u() {
        K k2 = new K();
        if (this.kR != null) {
            this.kR.a(k2, "");
        }
        return k2.toString();
    }

    public dj dF() {
        return new dj().c(this.dE());
    }

    public cH dG() {
        cH cH2 = new cH();
        if (this.kR != null) {
            this.kR.a(cH2);
        }
        return cH2;
    }

    public int dH() {
        return this.kP;
    }

    public int dI() {
        return this.kQ;
    }

    Object b(long l2, long[] lArray, Object object, dh<?> dh2) {
        cG cG2 = this.a(l2, dh2);
        if (cG2.af() == null) {
            cG2.b(l2, lArray, object);
            return null;
        }
        return this.a(cG2, lArray, object, dh2);
    }

    private Object a(cG cG2, long[] lArray, Object object, dh<?> dh2) {
        Object object2 = cG2.ag();
        if (object2 instanceof cF) {
            cF cF2 = (cF)object2;
            if (cF2.bL() > 0) {
                long l2 = this.ax(cF2.bM());
                return this.a(cG2, lArray, object, l2, dh2);
            }
            return object2;
        }
        if (this.bM() > 0) {
            return this.a(cG2, lArray, object, -1L, dh2);
        }
        cG2.b(cG2.an(), lArray, object);
        return object2;
    }

    private Object a(cG cG2, long[] lArray, Object object, long l2, dh<?> dh2) {
        if (l2 == 0L) {
            return cG2.ag();
        }
        long[] lArray2 = cG2.af();
        Object object2 = cG2.ag();
        int n2 = cF.b(lArray, lArray2, l2);
        if (n2 == 0) {
            if (!(object2 instanceof cF)) {
                cG2.b(cG2.an(), lArray, object);
            }
            return object2;
        }
        cF cF2 = this.a(lArray, object, lArray2, object2, n2, dh2);
        cG2.b(cG2.an(), dh2.dg().m(lArray2), cF2);
        return null;
    }

    private void f(long l2, long[] lArray, Object object) {
        cG cG2 = this.m(l2);
        cG2.b(l2, lArray, object);
    }

    Object a(long l2, long[] lArray, cF cF2, dh<?> dh2) {
        Object object = this.b(l2, lArray, null, dh2);
        if (object != null && !(object instanceof cF)) {
            dh2.cx();
            if (this.bG() == 1) {
                this.a(lArray, cF2, dh2);
            }
        }
        return object;
    }

    <T> Object a(long l2, long[] lArray, cF cF2, dh<?> dh2, boolean bl2, BiFunction<long[], ? super T, ? extends T> biFunction) {
        Object object = this.a(l2, lArray, dh2, bl2, biFunction);
        if (this.bG() == 1) {
            this.a(lArray, cF2, dh2);
        }
        return object;
    }

    private Object b(long l2, long[] lArray, di di2, dh<?> dh2) {
        cG cG2 = this.a(l2, lArray, di2, dh2);
        return cG2 == null ? null : cG2.ag();
    }

    public cI a(cG cG2, long[] lArray, di di2) {
        if (this.a(cG2, lArray)) {
            if (cG2.ag() instanceof cF) {
                return cI.lb;
            }
            if (di2 != null) {
                int n2 = cF.b(lArray, di2.mg, -1L);
                if (n2 <= this.bM()) {
                    cG2.b(cG2.an(), di2.mg, cG2.ag());
                    return cI.lb;
                }
                di2.mh = n2;
            }
            return cI.la;
        }
        return cI.lc;
    }

    cG h(long l2, long[] lArray) {
        cG cG2 = this.m(l2);
        if (cG2 == null) {
            return null;
        }
        if (lArray != null && !this.a(cG2, lArray)) {
            return null;
        }
        return cG2;
    }

    public boolean a(cG cG2, long[] lArray) {
        if (cG2.ag() instanceof cF) {
            cF cF2 = (cF)cG2.ag();
            if (cF2.bL() > 0) {
                long l2 = this.ax(cF2.bM());
                return cF.c(cG2.af(), lArray, l2);
            }
            return true;
        }
        return cF.x(cG2.af(), lArray);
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

    void a(D d2, List<cG> list) {
        dj dj2 = this.dF();
        while (dj2.dX()) {
            list.add(dj2.dY());
        }
        cH cH2 = this.dG();
        d2.dG += cH2.kU;
        d2.dI += cH2.kV;
        d2.dH += cH2.kX;
    }
}

