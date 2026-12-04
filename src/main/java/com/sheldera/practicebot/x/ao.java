/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.am;
import com.sheldera.practicebot.x.f0;

public class ao<T>
extends am<T> {
    private final long[] d0;
    private final long[] d1;
    private final ag<T> e0;

    protected ao(ag<T> ag2, int n2, f0 f02) {
        super(ag2, n2, f02);
        this.e0 = ag2;
        this.d0 = new long[n2];
        this.d1 = new long[n2];
    }

    public void d(double[] dArray, double[] dArray2) {
        this.bv.a(dArray, this.d0);
        this.bv.a(dArray2, this.d1);
        this.e0.f(this.d0, this.d1);
    }
}

