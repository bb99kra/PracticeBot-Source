/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.dw$com.sheldera.practicebot.x.dz
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.dO;
import com.sheldera.practicebot.x.dr;
import com.sheldera.practicebot.x.dw;
import com.sheldera.practicebot.x.dy;
import java.util.List;

public class dw<T, R> {
    private final int mI;
    private final dO<T, R> mJ;
    private int fh;
    private long[] fj;
    private long[] fk;
    private final dz mK;

    dw(int n2, dO<T, R> dO2) {
        this.mI = n2;
        this.mJ = dO2;
        this.mK = new com.sheldera.practicebot.x.dz(this, null);
    }

    List<R> a(dr dr2, long[] lArray, long[] lArray2, int n2) {
        this.mJ.clear();
        this.fj = lArray;
        this.fk = lArray2;
        this.fh = n2;
        this.a(dr2, null);
        return this.mJ;
    }

    private void a(dr dr2, long[] lArray) {
        dy dy2 = this.mK.ex();
        dy2.b(dr2, lArray);
        this.mK.ey();
    }

    static /* synthetic */ int a(dw dw2) {
        return dw2.mI;
    }

    static /* synthetic */ long[] b(dw dw2) {
        return dw2.fj;
    }

    static /* synthetic */ long[] c(dw dw2) {
        return dw2.fk;
    }

    static /* synthetic */ dO d(dw dw2) {
        return dw2.mJ;
    }

    static /* synthetic */ void a(dw dw2, dr dr2, long[] lArray) {
        dw2.a(dr2, lArray);
    }

    static /* synthetic */ int e(dw dw2) {
        return dw2.fh;
    }
}

