/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.cK$com.sheldera.practicebot.x.cN
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.cF;
import com.sheldera.practicebot.x.cK;
import com.sheldera.practicebot.x.cM;
import com.sheldera.practicebot.x.dc;
import java.util.List;

public class cK<T, R> {
    private final dc<T, R> lf;
    private int fh;
    private long[] fj;
    private long[] fk;
    private final cN lg;

    cK(dc<T, R> dc2) {
        this.lf = dc2;
        this.lg = new com.sheldera.practicebot.x.cN(this, null);
    }

    List<R> a(cF cF2, long[] lArray, long[] lArray2, int n2) {
        this.lf.clear();
        this.fj = lArray;
        this.fk = lArray2;
        this.fh = n2;
        this.a(cF2, null);
        return this.lf;
    }

    private void a(cF cF2, long[] lArray) {
        cM cM2 = this.lg.dK();
        cM2.b(cF2, lArray);
        this.lg.dL();
    }

    static /* synthetic */ long[] a(cK cK2) {
        return cK2.fj;
    }

    static /* synthetic */ long[] b(cK cK2) {
        return cK2.fk;
    }

    static /* synthetic */ dc c(cK cK2) {
        return cK2.lf;
    }

    static /* synthetic */ void a(cK cK2, cF cF2, long[] lArray) {
        cK2.a(cF2, lArray);
    }

    static /* synthetic */ int d(cK cK2) {
        return cK2.fh;
    }
}

