/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.t;

@FunctionalInterface
public interface aK<T, R> {
    public static <T> aK<T, t<T>> cu() {
        return t2 -> t2;
    }

    public R map(t<T> var1);
}

