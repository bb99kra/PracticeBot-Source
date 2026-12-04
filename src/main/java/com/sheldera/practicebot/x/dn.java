/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.K;
import com.sheldera.practicebot.x.aq;
import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cG;
import com.sheldera.practicebot.x.cH;
import com.sheldera.practicebot.x.cI;
import com.sheldera.practicebot.x.dh;
import com.sheldera.practicebot.x.di;
import com.sheldera.practicebot.x.do;
import java.util.Arrays;
import java.util.function.BiFunction;

public class dn {
    private static final int mq = 4;
    private dn mr;
    private long[] ms;
    private cG[] mt;
    private int iF;
    private boolean mu;
    private dn[] mv;
    private dn mw;
    private dn mx;
    private final dh<?> my;
    @Deprecated
    private static final int mz = -1000;

    dn(cF cF2, dn dn2, boolean bl2, dn dn3, dh<?> dh2) {
        this.my = dh2;
        this.a(cF2, dn2, bl2, dn3);
    }

    void a(cF cF2, dn dn2, boolean bl2, dn dn3) {
        this.mx = null;
        this.mw = null;
        this.mr = dn2;
        if (bl2) {
            this.iF = 0;
            int n2 = cF2.dH() <= 8 ? 2 : 4;
            this.ms = this.my.dU().c1(n2);
            this.mt = this.my.dU().c0(n2);
            this.mv = null;
            ++cF.kS;
        } else {
            this.iF = -1;
            this.ms = this.my.dU().c1(cF2.dI());
            this.mt = null;
            this.mv = this.my.dU().d0(cF2.dI() + 1);
            ++cF.kT;
        }
        this.mu = bl2;
        if (bl2 && dn3 != null) {
            this.mx = dn3.mx;
            this.mw = dn3;
            dn3.mx = this;
            if (this.mx != null) {
                this.mx.mw = this;
            }
        } else {
            this.mx = null;
            this.mw = null;
        }
    }

    public void a(cG cG2, cG cG3) {
        if (!this.mu) {
            throw new IllegalStateException();
        }
        if (this.iF > 0) {
            throw new IllegalStateException("nEntries=" + this.iF);
        }
        this.mt[0] = cG2;
        this.ms[0] = cG2.an();
        this.mt[1] = cG3;
        this.ms[1] = cG3.an();
        this.iF = 2;
    }

    public static dn b(cF cF2, dn dn2, boolean bl2, dn dn3, dh<?> dh2) {
        return dh2.dU().a(cF2, dn2, bl2, dn3, dh2);
    }

    public static dn a(cF cF2, dn dn2, dn dn3, dn dn4, dh<?> dh2) {
        dn dn5 = dn.b(cF2, dn2, false, null, dh2);
        ++dn5.iF;
        dn5.mv[0] = dn3;
        ++dn5.iF;
        dn5.mv[1] = dn4;
        dn5.ms[0] = dn4.ec();
        dn3.g(dn5);
        dn4.g(dn5);
        return dn5;
    }

    private int dI() {
        return this.ms.length;
    }

    private int e1(int n2) {
        return n2 >> 1;
    }

    private int f0(int n2) {
        return n2 >> 1;
    }

    public dn o(long l2) {
        int n2 = this.q(l2);
        return this.mv[n2];
    }

    public cG a(long l2, long[] lArray, cF cF2, di di2) {
        cG cG2;
        int n2 = this.q(l2);
        dn dn2 = this.mv[n2];
        if (dn2.el()) {
            cG2 = dn2.b(l2, lArray, cF2, di2);
            this.b(n2, cF2);
        } else {
            cG2 = dn2.a(l2, lArray, cF2, di2);
            this.g1(n2);
        }
        return cG2;
    }

    public Object a(long l2, cF cF2) {
        int n2 = this.q(l2);
        dn dn2 = this.k1(n2);
        if (dn2.el()) {
            cG cG2 = dn2.a(l2, this, n2, cF2);
            if (cG2.af() == null && cG2.ag() instanceof dn) {
                dn dn3 = (dn)cG2.ag();
                this.a(dn3, dn3.ec(), n2, cF2);
                cG2.c(null);
                return cG2;
            }
            return cG2;
        }
        return dn2;
    }

    public cG p(long l2) {
        int n2 = this.r(l2);
        if (n2 >= 0) {
            return this.mt[n2];
        }
        return null;
    }

    public int q(long l2) {
        if (this.iF <= 8) {
            long[] lArray = this.ms;
            for (int i2 = 0; i2 < this.iF; ++i2) {
                if (l2 > lArray[i2]) continue;
                return l2 == lArray[i2] ? i2 + 1 : i2;
            }
            return this.iF;
        }
        long[] lArray = this.ms;
        int n2 = 0;
        int n3 = this.iF - 1;
        while (n2 <= n3) {
            int n4 = n2 + n3 >>> 1;
            long l3 = lArray[n4];
            if (l3 < l2) {
                n2 = n4 + 1;
                continue;
            }
            if (l3 > l2) {
                n3 = n4 - 1;
                continue;
            }
            return n4 + 1;
        }
        return n2;
    }

    int r(long l2) {
        if (this.iF <= 8) {
            return this.s(l2);
        }
        long[] lArray = this.ms;
        int n2 = 0;
        int n3 = this.iF - 1;
        while (n2 <= n3) {
            int n4 = n2 + n3 >>> 1;
            long l3 = lArray[n4];
            if (l3 < l2) {
                n2 = n4 + 1;
                continue;
            }
            if (l3 > l2) {
                n3 = n4 - 1;
                continue;
            }
            return n4;
        }
        return -(n2 + 1);
    }

    private int s(long l2) {
        long[] lArray = this.ms;
        for (int i2 = 0; i2 < this.iF; ++i2) {
            if (l2 > lArray[i2]) continue;
            return l2 == lArray[i2] ? i2 : -(i2 + 1);
        }
        return -(this.iF + 1);
    }

    private void a(int n2, long l2, cG cG2, cF cF2) {
        this.a(n2, cF2);
        this.ms[n2] = l2;
        this.mt[n2] = cG2;
        ++this.iF;
        cF2.bI();
    }

    private void a(int n2, cF cF2) {
        this.b(cF2);
        if (n2 < this.iF) {
            System.arraycopy(this.ms, n2, this.ms, n2 + 1, this.iF - n2);
            System.arraycopy(this.mt, n2, this.mt, n2 + 1, this.iF - n2);
        }
    }

    private void b(cF cF2) {
        if (this.iF + 1 > this.ms.length) {
            int n2 = this.ms.length * 2 > cF2.dH() ? cF2.dH() : this.ms.length * 2;
            this.ms = this.my.dU().f(this.ms, n2);
            this.mt = this.my.dU().a(this.mt, n2);
        }
    }

    private void f1(int n2) {
        if (n2 > this.ms.length) {
            this.ms = this.my.dU().f(this.ms, n2);
            this.mt = this.my.dU().a(this.mt, n2);
        }
    }

    public final cG a(long l2, dn dn2, int n2, cF cF2) {
        if (!this.mu) {
            throw new IllegalStateException("Tree inconsistency.");
        }
        int n3 = this.r(l2);
        if (n3 >= 0) {
            return this.mt[n3];
        }
        return this.a(l2, n3, dn2, n2, cF2);
    }

    private cG a(long l2, int n2, dn dn2, int n3, cF cF2) {
        dn dn3;
        cG cG2 = this.my.dU().eb();
        cG2.b(l2, null, null);
        if (this.iF < cF2.dH()) {
            n2 = -(n2 + 1);
            this.b(cF2);
            if (n2 < this.iF) {
                System.arraycopy(this.ms, n2, this.ms, n2 + 1, this.iF - n2);
                System.arraycopy(this.mt, n2, this.mt, n2 + 1, this.iF - n2);
            }
            this.ms[n2] = l2;
            this.mt[n2] = cG2;
            ++this.iF;
            cF2.bI();
            return cG2;
        }
        boolean bl2 = false;
        boolean bl3 = false;
        if (dn2 == null) {
            dn3 = cF2.a(null, true, this, this.my);
            bl2 = true;
        } else {
            dn dn4 = dn2.k0(n3);
            if (dn4 != null && dn4.iF < cF2.dH() - 1) {
                dn3 = dn4;
                bl3 = false;
            } else {
                dn dn5 = dn2.j1(n3);
                if (dn5 != null && dn5.iF < cF2.dH() - 1) {
                    dn3 = dn5;
                    bl3 = true;
                } else {
                    dn3 = cF2.a(dn2, true, this, this.my);
                    bl2 = true;
                }
            }
        }
        this.f1(cF2.dH());
        dn3.f1(cF2.dH());
        int n4 = this.iF + dn3.iF >> 1;
        int n5 = this.iF - n4;
        if (bl2) {
            System.arraycopy(this.ms, n4, dn3.ms, 0, n5);
            System.arraycopy(this.mt, n4, dn3.mt, 0, n5);
        } else if (bl3) {
            System.arraycopy(this.ms, 0, dn3.ms, dn3.iF, n5);
            System.arraycopy(this.mt, 0, dn3.mt, dn3.iF, n5);
            System.arraycopy(this.ms, n5, this.ms, 0, this.iF - n5);
            System.arraycopy(this.mt, n5, this.mt, 0, this.iF - n5);
        } else {
            System.arraycopy(dn3.ms, 0, dn3.ms, n5, dn3.iF);
            System.arraycopy(dn3.mt, 0, dn3.mt, n5, dn3.iF);
            System.arraycopy(this.ms, n4, dn3.ms, 0, n5);
            System.arraycopy(this.mt, n4, dn3.mt, 0, n5);
        }
        n2 = -(n2 + 1);
        int n6 = dn3.iF;
        this.iF = (short)n4;
        dn3.iF = (short)(n5 + dn3.iF);
        if (bl2 || !bl3) {
            if (dn3.ms[0] > l2) {
                this.a(n2, l2, cG2, cF2);
            } else {
                dn3.a(n2 - n4, l2, cG2, cF2);
            }
        } else if (this.ms[0] > l2) {
            dn3.a(n2 + n6, l2, cG2, cF2);
        } else {
            this.a(n2 - n5, l2, cG2, cF2);
        }
        if (bl2) {
            cG2.c(dn3);
            return cG2;
        }
        if (bl3) {
            dn2.h(this.ec(), n3 - 1);
        } else {
            dn2.h(dn3.ec(), n3 - 1 + 1);
        }
        return cG2;
    }

    private void h(long l2, int n2) {
        if (n2 < 0 || this.ms[n2] == l2) {
            return;
        }
        this.ms[n2] = l2;
    }

    private void a(dn dn2, long l2, int n2, cF cF2) {
        if (this.mu) {
            throw new IllegalStateException("Tree inconsistency");
        }
        if (this.iF < this.dI()) {
            if (n2 == -1000) {
                n2 = this.q(l2);
            }
            if (n2 > 0) {
                System.arraycopy(this.ms, n2, this.ms, n2 + 1, this.iF - n2);
                System.arraycopy(this.mv, n2 + 1, this.mv, n2 + 2, this.iF - n2);
                this.ms[n2] = l2;
                this.mv[n2 + 1] = dn2;
                dn2.g(this);
                ++this.iF;
            } else {
                int n3;
                if (this.iF < 0) {
                    n3 = 0;
                } else {
                    System.arraycopy(this.ms, 0, this.ms, 1, this.iF);
                    long l3 = this.mv[0].ec();
                    if (l2 > l3) {
                        n3 = 1;
                        this.ms[0] = l2;
                    } else {
                        n3 = 0;
                        this.ms[0] = l3;
                    }
                    System.arraycopy(this.mv, n3, this.mv, n3 + 1, this.iF - n3 + 1);
                }
                this.mv[n3] = dn2;
                dn2.g(this);
                ++this.iF;
            }
        } else {
            dn dn3;
            dn dn4 = cF2.a(this.mr, false, null, this.my);
            int n4 = this.f0(this.ms.length);
            System.arraycopy(this.ms, n4 + 1, dn4.ms, 0, this.iF - n4 - 1);
            System.arraycopy(this.mv, n4 + 1, dn4.mv, 0, this.iF - n4);
            dn4.iF = (short)(this.iF - n4 - 1);
            dn4.ej();
            if (this.mr == null) {
                dn3 = cF2.a(null, false, null, this.my);
                dn3.mv[0] = this;
                dn3.iF = 0;
                this.g(dn3);
                cF2.b(dn3);
            }
            this.mr.a(dn4, this.ms[n4], -1000, cF2);
            this.iF = (short)n4;
            long l4 = dn4.ec();
            dn3 = l2 < l4 ? this : dn4;
            dn3.a(dn2, l2, -1000, cF2);
        }
    }

    private long ec() {
        if (this.mu) {
            return this.ms[0];
        }
        return this.k1(0).ec();
    }

    public void e(String string) {
        if (this.mu) {
            System.out.println(string + "Leaf page: nK=" + this.iF + " keys=" + Arrays.toString(this.ms));
            System.out.println(string + "                         " + Arrays.toString(this.mt));
        } else {
            System.out.println(string + "Inner page: nK=" + this.iF + " keys=" + Arrays.toString(this.ms));
            System.out.print(string + "[");
            for (int i2 = 0; i2 <= this.iF; ++i2) {
                if (this.mv[i2] == null) continue;
                System.out.print(string + "i=" + i2 + ": ");
                this.mv[i2].e(string + "  ");
            }
            System.out.println(']');
        }
    }

    public void a(K k2, String string) {
        if (this.mu) {
            k2.c(string + "Leaf page: nK=" + this.iF + " keys=" + Arrays.toString(this.ms));
            k2.c(string + "                         " + Arrays.toString(this.mt));
        } else {
            k2.c(string + "Inner page: nK=" + this.iF + " keys=" + Arrays.toString(this.ms));
            k2.b(string + "[");
            for (int i2 = 0; i2 <= this.iF; ++i2) {
                if (this.mv[i2] == null) continue;
                k2.b(string + "i=" + i2 + ": ");
                this.mv[i2].a(k2, string + "  ");
            }
            k2.c("]");
        }
    }

    public void ed() {
        System.out.println("PrintLocal() for " + this);
        if (this.mu) {
            System.out.println("Leaf page: nK=" + this.iF + " oids=" + Arrays.toString(this.ms));
            System.out.println("                         " + Arrays.toString(this.mt));
        } else {
            System.out.println("Inner page: nK=" + this.iF + " oids=" + Arrays.toString(this.ms));
            System.out.println("                      " + Arrays.toString(this.mv));
        }
    }

    public int ee() {
        return this.iF;
    }

    public cG b(long l2, long[] lArray, cF cF2, di di2) {
        int n2 = this.r(l2);
        if (n2 < 0) {
            return null;
        }
        cG cG2 = this.mt[n2];
        cI cI2 = cF2.a(cG2, lArray, di2);
        switch (do.mA[cI2.ordinal()]) {
            case 1: {
                System.arraycopy(this.ms, n2 + 1, this.ms, n2, this.iF - n2 - 1);
                System.arraycopy(this.mt, n2 + 1, this.mt, n2, this.iF - n2 - 1);
                --this.iF;
                cF2.bH();
                return cG2;
            }
            case 2: {
                return cG2;
            }
            case 3: {
                return null;
            }
        }
        throw new IllegalArgumentException();
    }

    public <T> Object a(long l2, long[] lArray, int n2, cF cF2, boolean bl2, BiFunction<long[], ? super T, ? extends T> biFunction) {
        cF cF3;
        int n3 = this.r(l2);
        if (n3 < 0) {
            T t2;
            if (bl2 && (t2 = biFunction.apply(lArray, null)) != null) {
                cG cG2 = this.a(l2, n3, n2, cF2);
                cG2.b(l2, lArray, t2);
                return t2;
            }
            return null;
        }
        cG cG3 = this.mt[n3];
        Object object = cG3.ag();
        if (object instanceof cF && ((cF)object).bL() == 0) {
            return object;
        }
        long[] lArray2 = cG3.af();
        int n4 = cF.w(lArray, lArray2);
        if (n4 == 0) {
            if (object instanceof cF) {
                return object;
            }
            T t3 = biFunction.apply(lArray, (long[])aq.k(cG3.ag()));
            if (t3 == null) {
                this.b(l2, n3, n2, cF2);
                this.my.dU().d(cG3);
                return null;
            }
            cG3.c(t3);
            return t3;
        }
        if (object instanceof cF && (cF3 = (cF)object).bM() + 1 >= n4) {
            return cF3;
        }
        if (bl2) {
            cF3 = biFunction.apply(lArray, null);
            if (cF3 != null) {
                this.a(cG3, lArray, cF3, this.my, n4, cF2);
                return cF3;
            }
            return null;
        }
        return null;
    }

    private cG a(long l2, int n2, int n3, cF cF2) {
        cG cG2 = this.a(l2, n2, this.mr, n3, cF2);
        cF.c(this.my);
        if (cG2.af() == null && cG2.ag() instanceof dn) {
            dn dn2 = (dn)cG2.ag();
            if (this.mr != null) {
                this.mr.a(dn2, dn2.ec(), n3, cF2);
            } else {
                cF2.a(dn.a(cF2, null, this, dn2, this.my));
            }
            cG2.c(null);
            return cG2;
        }
        return cG2;
    }

    private void b(long l2, int n2, int n3, cF cF2) {
        int n4 = n2;
        System.arraycopy(this.ms, n4 + 1, this.ms, n4, this.iF - n4 - 1);
        System.arraycopy(this.mt, n4 + 1, this.mt, n4, this.iF - n4 - 1);
        --this.iF;
        cF2.b(this.my);
        if (this.mr == null) {
            return;
        }
        dn dn2 = this.mr;
        dn2.b(n3, cF2);
        dn2 = dn2.mr;
        while (dn2 != null) {
            n2 = dn2.q(l2);
            dn2.g1(n2);
            dn2 = dn2.mr;
        }
    }

    private void a(cG cG2, long[] lArray, Object object, dh<?> dh2, int n2, cF cF2) {
        long[] lArray2 = cG2.af();
        cF cF3 = cF2.a(lArray, object, lArray2, cG2.ag(), n2, dh2);
        cG2.b(cG2.an(), dh2.dg().m(lArray2), cF3);
        cF.c(dh2);
    }

    private void b(int n2, cF cF2) {
        dn dn2;
        dn dn3 = this.k1(n2);
        if (dn3.iF == 0) {
            --cF.kS;
            this.g0(n2);
        } else if (dn3.iF < this.e1(cF2.dH()) && dn3.iF % 8 == 0 && (dn2 = this.j1(n2)) != null && dn3.iF + dn2.iF < cF2.dH()) {
            System.arraycopy(dn3.ms, 0, dn2.ms, dn2.iF, dn3.iF);
            System.arraycopy(dn3.mt, 0, dn2.mt, dn2.iF, dn3.iF);
            dn2.iF += dn3.iF;
            --cF.kS;
            this.g0(n2);
        }
    }

    private void g0(int n2) {
        dn dn2 = this.k1(n2);
        this.my.dU().f(dn2);
        if (this.iF > 0) {
            this.i0(n2);
            --this.iF;
        }
    }

    private void g1(int n2) {
        dn dn2 = this.k1(n2);
        if (dn2.iF < this.dI() >> 1) {
            if (dn2.iF >= 0) {
                dn dn3 = this.j0(n2);
                if (dn3 != null && !dn3.mu) {
                    if (dn2.iF % 2 == 0 && dn3.iF + dn2.iF < this.dI()) {
                        System.arraycopy(dn2.ms, 0, dn3.ms, dn3.iF + 1, dn2.iF);
                        System.arraycopy(dn2.mv, 0, dn3.mv, dn3.iF + 1, dn2.iF + 1);
                        dn3.ms[dn3.iF] = this.ms[n2 - 1];
                        dn3.iF += dn2.iF + 1;
                        dn3.ej();
                        this.g0(n2);
                    }
                    return;
                }
                if (dn2.iF == 0) {
                    dn dn4 = dn2.k1(0);
                    this.a(dn4, n2);
                    --cF.kT;
                    this.my.dU().f(dn2);
                }
            } else {
                if (dn2.mr != null) {
                    --cF.kT;
                    return;
                }
                dn2.mv[0] = null;
                --dn2.iF;
            }
        }
    }

    private void h0(int n2) {
        System.arraycopy(this.ms, n2 + 1, this.ms, n2, this.iF - n2 - 1);
    }

    private void h1(int n2) {
        System.arraycopy(this.mv, n2 + 1, this.mv, n2, this.iF - n2);
        this.mv[this.iF] = null;
    }

    private void i0(int n2) {
        if (n2 > 0) {
            this.h0(n2 - 1);
        } else {
            this.h0(0);
        }
        this.h1(n2);
    }

    private void a(dn dn2, int n2) {
        this.mv[n2] = dn2;
        if (n2 > 0) {
            this.ms[n2 - 1] = dn2.ec();
        }
        dn2.g(this);
    }

    public void g(dn dn2) {
        this.mr = dn2;
    }

    final long[] ef() {
        return this.ms;
    }

    final cG[] eg() {
        return this.mt;
    }

    private void i1(int n2) {
        this.iF = (short)n2;
    }

    private dn j0(int n2) {
        if (n2 > 0) {
            dn dn2 = this.k1(n2 - 1);
            if (dn2.mu) {
                return null;
            }
            return dn2;
        }
        return null;
    }

    private dn j1(int n2) {
        if (n2 > 0) {
            dn dn2 = this.k1(n2 - 1);
            return dn2.ei();
        }
        return null;
    }

    private dn k0(int n2) {
        if (n2 < this.ee()) {
            return this.k1(n2 + 1).eh();
        }
        return null;
    }

    private dn eh() {
        if (this.mu) {
            return this;
        }
        return this.k1(0).eh();
    }

    private dn ei() {
        if (this.mu) {
            return this;
        }
        return this.k1(this.ee()).ei();
    }

    dn k1(int n2) {
        return this.mv[n2];
    }

    private void ej() {
        for (int i2 = 0; i2 <= this.ee(); ++i2) {
            if (this.mv[i2] == null) continue;
            this.mv[i2].g(this);
        }
    }

    public final void ek() {
        int n2;
        if (!this.mu) {
            for (n2 = 0; n2 < this.ee() + 1; ++n2) {
                dn dn2 = this.k1(n2);
                dn2.ek();
                this.my.dU().f(dn2);
            }
        }
        if (this.mv != null) {
            for (n2 = 0; n2 < this.mv.length; ++n2) {
                this.mv[n2] = null;
            }
        }
        this.i1(-1);
    }

    public boolean el() {
        return this.mu;
    }

    public void a(cH cH2) {
        if (this.el()) {
            ++cH2.kV;
            cH2.kZ += this.iF;
            cH2.kX += this.ms.length;
            if (this.iF < 1 && this.mr != null && this.mr.mr != null) {
                throw new IllegalStateException();
            }
        } else {
            ++cH2.kU;
            cH2.kY += this.iF + 1;
            cH2.kW += this.ms.length + 1;
            if (this.iF < 1 && this.mr != null) {
                throw new IllegalStateException();
            }
            for (int i2 = 0; i2 < this.ee() + 1; ++i2) {
                this.k1(i2).a(cH2);
            }
        }
    }

    public cG em() {
        return this.mt[0];
    }

    public dn en() {
        return this.mv[0];
    }

    public dn[] eo() {
        return this.mv;
    }

    void ep() {
        this.ms = null;
        this.mt = null;
        this.mv = null;
        this.mx = null;
        this.mw = null;
        this.mr = null;
        this.iF = 0;
    }

    dn eq() {
        return this.mx;
    }

    void er() {
        if (this.mw != null) {
            this.mw.mx = this.mx;
        }
        if (this.mx != null) {
            this.mx.mw = this.mw;
        }
    }
}

