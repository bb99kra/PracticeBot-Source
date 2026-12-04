/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.E;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.eb;
import com.sheldera.practicebot.x.es;
import com.sheldera.practicebot.x.et;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.wH;
import com.sheldera.practicebot.x.wJ;
import com.sheldera.practicebot.x.wK;
import com.sheldera.practicebot.x.wO;

class ec<T> {
    private static final int oi = 32;
    static final int oj = 0;
    static final int ok = 1;
    private ec<T>[] ol;
    private T[] eI;
    private int om = 0;
    private int on = 0;
    long[] eK = null;
    private byte oo = 0;
    private byte eM = 0;
    private byte eN = 0;
    private wH<et<T>> oq = null;

    private static final boolean p(int n2, int n3) {
        return n2 > 500 || n3 > 50;
    }

    static final int r1(int n2) {
        return n2;
    }

    static final int s0(int n2) {
        return n2;
    }

    protected ec(ec<T> ec2, int n2) {
        int n3;
        if (ec2.ol != null) {
            n3 = ec2.ol.length;
            this.ol = E.a(ec.class, n3);
            System.arraycopy(ec2.ol, 0, this.ol, 0, n3);
        }
        if (ec2.eI != null) {
            this.eI = (Object[])ec2.eI.clone();
        }
        if (ec2.eK != null) {
            this.eK = new long[ec2.eK.length];
            System.arraycopy(ec2.eK, 0, this.eK, 0, ec2.eK.length);
        }
        this.om = ec2.om;
        this.on = ec2.on;
        this.eN = ec2.eN;
        this.oo = ec2.oo;
        this.eM = ec2.eM;
        this.eN = ec2.eN;
        if (ec2.oq != null) {
            this.oq = ((wO)ec2.oq).Sk();
        }
        if (ec2.eK != null) {
            n3 = ec2.fa() ? this.s1(n2) : this.e(ec2.fc(), n2);
            this.eK = eb.v(n3);
            System.arraycopy(ec2.eK, 0, this.eK, 0, ec2.eK.length);
        }
    }

    protected ec(int n2, int n3, int n4, es<T> es2) {
        this.eN = (byte)n2;
        this.eM = (byte)n3;
        es2.fH();
        if (n4 >= 0) {
            int n5 = this.e(n4, es2.bn());
            this.eK = eb.v(n5);
        }
    }

    static <T> ec<T> a(es<T> es2, int n2, int n3, int n4) {
        return new ec<T>(n2, n3, n4, es2);
    }

    static <T> ec<T> a(ec<T> ec2, int n2) {
        return new ec<T>(ec2, n2);
    }

    et<T> a(ec<T> ec2) {
        return new et<T>(ec2, this.getClass() != ec.class);
    }

    et<T> i(long[] lArray, T t2) {
        return new et<T>(lArray, t2, this.getClass() != ec.class);
    }

    boolean eU() {
        return this.eN > 0;
    }

    int e(int n2, int n3) {
        int n4 = this.u1(n3);
        n4 = this.eW() ? (n4 += (1 + n3 * this.eM) * (1 << n3)) : (this.fa() ? (n4 += 0) : (n4 += n2 * (ec.r1(n3) + n3 * this.eM)));
        return n4;
    }

    private int s1(int n2) {
        return this.u1(n2);
    }

    long t0(int n2) {
        return eb.g(this.eK, this.ff() + n2 * this.eN, this.eN) << this.eM + 1;
    }

    void ae(long[] lArray) {
        if (!this.eU()) {
            return;
        }
        int n2 = this.eM + 1 + this.eN;
        long l2 = -1L << n2;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            int n3 = i2;
            lArray[n3] = lArray[n3] & l2;
            int n4 = i2;
            lArray[n4] = lArray[n4] | this.t0(i2);
        }
    }

    void af(long[] lArray) {
        if (!this.eU()) {
            return;
        }
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            int n2 = i2;
            lArray[n2] = lArray[n2] | this.t0(i2);
        }
    }

    void ag(long[] lArray) {
        int n2 = this.ff();
        int n3 = this.eM + 1;
        for (long l2 : lArray) {
            eb.c(this.eK, n2, this.eN, l2 >>> n3);
            n2 += this.eN;
        }
    }

    long q(int n2, int n3) {
        int n4 = n2 * this.eN + n3;
        return eb.k(this.eK, this.ff() + n4);
    }

    et<T> t(long l2) {
        return this.v(l2);
    }

    ec<T> i(long l2, int n2) {
        if (this.oq != null) {
            et<T> et2 = this.v(l2);
            if (et2 == null) {
                return null;
            }
            return et2.oy;
        }
        if (this.ol == null) {
            return null;
        }
        if (this.eX()) {
            return this.ol[(int)l2];
        }
        int n3 = this.v0(n2);
        int n4 = eb.a(this.eK, n3, this.fe(), l2, ec.s0(n2), 0);
        if (n4 < 0) {
            return null;
        }
        return this.ol[n4];
    }

    ec<T> j(long l2, int n2) {
        if (this.fb()) {
            return this.v((long)l2).oy;
        }
        ec<T> ec2 = this.eX() ? this.ol[(int)l2] : this.ol[n2];
        return ec2;
    }

    void a(long l2, ec<T> ec2, int n2) {
        int n3 = this.fe();
        int n4 = this.fc();
        if (!this.fb() && ec.p(n3, n4)) {
            this.n(n3, n4, n2);
        }
        if (this.fb()) {
            this.a(l2, ec2);
            this.u0(n3 + 1);
            return;
        }
        if (this.ol == null) {
            this.ol = E.a(ec.class, 2);
        }
        if (this.eX()) {
            this.ol[(int)l2] = ec2;
            this.u0(n3 + 1);
            return;
        }
        int n5 = this.v0(n2);
        if (n2 <= 31 && (long)(32 + ec.s0(n2)) * ((long)this.ol.length + 1L) >= 32L * (1L << n2)) {
            int n6;
            ec[] ecArray = E.a(ec.class, 1 << n2);
            for (n6 = 0; n6 < n3; ++n6) {
                int n7 = (int)eb.g(this.eK, n5 + n6 * ec.s0(n2), ec.s0(n2));
                ecArray[n7] = this.ol[n6];
            }
            this.ol = ecArray;
            eb.d(this.eK, n5, n3 * ec.s0(n2));
            this.j(true);
            this.ol[(int)l2] = ec2;
            this.u0(n3 + 1);
            n6 = this.e(n4, n2);
            this.eK = eb.i(this.eK, n6);
            return;
        }
        int n8 = eb.a(this.eK, n5, n3, l2, ec.s0(n2), 0);
        this.u0(n3 + 1);
        int n9 = -(n8 + 1);
        int n10 = n3 + 1 - n9 - 1;
        if (this.ol.length < n3 + 1) {
            int n11 = n3 + 1;
            n11 = (n11 & 1) == 0 ? n11 : n11 + 1;
            ec[] ecArray = E.a(ec.class, n11);
            System.arraycopy(this.ol, 0, ecArray, 0, n9);
            System.arraycopy(this.ol, n9, ecArray, n9 + 1, n10);
            this.ol = ecArray;
        } else {
            System.arraycopy(this.ol, n9, this.ol, n9 + 1, n10);
        }
        this.ol[n9] = ec2;
        this.eK = eb.g(this.eK, this.e(n4, n2));
        eb.c(this.eK, n5 + n9 * ec.s0(n2), ec.s0(n2));
        eb.c(this.eK, n5 + n9 * ec.s0(n2), ec.s0(n2), l2);
    }

    public void c(int n2, long l2, long[] lArray, T t2) {
        if (this.fa()) {
            this.g(l2, lArray, t2);
            return;
        }
        long[] lArray2 = this.eK;
        int n3 = n2;
        for (long l3 : lArray) {
            eb.c(lArray2, n3, this.eM, l3);
            n3 += this.eM;
        }
    }

    void b(long l2, ec<T> ec2, int n2) {
        if (this.fb()) {
            this.a(l2, ec2);
            return;
        }
        if (this.eX()) {
            this.ol[(int)l2] = ec2;
        } else {
            int n3 = this.v0(n2);
            int n4 = eb.a(this.eK, n3, this.fe(), l2, ec.s0(n2), 0);
            this.ol[n4] = ec2;
        }
    }

    void k(long l2, int n2) {
        int n3;
        int n4 = this.fe();
        if (this.fb() && !ec.p(n4, n3 = this.fc())) {
            this.a(n2, l2, true);
            return;
        }
        if (this.fb()) {
            this.w(l2);
            this.u0(n4 - 1);
            return;
        }
        n3 = this.fc();
        long l3 = 32L * (1L << n2);
        long l4 = (long)(32 + ec.s0(n2)) * ((long)this.ol.length - 1L);
        if (this.eX() && l4 < l3) {
            int n5 = this.u1(n2);
            this.j(false);
            this.u0(--n4);
            int n6 = this.u1(n2);
            int n7 = this.e(n3, n2);
            long[] lArray = eb.v(n7);
            ec[] ecArray = E.a(ec.class, n4);
            int n8 = this.v0(n2);
            eb.d(this.eK, 0, lArray, 0, n8);
            int n9 = 0;
            int n10 = 0;
            while ((long)n10 < 1L << n2) {
                if ((long)n10 != l2 && this.ol[n10] != null) {
                    ecArray[n9] = this.ol[n10];
                    eb.c(lArray, n8 + n9 * ec.s0(n2), ec.s0(n2), n10);
                    ++n9;
                }
                ++n10;
            }
            eb.d(this.eK, n5, lArray, n6, n7 - n6);
            this.eK = lArray;
            this.ol = ecArray;
            return;
        }
        if (this.eX()) {
            this.u0(n4 - 1);
            this.ol[(int)l2] = null;
        } else {
            int n11;
            int n12 = this.v0(n2);
            int n13 = eb.a(this.eK, n12, n4, l2, ec.s0(n2), 0);
            this.u0(n4 - 1);
            int n14 = n4 - n13 - 1;
            if (this.ol.length > n4) {
                n11 = n4 - 1;
                int n15 = n11 = (n11 & 1) == 0 ? n11 : n11 + 1;
                if (n11 > 0) {
                    ec[] ecArray = E.a(ec.class, n11);
                    System.arraycopy(this.ol, 0, ecArray, 0, n13);
                    System.arraycopy(this.ol, n13 + 1, ecArray, n13, n14);
                    this.ol = ecArray;
                } else {
                    this.ol = null;
                }
            } else if (n13 + 1 < this.ol.length) {
                System.arraycopy(this.ol, n13 + 1, this.ol, n13, n14);
            }
            n11 = this.v0(n2) + ec.s0(n2) * n13;
            eb.d(this.eK, n11, ec.s0(n2));
            this.eK = eb.i(this.eK, this.e(n3, n2));
        }
    }

    boolean e(int n2, long l2, long[] lArray) {
        if (this.fa()) {
            et<T> et2 = this.v(l2);
            if (et2 == null) {
                return false;
            }
            long[] lArray2 = et2.ae();
            long l3 = -1L << this.eM ^ 0xFFFFFFFFFFFFFFFFL;
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                if (((lArray2[i2] ^ lArray[i2]) & l3) == 0L) continue;
                return false;
            }
            return true;
        }
        long[] lArray3 = this.eK;
        int n3 = n2;
        long l4 = -1L << this.eM ^ 0xFFFFFFFFFFFFFFFFL;
        for (int i3 = 0; i3 < lArray.length; ++i3) {
            long l5 = eb.g(lArray3, n3 + i3 * this.eM, this.eM);
            if (l5 == (lArray[i3] & l4)) continue;
            return false;
        }
        return true;
    }

    boolean u(long l2) {
        return this.oq.a(l2);
    }

    et<T> v(long l2) {
        return this.oq.b(l2);
    }

    et<T> g(long l2, long[] lArray, T t2) {
        long[] lArray2 = new long[lArray.length];
        System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
        return this.oq.a(l2, this.i(lArray2, t2));
    }

    et<T> h(long l2, long[] lArray, T t2) {
        return this.oq.a(l2, this.i(lArray, t2));
    }

    et<T> a(long l2, ec<T> ec2) {
        return this.oq.a(l2, this.a(ec2));
    }

    et<T> w(long l2) {
        return this.oq.c(l2);
    }

    boolean ag(long[] lArray, long[] lArray2) {
        long l2 = -1L << this.eM ^ 0xFFFFFFFFFFFFFFFFL;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            if (((lArray[i2] ^ lArray2[i2]) & l2) == 0L) continue;
            return false;
        }
        return true;
    }

    void i(long l2, long[] lArray, T t2) {
        int n2 = lArray.length;
        if (this.fa()) {
            this.b(l2, -1, lArray, t2);
            return;
        }
        int n3 = this.m(l2, n2);
        this.b(l2, n3, lArray, t2);
    }

    void b(long l2, int n2, long[] lArray, T t2) {
        int n3;
        int n4 = lArray.length;
        int n5 = this.fe();
        int n6 = this.fc();
        if (!this.fa() && ec.p(n5, n6)) {
            this.n(n5, n6, n4);
        }
        if (this.fa()) {
            this.g(l2, lArray, t2);
            this.t1(n6 + 1);
            return;
        }
        if (this.eI == null) {
            this.eI = E.am(1);
        }
        long l3 = (long)(n4 * this.eM + 1) * (1L << n4);
        long l4 = (long)(n4 * this.eM + ec.r1(n4)) * ((long)n6 + 1L);
        if (!this.eW() && n4 <= 31 && l4 >= l3) {
            n3 = this.u1(n4);
            this.i(true);
            long[] lArray2 = eb.v(this.e(n6 + 1, n4));
            T[] TArray = E.am(1 << n4);
            eb.d(this.eK, 0, lArray2, 0, n3);
            int n7 = n4 * this.eM;
            for (int i2 = 0; i2 < n6; ++i2) {
                int n8 = n3 + i2 * (ec.r1(n4) + n7);
                int n9 = (int)eb.g(this.eK, n8, ec.r1(n4));
                eb.a(lArray2, n3 + 1 * n9, true);
                eb.d(this.eK, n8 + ec.r1(n4), lArray2, n3 + (1 << n4) * 1 + n7 * n9, n7);
                TArray[n9] = this.eI[i2];
            }
            this.eK = lArray2;
            this.eI = TArray;
            n2 = this.m(l2, n4);
        }
        n2 = -(n2 + 1);
        this.t1(n6 + 1);
        if (this.eW()) {
            for (n3 = 0; n3 < lArray.length; ++n3) {
                eb.c(this.eK, n2 + this.eM * n3, this.eM, lArray[n3]);
            }
            n3 = this.u1(n4);
            eb.a(this.eK, (int)((long)n3 + 1L * l2), true);
            this.eI[(int)l2] = t2;
        } else if (!this.fa()) {
            long[] lArray3 = this.eK = eb.g(this.eK, this.e(n6 + 1, n4));
            int n10 = n2;
            eb.c(lArray3, n10 - ec.r1(n4), ec.r1(n4) + n4 * this.eM);
            eb.c(lArray3, n10 - ec.r1(n4), ec.r1(n4), l2);
            for (int i3 = 0; i3 < n4; ++i3) {
                eb.c(lArray3, n10 + this.eM * i3, this.eM, lArray[i3]);
            }
            this.eI = E.c(this.eI, n6 + 1);
            E.a(this.eI, this.c(n10, l2, n4), t2);
        } else {
            throw new IllegalStateException();
        }
    }

    long[] m(int n2, int n3, int n4) {
        long[] lArray = new long[n4];
        int n5 = 0;
        while (n5 < lArray.length) {
            int n6 = n5++;
            lArray[n6] = lArray[n6] | eb.g(this.eK, n2, n3);
            n2 += n3;
        }
        return lArray;
    }

    void a(long[] lArray, int n2, long[] lArray2, int n3) {
        for (int i2 = 0; i2 < lArray2.length; ++i2) {
            eb.c(lArray, n2 + n3 * i2, n3, lArray2[i2]);
        }
    }

    wH<et<T>> eV() {
        return wH.Sf();
    }

    void n(int n2, int n3, int n4) {
        long[] lArray;
        int n5;
        int n6;
        int n7;
        if (this.oq != null || this.fa() || this.fb()) {
            throw new IllegalStateException();
        }
        this.oq = this.eV();
        if (this.eW()) {
            n7 = this.u1(n4);
            n6 = n7 + (1 << n4) * 1;
            n5 = n4 * this.eM;
            int n8 = 0;
            while ((long)n8 < 1L << n4) {
                if (eb.d(this.eK, n7 + 1 * n8)) {
                    int n9 = n6 + n8 * n5;
                    lArray = this.m(n9, this.eM, n4);
                    n9 += n4 * this.eM;
                    this.h(n8, lArray, this.eI[n8]);
                }
                ++n8;
            }
        } else {
            n6 = n7 = this.u1(n4);
            for (n5 = 0; n5 < n3; ++n5) {
                long l2 = eb.g(this.eK, n6, ec.r1(n4));
                lArray = this.m(n6 += ec.r1(n4), this.eM, n4);
                n6 += n4 * this.eM;
                this.h(l2, lArray, this.eI[n5]);
            }
        }
        if (this.eX()) {
            n7 = 0;
            while ((long)n7 < 1L << n4) {
                if (this.ol[n7] != null) {
                    this.a(n7, this.ol[n7]);
                }
                ++n7;
            }
        } else {
            n7 = this.v0(n4);
            for (n6 = 0; n6 < n2; ++n6) {
                long l3 = eb.g(this.eK, n7, ec.s0(n4));
                n7 += ec.s0(n4);
                this.a(l3, this.ol[n6]);
            }
        }
        this.i(false);
        this.j(false);
        this.k(true);
        this.l(true);
        this.eK = eb.i(this.eK, this.s1(n4));
        this.ol = null;
        this.eI = null;
    }

    T a(int n2, long l2, boolean bl2) {
        wJ<et<T>> wJ2;
        int n3;
        Object object;
        Object object2;
        Object object3;
        int n4;
        int n5;
        if (this.oq == null || !this.fa() || !this.fb()) {
            throw new IllegalStateException();
        }
        this.k(false);
        this.l(false);
        if (bl2) {
            n5 = this.fe() - 1;
            n4 = this.fc();
            this.u0(n5);
        } else {
            n5 = this.fe();
            n4 = this.fc() - 1;
            this.t1(n4);
        }
        long l3 = (long)(n2 * this.eM + 1) * (1L << n2);
        long l4 = (n2 * this.eM + ec.r1(n2)) * n4;
        boolean bl3 = n2 <= 31 && l4 >= l3;
        this.i(bl3);
        if (n2 <= 31 && (long)((32 + ec.s0(n2)) * n5) >= 32L * (1L << n2)) {
            object3 = E.a(ec.class, 1 << n2);
            object2 = this.oq.Sg();
            while (((wJ)object2).hasNext()) {
                object = ((wJ)object2).Si();
                if (((et)object.value()).oy == null || object.ao() == l2) continue;
                object3[(int)object.ao()] = ((et)object.value()).oy;
            }
            this.ol = object3;
            this.j(true);
        } else {
            this.j(false);
            int n6 = this.e(n4, n2);
            object2 = eb.v(n6);
            object = E.a(ec.class, n5);
            n3 = this.v0(n2);
            eb.d(this.eK, 0, (long[])object2, 0, n3);
            int n7 = 0;
            wJ<et<T>> wJ3 = this.oq.Sg();
            while (wJ3.hasNext()) {
                long l5;
                wJ2 = wJ3.Si();
                if (((wK)((Object)wJ2)).value().oy == null || (l5 = ((wK)((Object)wJ2)).ao()) == l2) continue;
                object[n7] = ((wK)((Object)wJ2)).value().oy;
                eb.c((long[])object2, n3 + n7 * ec.s0(n2), ec.s0(n2), l5);
                ++n7;
            }
            this.eK = (long[])object2;
            this.ol = object;
        }
        object3 = null;
        int n8 = this.u1(n2);
        object = eb.v(this.e(n4, n2));
        eb.d(this.eK, 0, (long[])object, 0, n8);
        n3 = n2 * this.eM;
        if (bl3) {
            T[] TArray = E.am(1 << n2);
            int n9 = n8 + (1 << n2) * 1;
            wJ2 = this.oq.Sg();
            while (wJ2.hasNext()) {
                wK<et<T>> wK2 = wJ2.Si();
                if (wK2.value().ae() == null) continue;
                if (wK2.ao() == l2) {
                    object3 = wK2.value().ag();
                    continue;
                }
                int n10 = (int)wK2.ao();
                eb.a((long[])object, n8 + 1 * n10, true);
                int n11 = n9 + n3 * n10;
                this.a((long[])object, n11, wK2.value().ae(), this.eM);
                TArray[n10] = wK2.value().ag();
            }
            this.eK = (long[])object;
            this.eI = TArray;
        } else {
            T[] TArray = E.am(n4);
            int n12 = 0;
            wJ2 = this.oq.Sg();
            int n13 = n8;
            while (wJ2.hasNext()) {
                wK wK3 = wJ2.Si();
                long l6 = wK3.ao();
                if (((et)wK3.value()).ae() == null) continue;
                if (l6 == l2) {
                    object3 = ((et)wK3.value()).ag();
                    continue;
                }
                TArray[n12] = ((et)wK3.value()).ag();
                eb.c((long[])object, n13, ec.r1(n2), l6);
                this.a((long[])object, n13 += ec.r1(n2), ((et)wK3.value()).ae(), this.eM);
                n13 += n3;
                ++n12;
            }
            this.eK = (long[])object;
            this.eI = TArray;
        }
        if (n4 == 0) {
            this.eI = null;
        }
        this.oq = null;
        return (T)object3;
    }

    T f(int n2, long l2, long[] lArray) {
        if (this.fa()) {
            long l3 = -1L << this.eM;
            et<T> et2 = this.v(l2);
            long[] lArray2 = et2.ae();
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                int n3 = i2;
                lArray[n3] = lArray[n3] & l3;
                int n4 = i2;
                lArray[n4] = lArray[n4] | lArray2[i2];
            }
            return et2.ag();
        }
        long[] lArray3 = this.eK;
        int n5 = n2;
        int n6 = this.c(n5, l2, lArray.length);
        long l4 = -1L << this.eM;
        int n7 = 0;
        while (n7 < lArray.length) {
            int n8 = n7;
            lArray[n8] = lArray[n8] & l4;
            int n9 = n7++;
            lArray[n9] = lArray[n9] | eb.g(lArray3, n5, this.eM);
            n5 += this.eM;
        }
        return this.eI[n6];
    }

    et<T> a(int n2, long l2, long[] lArray, long[] lArray2, long[] lArray3) {
        int n3;
        long[] lArray4 = this.eK;
        int n4 = n2;
        long l3 = -1L << this.eM;
        for (n3 = 0; n3 < lArray.length; ++n3) {
            int n5 = n3;
            lArray[n5] = lArray[n5] & l3;
            int n6 = n3;
            lArray[n6] = lArray[n6] | eb.g(lArray4, n4, this.eM);
            if (lArray[n3] < lArray2[n3] || lArray[n3] > lArray3[n3]) {
                return null;
            }
            n4 += this.eM;
        }
        n3 = this.c(n2, l2, lArray.length);
        return this.i(lArray, this.eI[n3]);
    }

    boolean a(int n2, long l2, t<T> t2, long[] lArray, long[] lArray2) {
        int n3;
        long[] lArray3 = this.eK;
        int n4 = n2;
        long[] lArray4 = t2.ae();
        long l3 = -1L << this.eM;
        for (n3 = 0; n3 < lArray4.length; ++n3) {
            int n5 = n3;
            lArray4[n5] = lArray4[n5] & l3;
            int n6 = n3;
            lArray4[n6] = lArray4[n6] | eb.g(lArray3, n4, this.eM);
            if (lArray4[n3] < lArray[n3] || lArray4[n3] > lArray2[n3]) {
                return false;
            }
            n4 += this.eM;
        }
        n3 = this.c(n2, l2, lArray4.length);
        t2.c(this.eI[n3]);
        return true;
    }

    et<T> g(int n2, long l2, long[] lArray) {
        long[] lArray2 = this.eK;
        int n3 = n2;
        long l3 = -1L << this.eM;
        int n4 = 0;
        while (n4 < lArray.length) {
            int n5 = n4;
            lArray[n5] = lArray[n5] & l3;
            int n6 = n4++;
            lArray[n6] = lArray[n6] | eb.g(lArray2, n3, this.eM);
            n3 += this.eM;
        }
        n4 = this.c(n2, l2, lArray.length);
        return this.i(lArray, this.eI[n4]);
    }

    t<T> a(int n2, long l2, int n3, long[] lArray, long[] lArray2, long[] lArray3, int[] nArray, int[] nArray2) {
        int n4;
        int n5;
        long[] lArray4 = this.eK;
        int n6 = this.c(n2, l2, n3);
        T t2 = this.eI[n6];
        if (t2 instanceof t) {
            long[] lArray5 = ((t)t2).ae();
            for (int n7 : nArray) {
                if (lArray5[n7] >= lArray2[n7]) continue;
                return null;
            }
            for (int n7 : nArray2) {
                if (lArray5[n7] <= lArray3[n7]) continue;
                return null;
            }
            return (t)t2;
        }
        long[] lArray6 = new long[n3];
        System.arraycopy(lArray, 0, lArray6, 0, n3);
        aq.a(l2, this.eM, lArray6);
        long l3 = -1L << this.eM;
        int[] nArray3 = nArray;
        int n8 = nArray3.length;
        for (n5 = 0; n5 < n8; ++n5) {
            int n9 = n4 = nArray3[n5];
            lArray6[n9] = lArray6[n9] & l3;
            int n10 = n4;
            lArray6[n10] = lArray6[n10] | eb.g(lArray4, n2 + n4 * this.eM, this.eM);
            if (lArray6[n4] >= lArray2[n4]) continue;
            return null;
        }
        nArray3 = nArray2;
        n8 = nArray3.length;
        for (n5 = 0; n5 < n8; ++n5) {
            int n11 = n4 = nArray3[n5];
            lArray6[n11] = lArray6[n11] & l3;
            int n12 = n4;
            lArray6[n12] = lArray6[n12] | eb.g(lArray4, n2 + n4 * this.eM, this.eM);
            if (lArray6[n4] <= lArray3[n4]) continue;
            return null;
        }
        int n13 = n2;
        n8 = 0;
        while (n8 < lArray6.length) {
            int n14 = n8;
            lArray6[n14] = lArray6[n14] & l3;
            int n15 = n8++;
            lArray6[n15] = lArray6[n15] | eb.g(lArray4, n13, this.eM);
            n13 += this.eM;
        }
        return this.i(lArray6, t2);
    }

    t<T> a(int n2, long l2, int n3, long[] lArray, long[] lArray2, long[] lArray3) {
        int n4 = this.c(n2, l2, n3);
        T t2 = this.eI[n4];
        if (t2 instanceof t) {
            return (t)t2;
        }
        long[] lArray4 = new long[n3];
        System.arraycopy(lArray, 0, lArray4, 0, n3);
        aq.a(l2, this.eM, lArray4);
        long[] lArray5 = this.eK;
        int n5 = n2;
        long l3 = -1L << this.eM;
        int n6 = 0;
        while (n6 < lArray4.length) {
            int n7 = n6;
            lArray4[n7] = lArray4[n7] & l3;
            int n8 = n6++;
            lArray4[n8] = lArray4[n8] | eb.g(lArray5, n5, this.eM);
            n5 += this.eM;
        }
        return new t<T>(lArray4, t2);
    }

    T b(int n2, long l2, int n3) {
        if (!this.fa()) {
            int n4 = this.c(n2, l2, n3);
            return this.eI[n4];
        }
        return this.v(l2).ag();
    }

    T a(int n2, long l2, long[] lArray, int n3, T t2) {
        if (!this.fa()) {
            int n4 = this.c(n2, l2, n3);
            T t3 = this.eI[n4];
            this.eI[n4] = t2;
            return t3;
        }
        et<T> et2 = this.h(l2, lArray, t2);
        return et2 == null ? null : (T)et2.ag();
    }

    T l(long l2, int n2) {
        if (this.eW()) {
            return this.b(-1, l2, -1);
        }
        int n3 = this.m(l2, n2);
        return this.b(n3, l2, n2);
    }

    T i(long l2, long[] lArray) {
        if (this.fa()) {
            return this.f(-1, l2, lArray);
        }
        int n2 = lArray.length;
        int n3 = this.m(l2, n2);
        return this.f(n3, l2, lArray);
    }

    T c(long l2, int n2, int n3) {
        int n4 = this.fc();
        int n5 = this.fe();
        if (this.fa() && !ec.p(n5, n4)) {
            T t2 = this.a(n3, l2, false);
            return t2;
        }
        if (this.fa()) {
            this.t1(n4 - 1);
            return this.w(l2).ag();
        }
        T t3 = null;
        long l3 = (long)(n3 * this.eM + 1) * (1L << n3);
        long l4 = (long)(n3 * this.eM + ec.r1(n3)) * ((long)n4 - 1L);
        if (this.eW() && l4 < l3) {
            this.i(false);
            long[] lArray = eb.v(this.e(n4 - 1, n3));
            T[] TArray = E.am(n4);
            int n6 = this.u1(n3);
            int n7 = n6 + (1 << n3) * 1;
            eb.d(this.eK, 0, lArray, 0, n6);
            int n8 = n3 * this.eM;
            int n9 = 0;
            int n10 = 0;
            while ((long)n10 < 1L << n3) {
                if ((long)n10 == l2) {
                    t3 = this.eI[n10];
                } else if (eb.d(this.eK, n6 + 1 * n10)) {
                    int n11 = n6 + n9 * (ec.r1(n3) + n8);
                    eb.c(lArray, n11, ec.r1(n3), n10);
                    eb.d(this.eK, n7 + n8 * n10, lArray, n11 + ec.r1(n3), n8);
                    TArray[n9] = this.eI[n10];
                    ++n9;
                }
                ++n10;
            }
            this.eK = lArray;
            this.eI = TArray;
            this.t1(n4 - 1);
            if (n4 - 1 == 0) {
                this.eI = null;
            }
            return t3;
        }
        this.t1(n4 - 1);
        if (this.eW()) {
            int n12 = this.u1(n3);
            eb.a(this.eK, (int)((long)n12 + 1L * l2), false);
            t3 = this.eI[(int)l2];
            this.eI[(int)l2] = null;
        } else if (!this.fa()) {
            eb.d(this.eK, n2 - ec.r1(n3), ec.r1(n3) + n3 * this.eM);
            this.eK = eb.i(this.eK, this.e(n4 - 1, n3));
            int n13 = this.c(n2, l2, n3);
            t3 = this.eI[n13];
            E.f(this.eI, n13);
            this.eI = E.e(this.eI, n4 - 1);
        } else {
            throw new IllegalStateException();
        }
        if (n4 - 1 == 0) {
            this.eI = null;
        }
        return t3;
    }

    boolean eW() {
        return (this.oo & 2) != 0;
    }

    void i(boolean bl2) {
        this.oo = (byte)(bl2 ? this.oo | 2 : this.oo & 0xFFFFFFFD);
    }

    boolean eX() {
        return (this.oo & 1) != 0;
    }

    void j(boolean bl2) {
        this.oo = (byte)(bl2 ? this.oo | 1 : this.oo & 0xFFFFFFFE);
    }

    boolean eY() {
        return (this.oo & 5) == 0;
    }

    boolean eZ() {
        return (this.oo & 6) == 0;
    }

    boolean fa() {
        return (this.oo & 4) != 0;
    }

    void k(boolean bl2) {
        this.oo = (byte)(bl2 ? this.oo | 4 : this.oo & 0xFFFFFFFB);
    }

    boolean fb() {
        return this.fa();
    }

    void l(boolean bl2) {
        this.k(bl2);
    }

    int fc() {
        return this.on;
    }

    void t1(int n2) {
        this.on = n2;
    }

    int fe() {
        return this.om;
    }

    void u0(int n2) {
        this.om = n2;
    }

    int u1(int n2) {
        int n3 = 0;
        if (this.eY()) {
            n3 = this.fe() * ec.s0(n2);
        }
        return this.v0(n2) + n3;
    }

    int v0(int n2) {
        return this.ff() + this.eN * n2;
    }

    int ff() {
        return 0;
    }

    private int c(int n2, long l2, int n3) {
        if (this.eW()) {
            return (int)l2;
        }
        int n4 = this.u1(n3);
        int n5 = (n2 - ec.r1(n3) - n4) / (this.eM * n3 + ec.r1(n3));
        return n5;
    }

    int m(long l2, int n2) {
        int n3 = this.u1(n2);
        if (this.eW()) {
            int n4 = (int)l2;
            boolean bl2 = eb.d(this.eK, n3 + 1 * n4);
            n3 += 1 * (1 << n2);
            if (!bl2) {
                return -(n4 * this.eM * n2 + n3) - 1;
            }
            return n4 * this.eM * n2 + n3;
        }
        if (!this.fa()) {
            int n5 = eb.a(this.eK, n3, this.fc(), l2, ec.r1(n2), n2 * this.eM);
            if (n5 < 0) {
                n5 = -(n5 + 1);
                n5 *= ec.r1(n2) + this.eM * n2;
                return -((n5 += ec.r1(n2)) + n3) - 1;
            }
            return n5 * (ec.r1(n2) + this.eM * n2) + n3 + ec.r1(n2);
        }
        return Integer.MAX_VALUE;
    }

    boolean n(long l2, int n2) {
        if (!this.fa()) {
            return this.m(l2, n2) >= 0;
        }
        et<T> et2 = this.v(l2);
        return et2 != null && et2.ae() != null;
    }

    public void d(long[] lArray, int n2, int n3, long l2) {
        aq.a(l2, n3, lArray);
        this.af(lArray);
        int n4 = lArray.length;
        int n5 = this.ff();
        int n6 = n2 + 1 + this.bL();
        this.az(n6);
        this.eK = eb.g(this.eK, this.e(this.fc(), n4));
        eb.c(this.eK, n5, n4 * (n2 + 1));
        this.ag(lArray);
    }

    int bL() {
        return this.eN;
    }

    void az(int n2) {
        this.eN = (byte)n2;
    }

    int bM() {
        return this.eM;
    }

    ec<T> v1(int n2) {
        return this.ol[n2];
    }

    wH<et<T>> fg() {
        return this.oq;
    }

    wJ<et<T>> fh() {
        return this.oq.Sg();
    }

    ec<T>[] fi() {
        return this.ol;
    }

    boolean fj() {
        throw new UnsupportedOperationException();
    }

    void m(boolean bl2) {
    }
}

