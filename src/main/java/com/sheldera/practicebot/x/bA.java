/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.bA$com.sheldera.practicebot.x.bD
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aY;
import com.sheldera.practicebot.x.bA;
import com.sheldera.practicebot.x.bC;
import com.sheldera.practicebot.x.bM;
import java.util.List;

public class bA<T, R> {
    private final int hI;
    private final bM<T, R> hJ;
    private int fh;
    private final long[] hK;
    private long[] fj;
    private long[] fk;
    private final bD hL;

    bA(int n2, bM<T, R> bM2) {
        this.hI = n2;
        this.hK = new long[n2];
        this.hJ = bM2;
        this.hL = new com.sheldera.practicebot.x.bD(this, null);
    }

    List<R> a(aY aY2, long[] lArray, long[] lArray2, int n2) {
        this.hJ.clear();
        this.fj = lArray;
        this.fk = lArray2;
        this.fh = n2;
        this.a(aY2);
        return this.hJ;
    }

    private void a(aY aY2) {
        int n2;
        long l2 = 1L << aY2.bM();
        long l3 = -1L << aY2.bM();
        long l4 = 0L;
        long l5 = 0L;
        if (l2 >= 0L) {
            for (n2 = 0; n2 < this.hK.length; ++n2) {
                l4 <<= 1;
                l5 <<= 1;
                long l6 = (this.hK[n2] | l2) & l3;
                if (this.fj[n2] >= l6) {
                    l4 |= 1L;
                }
                if (this.fk[n2] < l6) continue;
                l5 |= 1L;
            }
        } else {
            for (n2 = 0; n2 < this.hK.length; ++n2) {
                l4 <<= 1;
                l5 <<= 1;
                if (this.fj[n2] < 0L) {
                    l5 |= 1L;
                }
                if (this.fk[n2] >= 0L) continue;
                l4 |= 1L;
            }
        }
        bC bC2 = this.hL.cS();
        bC2.a(aY2, l4, l5);
        this.hL.cT();
    }

    static /* synthetic */ int a(bA bA2) {
        return bA2.hI;
    }

    static /* synthetic */ bM b(bA bA2) {
        return bA2.hJ;
    }

    static /* synthetic */ long[] c(bA bA2) {
        return bA2.hK;
    }

    static /* synthetic */ void a(bA bA2, aY aY2) {
        bA2.a(aY2);
    }

    static /* synthetic */ long[] d(bA bA2) {
        return bA2.fj;
    }

    static /* synthetic */ long[] e(bA bA2) {
        return bA2.fk;
    }

    static /* synthetic */ int f(bA bA2) {
        return bA2.fh;
    }
}

