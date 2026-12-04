/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.eb;
import com.sheldera.practicebot.x.ec;
import com.sheldera.practicebot.x.ed;
import com.sheldera.practicebot.x.eo;
import com.sheldera.practicebot.x.es;
import com.sheldera.practicebot.x.et;
import com.sheldera.practicebot.x.wJ;
import com.sheldera.practicebot.x.wK;

public final class ep<T>
implements eo<T> {
    private static final int pG = Integer.MAX_VALUE;
    private es<T> pH;

    ep() {
    }

    public ep(es<T> es2) {
        this.pH = es2;
    }

    @Override
    public ec<T> a(ec<T> ec2, int n2) {
        return ec.a(ec2, n2);
    }

    @Override
    public ec<T> a(es<T> es2, int n2, int n3, int n4) {
        return ec.a(es2, n2, n3, n4);
    }

    @Override
    public T a(long[] lArray, T t2) {
        if (this.pH.fG() == null) {
            this.pH.h(lArray, t2);
            return null;
        }
        return this.a(lArray, t2, this.pH.fG(), null, -1L);
    }

    protected T a(long[] lArray, T t2, ec<T> ec2, ec<T> ec3, long l2) {
        long l3 = aq.a(lArray, ec2.bM());
        if (ec2.bM() > 0) {
            if (ec2.fa()) {
                return this.a(lArray, t2, ec2, l3);
            }
            ec<T> ec4 = ec2.i(l3, lArray.length);
            if (ec4 == null) {
                return this.a(lArray, t2, ec2, l3, ec3, l2);
            }
            if (ec4.eU() && this.a(ec4, lArray)) {
                return this.b(lArray, t2, ec4, ec2, l3);
            }
            return this.a(lArray, t2, ec4, ec2, l3);
        }
        return this.b(lArray, t2, ec2, l3);
    }

    protected T a(long[] lArray, T t2, ec<T> ec2, long l2) {
        et<T> et2 = ec2.t(l2);
        if (et2 != null && et2.oy != null) {
            ec ec3 = et2.oy;
            if (ec3.eU() && this.a(ec3, lArray)) {
                return this.b(lArray, t2, ec3, ec2, l2);
            }
            return this.a(lArray, t2, ec3, ec2, l2);
        }
        return this.a(this.pH, lArray, t2, ec2, et2, l2);
    }

    protected final T a(es<T> es2, long[] lArray, T t2, ec<T> ec2, et<T> et2, long l2) {
        if (et2 == null) {
            ec2.b(l2, -1, lArray, t2);
            es2.cw();
            return null;
        }
        Object t3 = et2.ag();
        if (ec2.ag(et2.ae(), lArray)) {
            et2.j(et2.ae(), t2);
            return t3;
        }
        ec<T> ec3 = this.c(lArray, t2, et2.ae(), t3, ec2.bM());
        ec2.t1(ec2.fc() - 1);
        ec2.u0(ec2.fe() + 1);
        et2.f(ec3);
        es2.cw();
        return null;
    }

    protected T b(long[] lArray, T t2, ec<T> ec2, ec<T> ec3, long l2) {
        int n2 = lArray.length;
        long[] lArray2 = new long[n2];
        ec2.af(lArray2);
        int n3 = this.pH.b(lArray, lArray2, ec2);
        int n4 = ec2.bL() + 1 + ec2.bM() - n3;
        int n5 = ec2.bL() - n4 - 1;
        long l3 = this.pH.b(ec2, n4);
        int n6 = n3 - 1;
        ec<T> ec4 = this.a(this.pH, n4, n6, 1);
        if (n4 > 0) {
            ec4.ag(lArray2);
        }
        int n7 = ec2.bL();
        ec2.az(n5);
        eb.d(ec2.eK, ec2.ff(), (n7 - n5) * n2);
        ec2.ag(lArray2);
        ec2.eK = eb.i(ec2.eK, ec2.e(ec2.fc(), n2));
        ec4.a(l3, ec2, n2);
        long l4 = aq.a(lArray, n6);
        ec4.i(l4, lArray, t2);
        this.pH.cw();
        ec3.b(l2, ec4, n2);
        return null;
    }

    protected boolean a(ec<T> ec2, long[] lArray) {
        int n2 = this.pH.bn();
        long[] lArray2 = new long[n2];
        ec2.af(lArray2);
        int n3 = this.pH.b(lArray, lArray2, ec2);
        return n3 != 0;
    }

    protected T a(long[] lArray, T t2, ec<T> ec2, long l2, ec<T> ec3, long l3) {
        int n2 = lArray.length;
        int n3 = ec2.m(l2, n2);
        if (n3 >= 0) {
            if (ec2.e(n3, l2, lArray)) {
                return ec2.a(n3, l2, lArray, n2, t2);
            }
            long[] lArray2 = new long[n2];
            T t3 = ec2.f(n3, l2, lArray2);
            ec<T> ec4 = this.c(lArray, t2, lArray2, t3, ec2.bM());
            ec2.c(l2, n3, n2);
            ec2.a(l2, ec4, n2);
        } else {
            ec2.b(l2, n3, lArray, t2);
        }
        this.pH.cw();
        return null;
    }

    protected T b(long[] lArray, T t2, ec<T> ec2, long l2) {
        int n2 = lArray.length;
        int n3 = ec2.m(l2, n2);
        if (n3 < 0) {
            ec2.b(l2, n3, lArray, t2);
            this.pH.cw();
            return null;
        }
        if (ec2.fa() && !ec2.n(l2, n2)) {
            ec2.b(l2, n3, lArray, t2);
            this.pH.cw();
            return null;
        }
        return ec2.a(n3, l2, lArray, n2, t2);
    }

    private ec<T> c(long[] lArray, T t2, long[] lArray2, T t3, int n2) {
        int n3 = aq.a(lArray, lArray2, n2);
        int n4 = n2 - n3;
        int n5 = n3 - 1;
        ec<T> ec2 = this.a(this.pH, n4, n5, 2);
        ec2.ag(lArray);
        long l2 = aq.a(lArray, n5);
        ec2.i(l2, lArray, t2);
        long l3 = aq.a(lArray2, n5);
        ec2.i(l3, lArray2, t3);
        return ec2;
    }

    @Override
    public T e(long ... lArray) {
        if (this.pH.fG() == null) {
            return null;
        }
        return this.a(lArray, this.pH.fG(), null, -1L, null, null);
    }

    protected T a(long[] lArray, ec<T> ec2, ec<T> ec3, long l2, long[] lArray2, int[] nArray) {
        if (ec2.bL() > 0 && !this.b(ec2, lArray)) {
            return null;
        }
        if (ec2.fa()) {
            T t2 = this.b(lArray, ec2, ec3, l2, lArray2, nArray);
            if (nArray != null && nArray[0] < ec2.bM()) {
                this.a(lArray2, t2, ec2, ec3, l2);
                nArray[0] = Integer.MAX_VALUE;
            }
            return t2;
        }
        long l3 = aq.a(lArray, ec2.bM());
        ec<T> ec4 = ec2.i(l3, lArray.length);
        if (ec4 != null) {
            T t3 = this.a(lArray, ec4, ec2, l3, lArray2, nArray);
            if (nArray != null && nArray[0] < ec2.bM()) {
                this.a(lArray2, t3, ec2, ec3, l2);
                nArray[0] = Integer.MAX_VALUE;
            }
            return t3;
        }
        return this.a(lArray, ec2, ec3, l2, lArray2, nArray, l3);
    }

    protected boolean b(ec<T> ec2, long[] lArray) {
        long l2 = (1L << ec2.bL()) - 1L;
        int n2 = ec2.bM() + 1;
        l2 = n2 == 64 ? 0L : l2 << n2;
        for (int i2 = 0; i2 < lArray.length; ++i2) {
            if (((lArray[i2] ^ ec2.t0(i2)) & l2) == 0L) continue;
            return false;
        }
        return true;
    }

    protected T b(long[] lArray, ec<T> ec2, ec<T> ec3, long l2, long[] lArray2, int[] nArray) {
        long l3 = aq.a(lArray, ec2.bM());
        et<T> et2 = ec2.t(l3);
        if (et2 == null) {
            return null;
        }
        if (et2.oy != null) {
            Object t2 = this.a(lArray, et2.oy, ec2, l3, lArray2, nArray);
            if (nArray != null && nArray[0] < ec2.bM()) {
                this.a(lArray2, t2, ec2, ec3, l2);
                nArray[0] = Integer.MAX_VALUE;
            }
            return t2;
        }
        return this.a(this.pH, lArray, et2, ec2, ec3, l2, lArray2, nArray, l3);
    }

    protected T a(es<T> es2, long[] lArray, et<T> et2, ec<T> ec2, ec<T> ec3, long l2, long[] lArray2, int[] nArray, long l3) {
        int n2 = lArray.length;
        if (!ec2.ag(et2.ae(), lArray)) {
            return null;
        }
        if (lArray2 != null) {
            int n3;
            long l4 = 0L;
            for (n3 = 0; n3 < lArray.length; ++n3) {
                l4 |= lArray[n3] ^ lArray2[n3];
            }
            n3 = 64 - Long.numberOfLeadingZeros(l4);
            if (n3 <= ec2.bM()) {
                et et3 = ec2.v(l3);
                Object t2 = et3.ag();
                et3.j((long[])lArray2.clone(), t2);
                return t2;
            }
            nArray[0] = n3;
        }
        es2.cx();
        int n4 = ec2.fc();
        int n5 = ec2.fe();
        if (ec3 == null || n4 + n5 > 2) {
            ec2.c(l3, -1, n2);
            return et2.ag();
        }
        es2.fI();
        Object t3 = et2.ag();
        wJ<et<T>> wJ2 = ec2.fh();
        wK<et<T>> wK2 = wJ2.Si();
        if (wK2.ao() == l3) {
            wK2 = wJ2.Si();
        }
        if ((et2 = wK2.value()).ae() != null) {
            long[] lArray3 = et2.ae();
            ec2.af(lArray3);
            Object t4 = et2.ag();
            aq.a(wK2.ao(), ec2.bM(), lArray3);
            ec3.k(l2, n2);
            ec2.m(true);
            ec3.i(l2, lArray3, t4);
            return t3;
        }
        ec ec4 = et2.oy;
        this.a(ec2, ec3, l2, ec4, wK2.ao(), n2);
        return t3;
    }

    T a(long[] lArray, ec<T> ec2, ec<T> ec3, long l2, long[] lArray2, int[] nArray, long l3) {
        int n2 = lArray.length;
        int n3 = ec2.m(l3, n2);
        if (n3 < 0) {
            return null;
        }
        if (!ec2.e(n3, l3, lArray)) {
            return null;
        }
        if (lArray2 != null) {
            int n4;
            long l4 = 0L;
            for (n4 = 0; n4 < lArray.length; ++n4) {
                l4 |= lArray[n4] ^ lArray2[n4];
            }
            n4 = 64 - Long.numberOfLeadingZeros(l4);
            if (n4 <= ec2.bM()) {
                T t2 = ec2.b(n3, l3, n2);
                ec2.c(n3, l3, lArray2, t2);
                return t2;
            }
            nArray[0] = n4;
        }
        this.pH.cx();
        int n5 = ec2.fc();
        int n6 = ec2.fe();
        if (ec3 == null || n5 + n6 > 2) {
            return ec2.c(l3, n3, n2);
        }
        this.pH.fI();
        T t3 = ec2.l(l3, n2);
        ed<T> ed2 = new ed<T>(ec2, n2, null);
        long l5 = ed2.cK();
        if (l5 == l3) {
            ed2.fk();
            l5 = ed2.cK();
        }
        boolean bl2 = ed2.cG();
        int n7 = ed2.fo();
        if (!bl2) {
            long[] lArray3 = new long[n2];
            ec2.af(lArray3);
            T t4 = ec2.i(l5, lArray3);
            aq.a(l5, ec2.bM(), lArray3);
            ec3.k(l2, n2);
            ec3.i(l2, lArray3, t4);
            ec2.m(true);
            return t3;
        }
        ec<T> ec4 = this.a(ec2, l5, n7);
        this.a(ec2, ec3, l2, ec4, l5, n2);
        return t3;
    }

    protected void a(ec<T> ec2, ec<T> ec3, long l2, ec<T> ec4, long l3, int n2) {
        long[] lArray = new long[n2];
        ec2.af(lArray);
        ec4.d(lArray, ec2.bL(), ec2.bM(), l3);
        ec3.b(l2, ec4, n2);
        ec2.m(true);
    }

    protected ec<T> a(ec<T> ec2, long l2, int n2) {
        return ec2.j(l2, n2);
    }

    @Override
    public T d(long[] lArray, long[] lArray2) {
        if (this.pH.fG() == null) {
            return null;
        }
        int[] nArray = new int[]{Integer.MAX_VALUE};
        T t2 = this.a(lArray, this.pH.fG(), null, -1L, lArray2, nArray);
        if (nArray[0] != Integer.MAX_VALUE) {
            this.a(lArray2, t2);
        }
        return t2;
    }

    protected ec<T> a(ec<T> ec2, ec<T> ec3, long l2) {
        if (ec3 != null) {
            ec2 = this.a(ec2, this.pH.bn());
            ec3.b(l2, ec2, this.pH.bn());
        }
        return ec2;
    }

    protected ec<T> b(ec<T> ec2, long l2) {
        et<T> et2 = ec2.t(l2);
        if (et2 != null) {
            if (et2.oy != null) {
                ec2.a(l2, this.a(et2.oy, this.pH.bn()));
            } else {
                ec2.g(l2, et2.ae(), et2.ag());
            }
        }
        return ec2;
    }

    public void a(es<T> es2) {
        this.pH = es2;
    }
}

