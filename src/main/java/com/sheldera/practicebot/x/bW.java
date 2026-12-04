/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.bW$com.sheldera.practicebot.x.bZ
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.bT;
import com.sheldera.practicebot.x.bW;
import com.sheldera.practicebot.x.bY;
import com.sheldera.practicebot.x.cn;
import java.util.List;

public class bW<T, R> {
    private final int iY;
    private final cn<T, R> iZ;
    private int fh;
    private final long[] ja;
    private long[] fj;
    private long[] fk;
    private final bZ jb;

    bW(int n2, cn<T, R> cn2) {
        this.iY = n2;
        this.ja = new long[n2];
        this.iZ = cn2;
        this.jb = new com.sheldera.practicebot.x.bZ(this, null);
    }

    List<R> a(bT bT2, long[] lArray, long[] lArray2, int n2) {
        this.iZ.clear();
        this.fj = lArray;
        this.fk = lArray2;
        this.fh = n2;
        this.b(bT2);
        return this.iZ;
    }

    private void b(bT bT2) {
        int n2;
        long l2 = 1L << bT2.bM();
        long l3 = -1L << bT2.bM();
        long l4 = 0L;
        long l5 = 0L;
        if (l2 >= 0L) {
            for (n2 = 0; n2 < this.ja.length; ++n2) {
                l4 <<= 1;
                l5 <<= 1;
                long l6 = (this.ja[n2] | l2) & l3;
                if (this.fj[n2] >= l6) {
                    l4 |= 1L;
                }
                if (this.fk[n2] < l6) continue;
                l5 |= 1L;
            }
        } else {
            for (n2 = 0; n2 < this.ja.length; ++n2) {
                l4 <<= 1;
                l5 <<= 1;
                if (this.fj[n2] < 0L) {
                    l5 |= 1L;
                }
                if (this.fk[n2] >= 0L) continue;
                l4 |= 1L;
            }
        }
        bY bY2 = this.jb.dk();
        bY2.a(bT2, l4, l5);
        this.jb.dl();
    }

    static /* synthetic */ int a(bW bW2) {
        return bW2.iY;
    }

    static /* synthetic */ cn b(bW bW2) {
        return bW2.iZ;
    }

    static /* synthetic */ long[] c(bW bW2) {
        return bW2.ja;
    }

    static /* synthetic */ void a(bW bW2, bT bT2) {
        bW2.b(bT2);
    }

    static /* synthetic */ long[] d(bW bW2) {
        return bW2.fj;
    }

    static /* synthetic */ long[] e(bW bW2) {
        return bW2.fk;
    }

    static /* synthetic */ int f(bW bW2) {
        return bW2.fh;
    }
}

