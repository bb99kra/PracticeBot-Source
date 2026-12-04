/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.t;

@FunctionalInterface
public interface dR<T, R> {
    public static <T> dR<T, t<T>> eF() {
        return t2 -> t2;
    }

    public R map(t<T> var1);
}

