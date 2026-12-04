/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.bc;
import com.sheldera.practicebot.x.f0;

public class be<T>
extends bc<T> {
    private final long[] J;
    private final long[] K;
    private final ag<Object> L;

    protected be(ag<Object> ag2, int n2, f0 f02) {
        super(ag2, n2, f02);
        this.L = ag2;
        this.J = new long[n2];
        this.K = new long[n2];
    }

    public void d(double[] dArray, double[] dArray2) {
        this.x1.a(dArray, this.J);
        this.x1.a(dArray2, this.K);
        this.L.f(this.J, this.K);
        super.l0();
    }
}

