/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.dT;
import com.sheldera.practicebot.x.dU;
import com.sheldera.practicebot.x.dq;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.ds;
import com.sheldera.practicebot.x.dt;
import com.sheldera.practicebot.x.du;
import com.sheldera.practicebot.x.ea;
import java.util.Arrays;

public class dZ {
    private static final int nY = 4;
    private dZ nZ;
    private long[][] oa;
    private ds[] ob;
    private int iF;
    private boolean mu;
    private dZ[] oc;
    private dZ od;
    private dZ oe;
    private final dT<?> of;
    @Deprecated
    private static final int og = -1000;

    dZ(dr dr2, dZ dZ2, boolean bl2, dZ dZ3, dT<?> dT2) {
        this.of = dT2;
        this.a(dr2, dZ2, bl2, dZ3);
    }

    void a(dr dr2, dZ dZ2, boolean bl2, dZ dZ3) {
        this.oe = null;
        this.od = null;
        this.nZ = dZ2;
        if (bl2) {
            this.iF = 0;
            int n2 = dr2.dH() <= 8 ? 2 : 4;
            this.oa = this.of.eH().n1(n2);
            this.ob = this.of.eH().n0(n2);
            this.oc = null;
            ++dr.kS;
        } else {
            this.iF = -1;
            this.oa = this.of.eH().n1(dr2.dI());
            this.ob = null;
            this.oc = this.of.eH().o0(dr2.dI() + 1);
            ++dr.kT;
        }
        this.mu = bl2;
        if (bl2 && dZ3 != null) {
            this.oe = dZ3.oe;
            this.od = dZ3;
            dZ3.oe = this;
            if (this.oe != null) {
                this.oe.od = this;
            }
        } else {
            this.oe = null;
            this.od = null;
        }
    }

    public static dZ b(dr dr2, dZ dZ2, boolean bl2, dZ dZ3, dT<?> dT2) {
        return dT2.eH().a(dr2, dZ2, bl2, dZ3, dT2);
    }

    public static dZ a(dr dr2, dZ dZ2, dZ dZ3, dZ dZ4, dT<?> dT2) {
        dZ dZ5 = dZ.b(dr2, dZ2, false, null, dT2);
        ++dZ5.iF;
        dZ5.oc[0] = dZ3;
        ++dZ5.iF;
        dZ5.oc[1] = dZ4;
        dZ5.oa[0] = dZ4.eK();
        dZ3.f(dZ5);
        dZ4.f(dZ5);
        return dZ5;
    }

    private int dI() {
        return this.oa.length;
    }

    private int e1(int n2) {
        return n2 >> 1;
    }

    private int f0(int n2) {
        return n2 >> 1;
    }

    public dZ ab(long[] lArray) {
        int n2 = this.ad(lArray);
        n2 = n2 >= 0 ? ++n2 : -(n2 + 1);
        return this.oc[n2];
    }

    public ds a(long[] lArray, long[] lArray2, dr dr2, dU dU2) {
        ds ds2;
        int n2 = this.ad(lArray);
        n2 = n2 >= 0 ? ++n2 : -(n2 + 1);
        dZ dZ2 = this.oc[n2];
        if (dZ2.el()) {
            ds2 = dZ2.b(lArray, lArray2, dr2, dU2);
            this.b(n2, dr2);
        } else {
            ds2 = dZ2.a(lArray, lArray2, dr2, dU2);
            this.g1(n2);
        }
        return ds2;
    }

    public Object a(long[] lArray, dr dr2) {
        int n2 = this.ad(lArray);
        n2 = n2 >= 0 ? ++n2 : -(n2 + 1);
        dZ dZ2 = this.r0(n2);
        if (dZ2.el()) {
            ds ds2 = dZ2.a(lArray, this, n2, dr2);
            if (ds2.af() == null && ds2.ag() instanceof dZ) {
                dZ dZ3 = (dZ)ds2.ag();
                this.a(dZ3, dZ3.eK(), n2, dr2);
                ds2.a(lArray, null, null);
                return ds2;
            }
            return ds2;
        }
        return dZ2;
    }

    public ds ac(long[] lArray) {
        int n2 = this.ad(lArray);
        if (n2 >= 0) {
            return this.ob[n2];
        }
        return null;
    }

    private int ad(long[] lArray) {
        return dq.a(this.oa, 0, this.iF, lArray);
    }

    private void a(int n2, long[] lArray, ds ds2, dr dr2) {
        this.a(n2, dr2);
        this.oa[n2] = lArray;
        this.ob[n2] = ds2;
        ++this.iF;
        dr2.bI();
    }

    private void a(int n2, dr dr2) {
        this.b(dr2);
        if (n2 < this.iF) {
            System.arraycopy(this.oa, n2, this.oa, n2 + 1, this.iF - n2);
            System.arraycopy(this.ob, n2, this.ob, n2 + 1, this.iF - n2);
        }
    }

    private void b(dr dr2) {
        if (this.iF + 1 > this.oa.length) {
            int n2 = this.oa.length * 2 > dr2.dH() ? dr2.dH() : this.oa.length * 2;
            this.oa = this.of.eH().a(this.oa, n2);
            this.ob = this.of.eH().a(this.ob, n2);
        }
    }

    private void f1(int n2) {
        if (n2 > this.oa.length) {
            this.oa = this.of.eH().a(this.oa, n2);
            this.ob = this.of.eH().a(this.ob, n2);
        }
    }

    public final ds a(long[] lArray, dZ dZ2, int n2, dr dr2) {
        dZ dZ3;
        if (!this.mu) {
            throw new IllegalStateException("Tree inconsistency.");
        }
        int n3 = this.ad(lArray);
        if (n3 >= 0) {
            return this.ob[n3];
        }
        ds ds2 = new ds(lArray, null, null);
        if (this.iF < dr2.dH()) {
            n3 = -(n3 + 1);
            this.b(dr2);
            if (n3 < this.iF) {
                System.arraycopy(this.oa, n3, this.oa, n3 + 1, this.iF - n3);
                System.arraycopy(this.ob, n3, this.ob, n3 + 1, this.iF - n3);
            }
            this.oa[n3] = lArray;
            this.ob[n3] = ds2;
            ++this.iF;
            dr2.bI();
            return ds2;
        }
        boolean bl2 = false;
        boolean bl3 = false;
        if (dZ2 == null) {
            dZ3 = dr2.a(null, true, this, this.of);
            bl2 = true;
        } else {
            dZ dZ4 = dZ2.q1(n2);
            if (dZ4 != null && dZ4.iF < dr2.dH() - 1) {
                dZ3 = dZ4;
                bl3 = false;
            } else {
                dZ dZ5 = dZ2.q0(n2);
                if (dZ5 != null && dZ5.iF < dr2.dH() - 1) {
                    dZ3 = dZ5;
                    bl3 = true;
                } else {
                    dZ3 = dr2.a(dZ2, true, this, this.of);
                    bl2 = true;
                }
            }
        }
        this.f1(dr2.dH());
        dZ3.f1(dr2.dH());
        int n4 = this.iF + dZ3.iF >> 1;
        int n5 = this.iF - n4;
        if (bl2) {
            System.arraycopy(this.oa, n4, dZ3.oa, 0, n5);
            System.arraycopy(this.ob, n4, dZ3.ob, 0, n5);
        } else if (bl3) {
            System.arraycopy(this.oa, 0, dZ3.oa, dZ3.iF, n5);
            System.arraycopy(this.ob, 0, dZ3.ob, dZ3.iF, n5);
            System.arraycopy(this.oa, n5, this.oa, 0, this.iF - n5);
            System.arraycopy(this.ob, n5, this.ob, 0, this.iF - n5);
        } else {
            System.arraycopy(dZ3.oa, 0, dZ3.oa, n5, dZ3.iF);
            System.arraycopy(dZ3.ob, 0, dZ3.ob, n5, dZ3.iF);
            System.arraycopy(this.oa, n4, dZ3.oa, 0, n5);
            System.arraycopy(this.ob, n4, dZ3.ob, 0, n5);
        }
        n3 = -(n3 + 1);
        int n6 = dZ3.iF;
        this.iF = (short)n4;
        dZ3.iF = (short)(n5 + dZ3.iF);
        if (bl2 || !bl3) {
            if (dq.aa(lArray, dZ3.oa[0])) {
                this.a(n3, lArray, ds2, dr2);
            } else {
                dZ3.a(n3 - n4, lArray, ds2, dr2);
            }
        } else if (dq.aa(lArray, this.oa[0])) {
            dZ3.a(n3 + n6, lArray, ds2, dr2);
        } else {
            this.a(n3 - n5, lArray, ds2, dr2);
        }
        if (bl2) {
            ds2.c(dZ3);
            return ds2;
        }
        if (bl3) {
            dZ2.o(this.eK(), n2 - 1);
        } else {
            dZ2.o(dZ3.eK(), n2 - 1 + 1);
        }
        return ds2;
    }

    private void o(long[] lArray, int n2) {
        if (n2 < 0 || this.oa[n2] == lArray) {
            return;
        }
        this.oa[n2] = lArray;
    }

    private void a(dZ dZ2, long[] lArray, int n2, dr dr2) {
        if (this.mu) {
            throw new IllegalStateException("Tree inconsistency");
        }
        if (this.iF < this.dI()) {
            int n3;
            if (n2 == -1000) {
                n3 = this.ad(lArray);
                n2 = -(n3 + 1);
            }
            if (n2 > 0) {
                System.arraycopy(this.oa, n2, this.oa, n2 + 1, this.iF - n2);
                System.arraycopy(this.oc, n2 + 1, this.oc, n2 + 2, this.iF - n2);
                this.oa[n2] = lArray;
                this.oc[n2 + 1] = dZ2;
                dZ2.f(this);
                ++this.iF;
            } else {
                if (this.iF < 0) {
                    n3 = 0;
                } else {
                    System.arraycopy(this.oa, 0, this.oa, 1, this.iF);
                    long[] lArray2 = this.oc[0].eK();
                    if (dq.aa(lArray2, lArray)) {
                        n3 = 1;
                        this.oa[0] = lArray;
                    } else {
                        n3 = 0;
                        this.oa[0] = lArray2;
                    }
                    System.arraycopy(this.oc, n3, this.oc, n3 + 1, this.iF - n3 + 1);
                }
                this.oc[n3] = dZ2;
                dZ2.f(this);
                ++this.iF;
            }
        } else {
            dZ dZ3;
            dZ dZ4 = dr2.a(this.nZ, false, null, this.of);
            int n4 = this.f0(this.oa.length);
            System.arraycopy(this.oa, n4 + 1, dZ4.oa, 0, this.iF - n4 - 1);
            System.arraycopy(this.oc, n4 + 1, dZ4.oc, 0, this.iF - n4);
            dZ4.iF = (short)(this.iF - n4 - 1);
            dZ4.ej();
            if (this.nZ == null) {
                dZ3 = dr2.a(null, false, null, this.of);
                dZ3.oc[0] = this;
                dZ3.iF = 0;
                this.f(dZ3);
                dr2.a(dZ3);
            }
            this.nZ.a(dZ4, this.oa[n4], -1000, dr2);
            this.iF = (short)n4;
            long[] lArray3 = dZ4.eK();
            dZ3 = dq.aa(lArray, lArray3) ? this : dZ4;
            dZ3.a(dZ2, lArray, -1000, dr2);
        }
    }

    private long[] eK() {
        if (this.mu) {
            return this.oa[0];
        }
        return this.r0(0).eK();
    }

    public void e(String string) {
        if (this.mu) {
            System.out.println(string + "Leaf page: nK=" + this.iF + " keys=" + Arrays.toString((Object[])this.oa));
            System.out.println(string + "                         " + Arrays.toString(this.ob));
        } else {
            System.out.println(string + "Inner page: nK=" + this.iF + " keys=" + Arrays.toString((Object[])this.oa));
            System.out.print(string + "[");
            for (int i2 = 0; i2 <= this.iF; ++i2) {
                if (this.oc[i2] == null) continue;
                System.out.print(string + "i=" + i2 + ": ");
                this.oc[i2].e(string + "  ");
            }
            System.out.println(']');
        }
    }

    public void a(K k2, String string) {
        if (this.mu) {
            k2.c(string + "Leaf page: nK=" + this.iF + " keys=" + Arrays.toString((Object[])this.oa));
            k2.c(string + "                         " + Arrays.toString(this.ob));
        } else {
            k2.c(string + "Inner page: nK=" + this.iF + " keys=" + Arrays.toString((Object[])this.oa));
            k2.b(string + "[");
            for (int i2 = 0; i2 <= this.iF; ++i2) {
                if (this.oc[i2] == null) continue;
                k2.b(string + "i=" + i2 + ": ");
                this.oc[i2].a(k2, string + "  ");
            }
            k2.c("]");
        }
    }

    public void ed() {
        System.out.println("PrintLocal() for " + this);
        if (this.mu) {
            System.out.println("Leaf page: nK=" + this.iF + " oids=" + Arrays.toString((Object[])this.oa));
            System.out.println("                         " + Arrays.toString(this.ob));
        } else {
            System.out.println("Inner page: nK=" + this.iF + " oids=" + Arrays.toString((Object[])this.oa));
            System.out.println("                      " + Arrays.toString(this.oc));
        }
    }

    public int ee() {
        return this.iF;
    }

    public ds b(long[] lArray, long[] lArray2, dr dr2, dU dU2) {
        int n2 = this.ad(lArray);
        if (n2 < 0) {
            return null;
        }
        ds ds2 = this.ob[n2];
        du du2 = dr2.a(ds2, lArray2, dU2);
        switch (ea.oh[du2.ordinal()]) {
            case 1: {
                System.arraycopy(this.oa, n2 + 1, this.oa, n2, this.iF - n2 - 1);
                System.arraycopy(this.ob, n2 + 1, this.ob, n2, this.iF - n2 - 1);
                --this.iF;
                dr2.bH();
                return ds2;
            }
            case 2: {
                return ds2;
            }
            case 3: {
                return null;
            }
        }
        throw new IllegalArgumentException();
    }

    private void b(int n2, dr dr2) {
        dZ dZ2;
        dZ dZ3 = this.r0(n2);
        if (dZ3.iF == 0) {
            --dr.kS;
            this.g0(n2);
        } else if (dZ3.iF < this.e1(dr2.dH()) && dZ3.iF % 8 == 0 && (dZ2 = this.q0(n2)) != null && dZ3.iF + dZ2.iF < dr2.dH()) {
            System.arraycopy(dZ3.oa, 0, dZ2.oa, dZ2.iF, dZ3.iF);
            System.arraycopy(dZ3.ob, 0, dZ2.ob, dZ2.iF, dZ3.iF);
            dZ2.iF += dZ3.iF;
            --dr.kS;
            this.g0(n2);
        }
    }

    private void g0(int n2) {
        dZ dZ2 = this.r0(n2);
        this.of.eH().e(dZ2);
        if (this.iF > 0) {
            this.i0(n2);
            --this.iF;
        }
    }

    private void g1(int n2) {
        dZ dZ2 = this.r0(n2);
        if (dZ2.iF < this.dI() >> 1) {
            if (dZ2.iF >= 0) {
                dZ dZ3 = this.p1(n2);
                if (dZ3 != null && !dZ3.mu) {
                    if (dZ2.iF % 2 == 0 && dZ3.iF + dZ2.iF < this.dI()) {
                        System.arraycopy(dZ2.oa, 0, dZ3.oa, dZ3.iF + 1, dZ2.iF);
                        System.arraycopy(dZ2.oc, 0, dZ3.oc, dZ3.iF + 1, dZ2.iF + 1);
                        dZ3.oa[dZ3.iF] = this.oa[n2 - 1];
                        dZ3.iF += dZ2.iF + 1;
                        dZ3.ej();
                        this.g0(n2);
                    }
                    return;
                }
                if (dZ2.iF == 0) {
                    dZ dZ4 = dZ2.r0(0);
                    this.a(dZ4, n2);
                    --dr.kT;
                    this.of.eH().e(dZ2);
                }
            } else {
                if (dZ2.nZ != null) {
                    --dr.kT;
                    return;
                }
                dZ2.oc[0] = null;
                --dZ2.iF;
            }
        }
    }

    private void h0(int n2) {
        System.arraycopy(this.oa, n2 + 1, this.oa, n2, this.iF - n2 - 1);
    }

    private void h1(int n2) {
        System.arraycopy(this.oc, n2 + 1, this.oc, n2, this.iF - n2);
        this.oc[this.iF] = null;
    }

    private void i0(int n2) {
        if (n2 > 0) {
            this.h0(n2 - 1);
        } else {
            this.h0(0);
        }
        this.h1(n2);
    }

    private void a(dZ dZ2, int n2) {
        this.oc[n2] = dZ2;
        if (n2 > 0) {
            this.oa[n2 - 1] = dZ2.eK();
        }
        dZ2.f(this);
    }

    void f(dZ dZ2) {
        this.nZ = dZ2;
    }

    final long[][] eL() {
        return this.oa;
    }

    final ds[] eM() {
        return this.ob;
    }

    private void i1(int n2) {
        this.iF = (short)n2;
    }

    private dZ p1(int n2) {
        if (n2 > 0) {
            dZ dZ2 = this.r0(n2 - 1);
            if (dZ2.mu) {
                return null;
            }
            return dZ2;
        }
        return null;
    }

    private dZ q0(int n2) {
        if (n2 > 0) {
            dZ dZ2 = this.r0(n2 - 1);
            return dZ2.eO();
        }
        return null;
    }

    private dZ q1(int n2) {
        if (n2 < this.ee()) {
            return this.r0(n2 + 1).eN();
        }
        return null;
    }

    private dZ eN() {
        if (this.mu) {
            return this;
        }
        return this.r0(0).eN();
    }

    private dZ eO() {
        if (this.mu) {
            return this;
        }
        return this.r0(this.ee()).eO();
    }

    dZ r0(int n2) {
        return this.oc[n2];
    }

    private void ej() {
        for (int i2 = 0; i2 <= this.ee(); ++i2) {
            if (this.oc[i2] == null) continue;
            this.oc[i2].f(this);
        }
    }

    public final void eP() {
        int n2;
        if (!this.mu) {
            for (n2 = 0; n2 < this.ee() + 1; ++n2) {
                dZ dZ2 = this.r0(n2);
                dZ2.eP();
                this.of.eH().e(dZ2);
            }
        }
        if (this.oc != null) {
            for (n2 = 0; n2 < this.oc.length; ++n2) {
                this.oc[n2] = null;
            }
        }
        this.i1(-1);
    }

    public boolean el() {
        return this.mu;
    }

    public void a(dt dt2) {
        if (this.el()) {
            ++dt2.kV;
            dt2.kZ += this.iF;
            dt2.kX += this.oa.length;
            if (this.iF < 1 && this.nZ != null && this.nZ.nZ != null) {
                throw new IllegalStateException();
            }
        } else {
            ++dt2.kU;
            dt2.kY += this.iF + 1;
            dt2.kW += this.oa.length + 1;
            if (this.iF < 1 && this.nZ != null) {
                throw new IllegalStateException();
            }
            for (int i2 = 0; i2 < this.ee() + 1; ++i2) {
                this.r0(i2).a(dt2);
            }
        }
    }

    public ds eQ() {
        return this.ob[0];
    }

    public dZ eR() {
        return this.oc[0];
    }

    dZ[] eS() {
        return this.oc;
    }

    void ep() {
        this.oa = null;
        this.ob = null;
        this.oc = null;
        this.oe = null;
        this.od = null;
        this.nZ = null;
    }

    dZ eT() {
        return this.oe;
    }

    void er() {
        if (this.od != null) {
            this.od.oe = this.oe;
        }
        if (this.oe != null) {
            this.oe.od = this.od;
        }
    }
}

