/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ab;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.am;
import com.sheldera.practicebot.x.f0;

public class ap<T>
extends am<T> {
    private final long[] e1;
    private final ab<T> f0;
    private final int f1;

    protected ap(ab<T> ab2, ac<T> ac2, f0 f02) {
        super(ab2, ac2.bn(), f02);
        this.f1 = ac2.bn();
        this.f0 = ab2;
        this.e1 = new long[this.f1];
    }

    public ap<T> b(double d2, double ... dArray) {
        this.bv.a(dArray, this.e1);
        this.f0.a(d2, this.e1);
        return this;
    }
}

