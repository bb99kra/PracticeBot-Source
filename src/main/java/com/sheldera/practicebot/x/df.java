/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.t;

@FunctionalInterface
public interface df<T, R> {
    public static <T> df<T, t<T>> dS() {
        return t2 -> t2;
    }

    public R map(t<T> var1);
}

