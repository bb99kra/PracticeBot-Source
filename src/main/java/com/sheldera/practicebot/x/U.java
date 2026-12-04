/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.U$com.sheldera.practicebot.x.X
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.S;
import com.sheldera.practicebot.x.U;
import com.sheldera.practicebot.x.W;
import com.sheldera.practicebot.x.aH;
import java.util.List;

public class U<T, R> {
    private final int ff;
    private final aH<T, R> fg;
    private int fh;
    private final long[] fi;
    private long[] fj;
    private long[] fk;
    private final X fl;

    U(int n2, aH<T, R> aH2) {
        this.ff = n2;
        this.fi = new long[n2];
        this.fg = aH2;
        this.fl = new com.sheldera.practicebot.x.X(this, null);
    }

    List<R> a(S s2, long[] lArray, long[] lArray2, int n2) {
        this.fg.clear();
        this.fj = lArray;
        this.fk = lArray2;
        this.fh = n2;
        this.b(s2);
        return this.fg;
    }

    void b(S s2) {
        int n2;
        long l2 = 1L << s2.bM();
        long l3 = -1L << s2.bM();
        long l4 = 0L;
        long l5 = 0L;
        if (l2 >= 0L) {
            for (n2 = 0; n2 < this.fi.length; ++n2) {
                l4 <<= 1;
                l5 <<= 1;
                long l6 = (this.fi[n2] | l2) & l3;
                if (this.fj[n2] >= l6) {
                    l4 |= 1L;
                }
                if (this.fk[n2] < l6) continue;
                l5 |= 1L;
            }
        } else {
            for (n2 = 0; n2 < this.fi.length; ++n2) {
                l4 <<= 1;
                l5 <<= 1;
                if (this.fj[n2] < 0L) {
                    l5 |= 1L;
                }
                if (this.fk[n2] >= 0L) continue;
                l4 |= 1L;
            }
        }
        W w2 = this.fl.bW();
        w2.a(s2, l4, l5);
        this.fl.bX();
    }

    static /* synthetic */ int a(U u2) {
        return u2.ff;
    }

    static /* synthetic */ aH b(U u2) {
        return u2.fg;
    }

    static /* synthetic */ long[] c(U u2) {
        return u2.fi;
    }

    static /* synthetic */ long[] d(U u2) {
        return u2.fj;
    }

    static /* synthetic */ long[] e(U u2) {
        return u2.fk;
    }

    static /* synthetic */ int f(U u2) {
        return u2.fh;
    }
}

