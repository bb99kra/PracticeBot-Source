/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.dW;
import com.sheldera.practicebot.x.dq;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.ds;
import com.sheldera.practicebot.x.dw;
import com.sheldera.practicebot.x.dx;
import com.sheldera.practicebot.x.t;

final class dy {
    private final dW mL = new dW();
    private final long[] mM;
    private final long[] mN;
    final /* synthetic */ dw mO;

    private dy(dw dw2, int n2) {
        this.mO = dw2;
        this.mM = dq.m1(n2);
        this.mN = dq.m1(n2);
    }

    void b(dr dr2, long[] lArray) {
        this.a(dr2, dw.b(this.mO), dw.c(this.mO), lArray);
        this.mL.a(dr2.et(), this.mM, this.mN);
        this.bQ();
    }

    private void c(dr dr2, long[] lArray) {
        if (dw.d(this.mO).m(lArray, dr2.bM() + 1)) {
            dw.a(this.mO, dr2, lArray);
        }
    }

    private void a(ds ds2) {
        t<Object> t2 = dw.d(this.mO).ct();
        t2.h(ds2.af());
        t2.h(ds2.ag());
        dw.d(this.mO).w(t2);
    }

    private void b(ds ds2) {
        Object object = ds2.ag();
        if (object instanceof dr) {
            this.c((dr)object, ds2.af());
        } else if (object != null) {
            this.a(ds2);
        }
    }

    private void bQ() {
        this.bT();
    }

    private void bT() {
        this.bU();
    }

    private void bU() {
        while (this.mL.dX() && dw.d(this.mO).size() < dw.e(this.mO)) {
            ds ds2 = this.mL.eI();
            this.b(ds2);
        }
    }

    private void a(dr dr2, long[] lArray, long[] lArray2, long[] lArray3) {
        if (lArray3 == null) {
            lArray3 = lArray;
        }
        int n2 = dr2.bM();
        long l2 = 1L << n2;
        long l3 = -1L << n2;
        long[] lArray4 = this.mM;
        long[] lArray5 = this.mN;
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

    /* synthetic */ dy(dw dw2, int n2, dx dx2) {
        this(dw2, n2);
    }
}

