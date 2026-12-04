/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.t;

@FunctionalInterface
public interface cq<T, R> {
    public static <T> cq<T, t<T>> dt() {
        return t2 -> t2;
    }

    public R map(t<T> var1);
}

