/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.O;
import com.sheldera.practicebot.x.P;
import com.sheldera.practicebot.x.Q;
import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cG;
import com.sheldera.practicebot.x.dh;
import com.sheldera.practicebot.x.dn;

public class dm {
    private final P<cG> ml = P.a(cG[]::new);
    private final O mm = O.aW();
    private final P<dn> mn = P.a(dn[]::new);
    private final Q<dn> mo = Q.c(null);
    private final Q<cG> mp = Q.c(cG::new);

    public static dm ea() {
        return new dm();
    }

    private dm() {
    }

    public cG[] c0(int n2) {
        return this.ml.an(n2);
    }

    public cG[] a(cG[] cGArray, int n2) {
        cG[] cGArray2 = this.ml.an(n2);
        System.arraycopy(cGArray, 0, cGArray2, 0, cGArray.length);
        this.ml.b((cG[])cGArray);
        return cGArray2;
    }

    public long[] c1(int n2) {
        return this.mm.w(n2);
    }

    public long[] f(long[] lArray, int n2) {
        long[] lArray2 = this.mm.w(n2);
        System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
        this.mm.o(lArray);
        return lArray2;
    }

    public dn[] d0(int n2) {
        return this.mn.an(n2);
    }

    public dn[] a(dn[] dnArray, int n2) {
        dn[] dnArray2 = this.mn.an(n2);
        System.arraycopy(dnArray, 0, dnArray2, 0, dnArray.length);
        this.mn.b((dn[])dnArray);
        return dnArray2;
    }

    public void f(dn dn2) {
        this.mm.o(dn2.ef());
        if (dn2.el()) {
            dn2.er();
            this.ml.b((cG[])dn2.eg());
        } else {
            this.mn.b((dn[])dn2.eo());
        }
        dn2.ep();
        this.mo.p(dn2);
    }

    public dn a(cF cF2, dn dn2, boolean bl2, dn dn3, dh<?> dh2) {
        dn dn4 = this.mo.get();
        if (dn4 != null) {
            dn4.a(cF2, dn2, bl2, dn3);
            return dn4;
        }
        return new dn(cF2, dn2, bl2, dn3, dh2);
    }

    public cG eb() {
        return this.mp.get();
    }

    void d(cG cG2) {
        cG2.b(0L, null, null);
        this.mp.p(cG2);
    }
}

