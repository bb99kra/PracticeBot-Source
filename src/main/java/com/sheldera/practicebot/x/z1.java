/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.B;
import com.sheldera.practicebot.x.t;

@FunctionalInterface
public interface z1<T, R> {
    public static final long dD = 1L;

    public static <T> z1<T, t<T>> aE() {
        return t2 -> t2;
    }

    public static <T, R> z1<T, R> a(B<R> b2) {
        return t2 -> b2.map(t2.ae());
    }

    public R map(t<T> var1);
}

