/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.dW;
import com.sheldera.practicebot.x.dq;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.ds;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;

public class dA<T> {
    private dr mR;
    private final dW mS;
    private final long[] mT;
    private final long[] mU;
    private long[] fj;
    private long[] fk;
    private y fd;

    public dA(int n2) {
        this.mT = dq.m1(n2);
        this.mU = dq.m1(n2);
        this.mS = new dW();
    }

    private void a(dr dr2, long[] lArray, long[] lArray2, y y2) {
        this.fj = lArray;
        this.fk = lArray2;
        this.fd = y2;
        this.mR = dr2;
        this.mS.a(dr2.et(), this.mT, this.mU);
    }

    boolean i(t<T> t2) {
        while (this.mS.dX()) {
            ds ds2 = this.mS.eI();
            if (!this.a(ds2, t2)) continue;
            return true;
        }
        return false;
    }

    private boolean a(ds ds2, t<T> t2) {
        if (!this.mR.a(ds2, t2, this.fj, this.fk)) {
            return false;
        }
        if (ds2.ag() instanceof dr) {
            dr dr2 = (dr)ds2.ag();
            return this.fd == null || dr2.bM() >= 63 || this.fd.a(dr2.bM() + 1, ds2.af());
        }
        return this.fd == null || this.fd.j(ds2.af());
    }

    private void e(long[] lArray, long[] lArray2, long[] lArray3) {
        if (lArray3 == null) {
            lArray3 = lArray;
        }
        int n2 = this.mR.bM();
        long l2 = 1L << n2;
        long l3 = -1L << n2;
        long[] lArray4 = this.mT;
        long[] lArray5 = this.mU;
        dq.v(lArray4);
        dq.v(lArray5);
        int n3 = 0;
        long l4 = 1L << dq.l1(lArray3.length) - 1;
        if (l2 >= 0L) {
            for (int i2 = 0; i2 < lArray3.length; ++i2) {
                long l5 = (lArray3[i2] | l2) & l3;
                if (lArray[i2] >= l5) {
                    int n4 = n3;
                    lArray4[n4] = lArray4[n4] | l4;
                }
                if (lArray2[i2] >= l5) {
                    int n5 = n3;
                    lArray5[n5] = lArray5[n5] | l4;
                }
                if ((l4 >>>= 1) != 0L) continue;
                l4 = Long.MIN_VALUE;
                ++n3;
            }
        } else {
            for (int i3 = 0; i3 < lArray3.length; ++i3) {
                if (lArray[i3] < 0L) {
                    int n6 = n3;
                    lArray5[n6] = lArray5[n6] | l4;
                }
                if (lArray2[i3] < 0L) {
                    int n7 = n3;
                    lArray4[n7] = lArray4[n7] | l4;
                }
                if ((l4 >>>= 1) != 0L) continue;
                l4 = Long.MIN_VALUE;
                ++n3;
            }
        }
    }

    void a(long[] lArray, long[] lArray2, dr dr2, y y2, long[] lArray3) {
        this.mR = dr2;
        this.e(lArray, lArray2, lArray3);
        this.a(dr2, lArray, lArray2, y2);
    }
}

