/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cG;
import com.sheldera.practicebot.x.dk;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;

public class cO<T> {
    private cF ll;
    private final dk lm = new dk();
    private long fp;
    private long fq;
    private long[] fj;
    private long[] fk;
    private y fd;

    public cO(int n2) {
    }

    private void a(cF cF2, long[] lArray, long[] lArray2, y y2) {
        this.fj = lArray;
        this.fk = lArray2;
        this.fd = y2;
        this.ll = cF2;
        this.lm.a(cF2.dE(), this.fp, this.fq, cF2.bG());
    }

    boolean i(t<T> t2) {
        while (this.lm.dX()) {
            cG cG2 = this.lm.dY();
            if (!this.a(cG2, t2)) continue;
            return true;
        }
        return false;
    }

    private boolean a(cG cG2, t<T> t2) {
        if (!this.ll.a(cG2, t2, this.fj, this.fk)) {
            return false;
        }
        if (cG2.ag() instanceof cF) {
            cF cF2 = (cF)cG2.ag();
            return this.fd == null || cF2.bM() >= 63 || this.fd.a(cF2.bM() + 1, cG2.af());
        }
        return this.fd == null || this.fd.j(cG2.af());
    }

    private void e(long[] lArray, long[] lArray2, long[] lArray3) {
        int n2 = this.ll.bM();
        long l2 = 1L << n2;
        long l3 = -1L << n2;
        long l4 = 0L;
        long l5 = 0L;
        if (l2 >= 0L) {
            for (int i2 = 0; i2 < lArray.length; ++i2) {
                l4 <<= 1;
                l5 <<= 1;
                long l6 = (lArray3[i2] | l2) & l3;
                if (lArray[i2] >= l6) {
                    l4 |= 1L;
                }
                if (lArray2[i2] < l6) continue;
                l5 |= 1L;
            }
        } else {
            for (int i3 = 0; i3 < lArray.length; ++i3) {
                l4 <<= 1;
                l5 <<= 1;
                if (lArray[i3] < 0L) {
                    l5 |= 1L;
                }
                if (lArray2[i3] >= 0L) continue;
                l4 |= 1L;
            }
        }
        this.fp = l4;
        this.fq = l5;
    }

    void a(long[] lArray, long[] lArray2, cF cF2, y y2, long[] lArray3) {
        this.ll = cF2;
        this.e(lArray, lArray2, lArray3);
        this.a(cF2, lArray, lArray2, y2);
    }
}

