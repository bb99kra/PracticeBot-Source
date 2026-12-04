/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ab;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.bc;
import com.sheldera.practicebot.x.f0;

public class bf<T>
extends bc<T> {
    private final long[] M;
    private final ab<Object> N;

    protected bf(ab<Object> ab2, ac<Object> ac2, f0 f02) {
        super(ab2, ac2.bn(), f02);
        this.N = ab2;
        this.M = new long[ac2.bn()];
    }

    public bf<T> f(double d2, double ... dArray) {
        this.x1.a(dArray, this.M);
        this.N.a(d2, this.M);
        super.l0();
        return this;
    }
}

