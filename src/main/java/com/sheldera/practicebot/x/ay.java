/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.aw;
import com.sheldera.practicebot.x.f0;

public class ay<T>
extends aw<T> {
    private final long[] s1;
    private final long[] t0;
    private final ag<T> t1;

    protected ay(ag<T> ag2, int n2, f0 f02) {
        super(ag2, n2, f02);
        this.t1 = ag2;
        this.s1 = new long[n2 + 1];
        this.t0 = new long[n2 + 1];
    }

    public void d(double[] dArray, double[] dArray2) {
        this.p0.a(dArray, this.s1);
        this.p0.a(dArray2, this.t0);
        this.s1[this.p1] = Long.MIN_VALUE;
        this.t0[this.p1] = Long.MAX_VALUE;
        this.t1.f(this.s1, this.t0);
    }
}

