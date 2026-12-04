/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.M;
import com.sheldera.practicebot.x.P;
import com.sheldera.practicebot.x.Q;
import com.sheldera.practicebot.x.dT;
import com.sheldera.practicebot.x.dZ;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.ds;

public class dY {
    private final P<ds> nU = P.a(ds[]::new);
    private final M nV = M.aV();
    private final P<dZ> nW = P.a(dZ[]::new);
    private final Q<dZ> nX = Q.c(null);

    public static dY eJ() {
        return new dY();
    }

    private dY() {
    }

    public ds[] n0(int n2) {
        return this.nU.am(n2);
    }

    public ds[] a(ds[] dsArray, int n2) {
        return this.nU.a((ds[])dsArray, n2);
    }

    public long[][] n1(int n2) {
        return this.nV.ar(n2);
    }

    public long[][] a(long[][] lArray, int n2) {
        return this.nV.a(lArray, n2);
    }

    public dZ[] o0(int n2) {
        return this.nW.am(n2);
    }

    public dZ[] a(dZ[] dZArray, int n2) {
        return this.nW.a((dZ[])dZArray, n2);
    }

    public void e(dZ dZ2) {
        this.nV.b(dZ2.eL());
        if (dZ2.el()) {
            dZ2.er();
            this.nU.c((ds[])dZ2.eM());
        } else {
            this.nW.c((dZ[])dZ2.eS());
        }
        dZ2.ep();
        this.nX.p(dZ2);
    }

    public dZ a(dr dr2, dZ dZ2, boolean bl2, dZ dZ3, dT<?> dT2) {
        dZ dZ4 = this.nX.get();
        if (dZ4 != null) {
            dZ4.a(dr2, dZ2, bl2, dZ3);
            return dZ4;
        }
        return new dZ(dr2, dZ2, bl2, dZ3, dT2);
    }
}

