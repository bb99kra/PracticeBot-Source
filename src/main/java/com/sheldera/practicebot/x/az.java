/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ab;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.aw;
import com.sheldera.practicebot.x.f0;

public class az<T>
extends aw<T> {
    private final long[] u0;
    private final ab<T> u1;

    protected az(ab<T> ab2, ac<T> ac2, f0 f02) {
        super(ab2, ac2.bn() - 1, f02);
        this.u1 = ab2;
        this.u0 = new long[this.p1 + 1];
    }

    public az<T> d(double d2, double ... dArray) {
        this.p0.a(dArray, this.u0);
        this.u1.a(d2, this.u0);
        return this;
    }
}

