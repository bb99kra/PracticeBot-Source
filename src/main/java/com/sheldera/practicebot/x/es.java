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
import com.sheldera.practicebot.x.eb;
import com.sheldera.practicebot.x.ec;
import com.sheldera.practicebot.x.ef;
import com.sheldera.practicebot.x.ek;
import com.sheldera.practicebot.x.em;
import com.sheldera.practicebot.x.eo;
import com.sheldera.practicebot.x.ep;
import com.sheldera.practicebot.x.eq;
import com.sheldera.practicebot.x.et;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.n;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.wJ;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z;
import com.sheldera.practicebot.x.z1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public final class es<T>
implements ac<T> {
    static final boolean pO = true;
    static final int pP = 64;
    private final int pQ;
    private final AtomicInteger pR = new AtomicInteger();
    private final AtomicInteger pS = new AtomicInteger();
    static final int pT = -1;
    private eo<T> pU = new ep(this);
    final long[] pV;
    private final long[] pW;
    private ec<T> pX = null;

    ec<T> fG() {
        return this.pX;
    }

    void e(ec<T> ec2) {
        this.pX = ec2;
    }

    public es(int n2) {
        this.pQ = n2;
        this.pV = new long[this.pQ];
        Arrays.fill(this.pV, Long.MIN_VALUE);
        this.pW = new long[this.pQ];
        Arrays.fill(this.pW, Long.MAX_VALUE);
        aq.e1();
    }

    public es(ah ah2) {
        this.pQ = ah2.bq();
        this.pV = new long[this.pQ];
        this.pW = new long[this.pQ];
        Arrays.fill(this.pW, Long.MAX_VALUE);
        Arrays.fill(this.pV, Long.MIN_VALUE);
        aq.e1();
    }

    void fH() {
        this.pS.incrementAndGet();
    }

    void fI() {
        this.pS.decrementAndGet();
    }

    void cw() {
        this.pR.incrementAndGet();
    }

    void cx() {
        this.pR.decrementAndGet();
    }

    @Override
    public int size() {
        return this.pR.get();
    }

    @Override
    public D bk() {
        if (this.fG() == null) {
            return new D(64);
        }
        return this.a(0, this.fG(), new D(64));
    }

    private D a(int n2, ec<T> ec2, D d2) {
        ++d2.dF;
        if (ec2.eW()) {
            ++d2.dG;
        }
        if (ec2.eX()) {
            ++d2.dH;
        }
        if (ec2.fa()) {
            ++d2.dI;
        }
        int n3 = ec2.bL();
        d2.dN[n3] = d2.dN[n3] + 1;
        int n4 = n2;
        d2.dO[n4] = d2.dO[n4] + 1;
        int n5 = ec2.fc() + ec2.fe();
        int n6 = 32 - Integer.numberOfLeadingZeros(n5);
        d2.dP[n6] = d2.dP[n6] + 1;
        d2.dL += (n2 += ec2.bL());
        if (ec2.fi() != null) {
            for (ec<T> ec3 : ec2.fi()) {
                if (ec3 == null) continue;
                this.a(n2 + 1, ec3, d2);
            }
        } else if (ec2.fg() != null) {
            wJ<et<T>> wJ2 = ec2.fg().Sg();
            while (wJ2.hasNext()) {
                et et2 = (et)wJ2.next();
                if (et2.oy == null) continue;
                this.a(n2 + 1, et2.oy, d2);
            }
        }
        int n7 = n2;
        d2.dM[n7] = d2.dM[n7] + ec2.fc();
        return d2;
    }

    @Override
    public T a(long[] lArray, T t2) {
        return this.pU.a(lArray, t2);
    }

    void h(long[] lArray, T t2) {
        this.pX = this.pU.a(this, 0, 63, 1);
        long l2 = aq.a(lArray, this.pX.bM());
        this.pX.i(l2, lArray, t2);
        this.cw();
    }

    @Override
    public boolean c(long ... lArray) {
        if (this.fG() == null) {
            return false;
        }
        return this.a(lArray, this.fG());
    }

    @Override
    private boolean a(long[] lArray, ec<T> ec2) {
        int n2;
        long l2;
        if (ec2.bL() > 0) {
            l2 = -1L << ec2.bL() ^ 0xFFFFFFFFFFFFFFFFL;
            int n3 = ec2.bM() + 1;
            l2 = n3 == 64 ? 0L : l2 << n3;
            for (n2 = 0; n2 < lArray.length; ++n2) {
                if (((lArray[n2] ^ ec2.t0(n2)) & l2) == 0L) continue;
                return false;
            }
        }
        l2 = aq.a(lArray, ec2.bM());
        if (ec2.fa()) {
            et<T> et2 = ec2.t(l2);
            if (et2 == null) {
                return false;
            }
            if (et2.oy != null) {
                return this.a(lArray, et2.oy);
            }
            return ec2.ag(et2.ae(), lArray);
        }
        ec<T> ec3 = ec2.i(l2, this.pQ);
        if (ec3 != null) {
            return this.a(lArray, ec3);
        }
        n2 = ec2.m(l2, this.pQ);
        if (n2 >= 0) {
            return ec2.e(n2, l2, lArray);
        }
        return false;
    }

    @Override
    public T d(long ... lArray) {
        if (this.fG() == null) {
            return null;
        }
        return this.b(lArray, this.fG());
    }

    private T b(long[] lArray, ec<T> ec2) {
        ec<T> ec3;
        int n2;
        long l2;
        if (ec2.bL() > 0) {
            l2 = (1L << ec2.bL()) - 1L;
            int n3 = ec2.bM() + 1;
            l2 = n3 == 64 ? 0L : l2 << n3;
            for (n2 = 0; n2 < lArray.length; ++n2) {
                if (((lArray[n2] ^ ec2.t0(n2)) & l2) == 0L) continue;
                return null;
            }
        }
        if ((ec3 = ec2.i(l2 = aq.a(lArray, ec2.bM()), this.pQ)) != null) {
            return this.b(lArray, ec3);
        }
        n2 = ec2.m(l2, this.pQ);
        if (n2 >= 0 && ec2.e(n2, l2, lArray)) {
            return ec2.b(n2, l2, this.pQ);
        }
        return null;
    }

    @Override
    public T e(long ... lArray) {
        return this.pU.e(lArray);
    }

    int b(long[] lArray, long[] lArray2, ec<T> ec2) {
        if (ec2.bL() == 0) {
            return 0;
        }
        long l2 = (1L << ec2.bL()) - 1L;
        int n2 = ec2.bM() + 1;
        l2 = n2 == 64 ? 0L : l2 << n2;
        return aq.a(lArray, lArray2, l2);
    }

    long b(ec<T> ec2, int n2) {
        long l2 = 0L;
        for (int i2 = 0; i2 < this.pQ; ++i2) {
            l2 <<= 1;
            l2 |= ec2.q(i2, n2);
        }
        return l2;
    }

    public String toString() {
        return this.getClass().getSimpleName() + " HCI-on=" + true + " DEBUG=" + false;
    }

    @Override
    public String bl() {
        K k2 = new K();
        if (this.fG() != null) {
            this.a(k2, this.fG(), new long[this.pQ]);
        }
        return k2.toString();
    }

    private void a(K k2, ec<T> ec2, long[] lArray) {
        ec2.ae(lArray);
        int n2 = 0;
        while ((long)n2 < 1L << this.pQ) {
            aq.a(n2, ec2.bM(), lArray);
            ec<T> ec3 = ec2.i((long)n2, this.pQ);
            if (ec3 != null) {
                this.a(k2, ec3, lArray);
            }
            if (ec2.n(n2, this.pQ)) {
                ec2.i((long)n2, lArray);
                k2.b(eb.e(lArray, 64));
                k2.c("  v=" + ec2.l(n2, this.pQ));
            }
            ++n2;
        }
    }

    @Override
    public String u() {
        K k2 = new K();
        if (this.fG() != null) {
            this.a(k2, 0, this.fG(), new long[this.pQ], true);
        }
        return k2.toString();
    }

    private void a(K k2, int n2, ec<T> ec2, long[] lArray, boolean bl2) {
        int n3;
        String string = "*";
        for (n3 = 0; n3 < n2; ++n3) {
            string = string + "-";
        }
        k2.b(string + "il=" + ec2.bL() + " io=" + (ec2.bM() + 1) + " sc=" + ec2.fe() + " pc=" + ec2.fc() + " inf=[");
        ec2.ae(lArray);
        if (ec2.bL() > 0) {
            long[] lArray2 = new long[this.pQ];
            ec2.ae(lArray2);
            k2.b(eb.e(lArray2, 64));
            n2 += ec2.bL();
        }
        k2.c("]");
        n3 = 0;
        while ((long)n3 < 1L << this.pQ) {
            aq.a(n3, ec2.bM(), lArray);
            ec<T> ec3 = ec2.i((long)n3, this.pQ);
            if (ec3 != null) {
                k2.c(string + "# " + n3 + "  +");
                this.a(k2, n2 + 1, ec3, lArray, bl2);
            }
            if (ec2.n(n3, this.pQ)) {
                T t2 = ec2.i((long)n3, lArray);
                k2.b(string + eb.e(lArray, 64));
                if (bl2) {
                    k2.b("  v=" + t2);
                }
                k2.c("");
            }
            ++n3;
        }
    }

    @Override
    public ad<T> bm() {
        return new ek(this, null).fA();
    }

    @Override
    public ag<T> c(long[] lArray, long[] lArray2) {
        if (lArray.length != this.pQ || lArray2.length != this.pQ) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.pQ);
        }
        em em2 = new em(this, null);
        em2.f(lArray, lArray2);
        return em2;
    }

    @Override
    public List<t<T>> e(long[] lArray, long[] lArray2) {
        return this.a(lArray, lArray2, Integer.MAX_VALUE, null, z1.aE());
    }

    @Override
    public <R> List<R> a(long[] lArray, long[] lArray2, int n2, y y2, z1<T, R> z12) {
        if (lArray.length != this.pQ || lArray2.length != this.pQ) {
            throw new IllegalArgumentException("Invalid number of arguments: " + lArray.length + " / " + lArray2.length + "  DIM=" + this.pQ);
        }
        if (this.fG() == null) {
            return new ArrayList();
        }
        ArrayList<R> arrayList = ef.a(this.pX, lArray, lArray2, this.pQ, n2, y2, z12);
        return arrayList;
    }

    static final <T> boolean a(ec<T> ec2, long[] lArray, long[] lArray2, long[] lArray3) {
        int n2 = ec2.bL();
        if (n2 > 0) {
            int n3 = ec2.bM();
            long l2 = -1L << n3 + n2;
            l2 <<= 1;
            long l3 = -1L << n3 + 1;
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                long l4 = ec2.t0(i2);
                lArray[i2] = lArray[i2] & l2 | l4;
                if (lArray[i2] <= lArray3[i2] && lArray[i2] >= (lArray2[i2] & l3)) continue;
                return false;
            }
        }
        return true;
    }

    @Override
    public int bn() {
        return this.pQ;
    }

    @Override
    public int bo() {
        return 64;
    }

    @Override
    public af<T> b(int n2, long ... lArray) {
        return new eq(this).a(n2, n.ae, lArray);
    }

    @Override
    public af<T> a(int n2, k k2, y y2, long ... lArray) {
        return new eq(this).a(n2, k2, lArray);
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
        em em2 = new em(this, z2);
        ab ab2 = new ab(em2, this, k2, z2);
        ab2.a(d2, lArray);
        return ab2;
    }

    @Override
    public T d(long[] lArray, long[] lArray2) {
        return this.pU.d(lArray, lArray2);
    }

    @Override
    public void clear() {
        this.pX = null;
        this.pR.set(0);
        this.pS.set(0);
    }

    void r(int n2, int n3) {
        this.pR.addAndGet(-n2);
        this.pS.addAndGet(-n3);
    }

    static long a(long l2, long l3, long l4) {
        long l5 = l2 | l4 ^ 0xFFFFFFFFFFFFFFFFL;
        return ++l5 & l4 | l3;
    }
}

